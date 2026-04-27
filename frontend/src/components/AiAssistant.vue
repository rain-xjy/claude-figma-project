<template>
  <Teleport to="body">
    <Transition name="modal">
      <div v-if="visible" class="ai-modal-overlay" @click.self="handleClose">
        <div class="ai-modal">
          <header class="ai-header">
            <div class="ai-header-left">
              <span class="ai-icon">🤖</span>
              <h2 class="ai-title">AI 助手</h2>
            </div>
            <button class="ai-close" @click="handleClose">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M18 6L6 18M6 6l12 12"/>
              </svg>
            </button>
          </header>

          <div class="ai-messages" ref="messagesRef">
            <div v-if="messages.length === 0" class="ai-empty">
              <div class="ai-empty-icon">💬</div>
              <p class="ai-empty-text">我是 AI 助手，可以帮你解答技术问题</p>
              <div class="ai-suggestions">
                <button
                  v-for="q in suggestions"
                  :key="q"
                  class="ai-suggestion-btn"
                  @click="sendMessage(q)"
                >
                  {{ q }}
                </button>
              </div>
            </div>

            <div
              v-for="(msg, index) in messages"
              :key="index"
              :class="['ai-message', msg.role === 'user' ? 'user' : 'assistant']"
            >
              <div class="message-avatar">
                <span v-if="msg.role === 'user'">👤</span>
                <span v-else>🤖</span>
              </div>
              <div class="message-content">
                <div class="message-text" v-html="formatMarkdown(msg.content)"></div>
                <div v-if="msg.role === 'assistant' && msg.streaming" class="thinking-indicator">
                  <span class="dot"></span>
                  <span class="dot"></span>
                  <span class="dot"></span>
                </div>
              </div>
            </div>
          </div>

          <footer class="ai-footer">
            <div class="ai-input-wrapper">
              <textarea
                v-model="inputText"
                ref="inputRef"
                class="ai-input"
                placeholder="输入你的问题..."
                rows="1"
                @keydown.enter.exact.prevent="handleSend"
                @input="autoResize"
              ></textarea>
              <button
                class="ai-send-btn"
                :disabled="!inputText.trim() || loading"
                @click="handleSend"
              >
                <svg v-if="!loading" width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M2.01 21L23 12 2.01 3 2 10l15 2-15 2z"/>
                </svg>
                <span v-else class="loading-spinner"></span>
              </button>
            </div>
            <div class="ai-actions">
              <button class="ai-action-btn" @click="clearHistory" :disabled="messages.length === 0">
                <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M3 6h18M19 6v14a2 2 0 01-2 2H7a2 2 0 01-2-2V6m3 0V4a2 2 0 012-2h4a2 2 0 012 2v2"/>
                </svg>
                清空对话
              </button>
            </div>
          </footer>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script setup>
import { ref, nextTick, watch, onMounted } from 'vue'
import { marked } from 'marked'

const props = defineProps({
  visible: Boolean
})

const emit = defineEmits(['close'])

const messagesRef = ref(null)
const inputRef = ref(null)
const inputText = ref('')
const loading = ref(false)
const messages = ref([])

const suggestions = [
  'Vue 3 Composition API 最佳实践',
  'Spring Boot 3.0 新特性有哪些',
  '如何优化前端页面加载速度'
]

onMounted(() => {
  marked.setOptions({
    breaks: true,
    gfm: true
  })
})

watch(() => props.visible, (val) => {
  if (val) {
    nextTick(() => {
      inputRef.value?.focus()
    })
  }
})

watch(() => messages.value.length, () => {
  nextTick(() => {
    scrollToBottom()
  })
})

function scrollToBottom() {
  if (messagesRef.value) {
    messagesRef.value.scrollTop = messagesRef.value.scrollHeight
  }
}

function formatMarkdown(text) {
  if (!text) return ''
  return marked.parse(text)
}

function autoResize(e) {
  const textarea = e.target
  textarea.style.height = 'auto'
  textarea.style.height = Math.min(textarea.scrollHeight, 120) + 'px'
}

async function handleSend() {
  const text = inputText.value.trim()
  if (!text || loading.value) return

  sendMessage(text)
}

async function sendMessage(text) {
  if (loading.value) return

  inputText.value = ''
  if (inputRef.value) {
    inputRef.value.style.height = 'auto'
  }

  messages.value.push({
    role: 'user',
    content: text
  })

  loading.value = true
  messages.value.push({
    role: 'assistant',
    content: '',
    streaming: true
  })

  try {
    const response = await fetch('/api/v1/ai/chat', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${localStorage.getItem('token') || ''}`
      },
      body: JSON.stringify({
        messages: messages.value.slice(0, -1).map(m => ({
          role: m.role,
          content: m.content
        })).concat({ role: 'user', content: text })
      })
    })

    if (!response.ok) {
      throw new Error('API request failed')
    }

    const reader = response.body.getReader()
    const decoder = new TextDecoder()
    let fullContent = ''

    while (true) {
      const { done, value } = await reader.read()
      if (done) break

      const chunk = decoder.decode(value)
      const lines = chunk.split('\n')

      for (const line of lines) {
        if (line.startsWith('data: ')) {
          const data = line.slice(6).trim()
          if (data === '[DONE]') continue

          try {
            const json = JSON.parse(data)
            const content = json.choices?.[0]?.delta?.content
            if (content) {
              fullContent += content
              messages.value[messages.value.length - 1].content = fullContent
            }
          } catch (e) {
            // Skip invalid JSON lines
          }
        }
      }
      messages.value[messages.value.length - 1].streaming = false
    }
  } catch (error) {
    console.error('Chat error:', error)
    messages.value[messages.value.length - 1].content = '抱歉，发生了错误，请稍后重试。'
    messages.value[messages.value.length - 1].streaming = false
  } finally {
    loading.value = false
  }
}

function clearHistory() {
  messages.value = []
}

function handleClose() {
  emit('close')
}
</script>

<style lang="scss" scoped>
.ai-modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.5);
  backdrop-filter: blur(4px);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  padding: var(--spacing-xl);
}

.ai-modal {
  width: 100%;
  max-width: 680px;
  height: 80vh;
  max-height: 700px;
  background: var(--color-white);
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.ai-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: var(--spacing-lg) var(--spacing-xl);
  border-bottom: 1px solid var(--color-border);
  background: linear-gradient(135deg, #165dff 0%, #0047cf 100%);
  color: var(--color-white);

  .ai-header-left {
    display: flex;
    align-items: center;
    gap: var(--spacing-md);

    .ai-icon {
      font-size: 24px;
    }

    .ai-title {
      font-size: var(--font-size-lg);
      font-weight: 600;
      margin: 0;
    }
  }

  .ai-close {
    width: 32px;
    height: 32px;
    display: flex;
    align-items: center;
    justify-content: center;
    border-radius: var(--radius-sm);
    color: var(--color-white);
    opacity: 0.8;
    transition: all var(--transition-fast);

    &:hover {
      opacity: 1;
      background: rgba(255, 255, 255, 0.2);
    }
  }
}

.ai-messages {
  flex: 1;
  overflow-y: auto;
  padding: var(--spacing-xl);

  &::-webkit-scrollbar {
    width: 6px;
  }

  &::-webkit-scrollbar-track {
    background: transparent;
  }

  &::-webkit-scrollbar-thumb {
    background: var(--color-border);
    border-radius: 3px;
  }
}

.ai-empty {
  text-align: center;
  padding: var(--spacing-3xl);

  .ai-empty-icon {
    font-size: 48px;
    margin-bottom: var(--spacing-lg);
  }

  .ai-empty-text {
    color: var(--color-text-secondary);
    margin-bottom: var(--spacing-xl);
  }

  .ai-suggestions {
    display: flex;
    flex-wrap: wrap;
    gap: var(--spacing-sm);
    justify-content: center;
  }

  .ai-suggestion-btn {
    padding: var(--spacing-sm) var(--spacing-lg);
    background: var(--color-secondary);
    color: var(--color-text-secondary);
    font-size: var(--font-size-sm);
    border-radius: var(--radius-full);
    transition: all var(--transition-fast);

    &:hover {
      background: var(--color-primary);
      color: var(--color-white);
    }
  }
}

.ai-message {
  display: flex;
  gap: var(--spacing-md);
  margin-bottom: var(--spacing-xl);

  &.user {
    flex-direction: row-reverse;

    .message-avatar {
      background: #e8f0ff;
    }
  }

  &.assistant {
    .message-avatar {
      background: linear-gradient(135deg, #165dff 0%, #0047cf 100%);
      color: white;
    }
  }

  .message-avatar {
    width: 36px;
    height: 36px;
    border-radius: var(--radius-sm);
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 18px;
    flex-shrink: 0;
  }

  .message-content {
    flex: 1;
    max-width: 85%;

    .message-text {
      padding: var(--spacing-md) var(--spacing-lg);
      background: var(--color-secondary);
      border-radius: var(--radius-md);
      font-size: var(--font-size-sm);
      line-height: 1.7;
      color: var(--color-text);

      :deep(p) {
        margin: 0 0 var(--spacing-sm) 0;
      }

      :deep(p:last-child) {
        margin-bottom: 0;
      }

      :deep(code) {
        background: rgba(0, 0, 0, 0.06);
        padding: 2px 6px;
        border-radius: 4px;
        font-family: 'Fira Code', monospace;
        font-size: 0.9em;
      }

      :deep(pre) {
        background: #1f1f1f;
        color: #f8f8f2;
        padding: var(--spacing-lg);
        border-radius: var(--radius-sm);
        overflow-x: auto;
        margin: var(--spacing-md) 0;

        code {
          background: none;
          padding: 0;
          color: inherit;
        }
      }

      :deep(ul), :deep(ol) {
        padding-left: var(--spacing-xl);
        margin: var(--spacing-sm) 0;
      }

      :deep(li) {
        margin: var(--spacing-xs) 0;
      }
    }

    .thinking-indicator {
      display: flex;
      gap: 4px;
      padding: var(--spacing-md) var(--spacing-lg);
      background: var(--color-secondary);
      border-radius: var(--radius-md);
      width: fit-content;
      margin-top: var(--spacing-sm);

      .dot {
        width: 8px;
        height: 8px;
        background: var(--color-primary);
        border-radius: 50%;
        animation: bounce 1.4s infinite ease-in-out;

        &:nth-child(1) { animation-delay: 0s; }
        &:nth-child(2) { animation-delay: 0.2s; }
        &:nth-child(3) { animation-delay: 0.4s; }
      }
    }
  }
}

@keyframes bounce {
  0%, 80%, 100% {
    transform: scale(0.6);
    opacity: 0.5;
  }
  40% {
    transform: scale(1);
    opacity: 1;
  }
}

.ai-footer {
  padding: var(--spacing-lg) var(--spacing-xl);
  border-top: 1px solid var(--color-border);
  background: var(--color-white);
}

.ai-input-wrapper {
  display: flex;
  gap: var(--spacing-md);
  align-items: flex-end;

  .ai-input {
    flex: 1;
    padding: var(--spacing-md) var(--spacing-lg);
    border: 1px solid var(--color-border);
    border-radius: var(--radius-md);
    font-size: var(--font-size-sm);
    font-family: inherit;
    resize: none;
    max-height: 120px;
    transition: border-color var(--transition-fast);

    &:focus {
      outline: none;
      border-color: var(--color-primary);
    }

    &::placeholder {
      color: var(--color-text-muted);
    }
  }

  .ai-send-btn {
    width: 44px;
    height: 44px;
    background: var(--color-primary);
    color: var(--color-white);
    border-radius: var(--radius-md);
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
    transition: all var(--transition-fast);

    &:hover:not(:disabled) {
      background: var(--color-primary-dark);
      transform: scale(1.05);
    }

    &:disabled {
      opacity: 0.5;
      cursor: not-allowed;
    }

    .loading-spinner {
      width: 18px;
      height: 18px;
      border: 2px solid rgba(255, 255, 255, 0.3);
      border-top-color: white;
      border-radius: 50%;
      animation: spin 0.8s linear infinite;
    }
  }
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}

.ai-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: var(--spacing-md);

  .ai-action-btn {
    display: flex;
    align-items: center;
    gap: var(--spacing-xs);
    padding: var(--spacing-xs) var(--spacing-md);
    color: var(--color-text-muted);
    font-size: var(--font-size-xs);
    border-radius: var(--radius-sm);
    transition: all var(--transition-fast);

    &:hover:not(:disabled) {
      color: var(--color-error);
      background: rgba(255, 77, 79, 0.1);
    }

    &:disabled {
      opacity: 0.5;
      cursor: not-allowed;
    }
  }
}

.modal-enter-active,
.modal-leave-active {
  transition: all 0.3s ease;

  .ai-modal {
    transition: all 0.3s ease;
  }
}

.modal-enter-from,
.modal-leave-to {
  opacity: 0;

  .ai-modal {
    transform: scale(0.95) translateY(20px);
    opacity: 0;
  }
}
</style>
