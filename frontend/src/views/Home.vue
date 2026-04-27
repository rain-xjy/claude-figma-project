<template>
  <div class="home">
    <AppHeader />

    <main class="main">
      <div class="container">
        <div class="content-wrapper">
          <!-- 精选文章横幅 -->
          <section class="featured-post">
            <div class="featured-tag">精选</div>
            <div class="featured-image">
              <img src="https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5?w=800&q=80" alt="Featured" />
            </div>
            <div class="featured-content">
              <h1 class="featured-title">深度学习在自然语言处理中的应用与实践</h1>
              <p class="featured-excerpt">本文探讨了深度学习技术在自然语言处理领域的前沿进展，包括Transformer架构、预训练语言模型以及其在文本分类、机器翻译等任务中的应用实践。</p>
              <div class="featured-meta">
                <div class="author">
                  <img src="https://api.dicebear.com/7.x/avataaars/svg?seed=author1" alt="作者头像" class="author-avatar" />
                  <span class="author-name">技术小王子</span>
                </div>
                <span class="post-date">2024-03-15</span>
                <span class="post-views">2.5k 阅读</span>
              </div>
            </div>
          </section>

          <!-- 右侧边栏 -->
          <aside class="sidebar">
<!-- AI 助手组件 -->
            <div class="sidebar-card ai-assistant" @click="showAiAssistant = true">
              <div class="ai-header">
                <span class="ai-icon">🤖</span>
                <span class="ai-title">AI 助手</span>
              </div>
              <p class="ai-desc">随时为你解答技术问题</p>
              <button class="ai-btn">立即体验</button>
            </div>

            <!-- 分类 -->
            <div class="sidebar-card categories">
              <h3 class="sidebar-title">分类</h3>
              <div class="category-pills">
                <span class="category-pill active">前端开发</span>
                <span class="category-pill">后端开发</span>
                <span class="category-pill">人工智能</span>
                <span class="category-pill">DevOps</span>
                <span class="category-pill">移动开发</span>
              </div>
            </div>

            <!-- 热门文章 -->
            <div class="sidebar-card trending">
              <h3 class="sidebar-title">热门文章</h3>
              <ol class="trending-list">
                <li class="trending-item">
                  <span class="trending-num">01</span>
                  <div class="trending-content">
                    <h4 class="trending-title">Vue3 Composition API 最佳实践指南</h4>
                    <span class="trending-views">1.8k 阅读</span>
                  </div>
                </li>
                <li class="trending-item">
                  <span class="trending-num">02</span>
                  <div class="trending-content">
                    <h4 class="trending-title">Spring Boot 3.0 新特性深度解析</h4>
                    <span class="trending-views">1.5k 阅读</span>
                  </div>
                </li>
                <li class="trending-item">
                  <span class="trending-num">03</span>
                  <div class="trending-content">
                    <h4 class="trending-title">Kubernetes 性能优化实战</h4>
                    <span class="trending-views">1.2k 阅读</span>
                  </div>
                </li>
              </ol>
            </div>

            <!-- 标签云 -->
            <div class="sidebar-card tags">
              <h3 class="sidebar-title">标签云</h3>
              <div class="tag-cloud">
                <span class="tag">Vue</span>
                <span class="tag">React</span>
                <span class="tag">TypeScript</span>
                <span class="tag">Node.js</span>
                <span class="tag">Python</span>
                <span class="tag">Docker</span>
                <span class="tag">AWS</span>
                <span class="tag">GraphQL</span>
                <span class="tag">REST API</span>
              </div>
            </div>
          </aside>
        </div>

        <!-- 最新文章 -->
        <section class="recent-posts">
          <h2 class="section-title">最新文章</h2>
          <div class="posts-grid">
            <article class="post-card" v-for="post in posts" :key="post.id">
              <div class="post-image">
                <img :src="post.image" :alt="post.title" />
              </div>
              <div class="post-body">
                <span class="post-category">{{ post.category }}</span>
                <h3 class="post-title">{{ post.title }}</h3>
                <p class="post-excerpt">{{ post.excerpt }}</p>
                <div class="post-meta">
                  <div class="author">
                    <img :src="post.authorAvatar" :alt="post.author" class="author-avatar" />
                    <span class="author-name">{{ post.author }}</span>
                  </div>
                  <span class="post-date">{{ post.date }}</span>
                </div>
              </div>
            </article>
          </div>
        </section>
      </div>
    </main>

    <AppFooter />

    <AiAssistant :visible="showAiAssistant" @close="showAiAssistant = false" />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import AppHeader from '@/components/AppHeader.vue'
import AppFooter from '@/components/AppFooter.vue'
import AiAssistant from '@/components/AiAssistant.vue'

const showAiAssistant = ref(false)

const posts = ref([
  {
    id: 1,
    title: 'React 18 新特性详解与迁移指南',
    excerpt: '深入解析 React 18 的并发特性、Suspense 改进以及新的 Hook API，助你顺利完成项目迁移。',
    category: '前端开发',
    image: 'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=600&q=80',
    author: '前端小明',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author2',
    date: '2024-03-14'
  },
  {
    id: 2,
    title: '微服务架构下的服务治理实践',
    excerpt: '探讨微服务架构中的服务注册、发现、负载均衡和熔断机制，构建高可用系统。',
    category: '后端开发',
    image: 'https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=600&q=80',
    author: '架构师老王',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author3',
    date: '2024-03-13'
  },
  {
    id: 3,
    title: 'TensorFlow 2.x 模型部署全攻略',
    excerpt: '从训练到部署，全面讲解 TensorFlow 模型在服务器端和边缘设备的部署方案。',
    category: '人工智能',
    image: 'https://images.unsplash.com/photo-1677442136019-21780ecad995?w=600&q=80',
    author: 'AI 工程师',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author4',
    date: '2024-03-12'
  },
  {
    id: 4,
    title: 'GitOps 工作流企业级实践',
    excerpt: '基于 ArgoCD 和 Flux 的 GitOps 实践，实现云原生应用的自动化部署与运维。',
    category: 'DevOps',
    image: 'https://images.unsplash.com/photo-1667372393119-3d4c48d07fc9?w=600&q=80',
    author: '运维小李',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author5',
    date: '2024-03-11'
  }
])
</script>

<style lang="scss" scoped>
.home {
  min-height: 100vh;
  background: var(--color-secondary);
}

.main {
  padding: var(--spacing-xl) 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 var(--spacing-xl);
}

.content-wrapper {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: var(--spacing-xl);
  margin-bottom: var(--spacing-3xl);
}

// 精选文章
.featured-post {
  background: var(--color-white);
  border-radius: var(--radius-lg);
  overflow: hidden;
  box-shadow: var(--shadow-sm);
  position: relative;

  .featured-tag {
    position: absolute;
    top: var(--spacing-lg);
    left: var(--spacing-lg);
    padding: var(--spacing-xs) var(--spacing-md);
    background: var(--color-accent);
    color: var(--color-white);
    font-size: var(--font-size-xs);
    font-weight: 600;
    border-radius: var(--radius-sm);
    z-index: 1;
  }

  .featured-image {
    height: 280px;
    overflow: hidden;

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
      transition: transform var(--transition-base);
    }

    &:hover img {
      transform: scale(1.05);
    }
  }

  .featured-content {
    padding: var(--spacing-xl);

    .featured-title {
      font-size: var(--font-size-2xl);
      font-weight: 700;
      color: var(--color-text);
      margin-bottom: var(--spacing-md);
      line-height: 1.3;
    }

    .featured-excerpt {
      color: var(--color-text-secondary);
      font-size: var(--font-size-base);
      line-height: 1.7;
      margin-bottom: var(--spacing-xl);
    }

    .featured-meta {
      display: flex;
      align-items: center;
      gap: var(--spacing-lg);

      .author {
        display: flex;
        align-items: center;
        gap: var(--spacing-sm);

        .author-avatar {
          width: 32px;
          height: 32px;
          border-radius: var(--radius-full);
        }

        .author-name {
          font-size: var(--font-size-sm);
          font-weight: 500;
          color: var(--color-text);
        }
      }

      .post-date,
      .post-views {
        font-size: var(--font-size-sm);
        color: var(--color-text-muted);
      }
    }
  }
}

// 侧边栏
.sidebar {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-lg);
}

.sidebar-card {
  background: var(--color-white);
  border-radius: var(--radius-md);
  padding: var(--spacing-xl);
  box-shadow: var(--shadow-sm);
}

.sidebar-title {
  font-size: var(--font-size-base);
  font-weight: 600;
  color: var(--color-text);
  margin-bottom: var(--spacing-lg);
}

// AI 助手
.ai-assistant {
  background: linear-gradient(135deg, #165dff 0%, #0047cf 100%);
  color: var(--color-white);

  .ai-header {
    display: flex;
    align-items: center;
    gap: var(--spacing-sm);
    margin-bottom: var(--spacing-md);

    .ai-icon {
      font-size: 20px;
    }

    .ai-title {
      font-size: var(--font-size-base);
      font-weight: 600;
    }
  }

  .ai-desc {
    font-size: var(--font-size-sm);
    opacity: 0.9;
    margin-bottom: var(--spacing-lg);
  }

  .ai-btn {
    width: 100%;
    padding: var(--spacing-md);
    background: var(--color-white);
    color: var(--color-primary);
    font-size: var(--font-size-sm);
    font-weight: 600;
    border-radius: var(--radius-sm);
    transition: transform var(--transition-fast);

    &:hover {
      transform: translateY(-2px);
    }
  }
}

// 分类
.category-pills {
  display: flex;
  flex-wrap: wrap;
  gap: var(--spacing-sm);

  .category-pill {
    padding: var(--spacing-xs) var(--spacing-md);
    background: var(--color-secondary);
    color: var(--color-text-secondary);
    font-size: var(--font-size-xs);
    border-radius: var(--radius-full);
    cursor: pointer;
    transition: all var(--transition-fast);

    &:hover,
    &.active {
      background: var(--color-primary);
      color: var(--color-white);
    }
  }
}

// 热门文章
.trending-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-lg);
}

.trending-item {
  display: flex;
  gap: var(--spacing-md);

  .trending-num {
    font-size: var(--font-size-xl);
    font-weight: 700;
    color: var(--color-primary);
    opacity: 0.3;
    line-height: 1;
    min-width: 28px;
  }

  .trending-content {
    flex: 1;

    .trending-title {
      font-size: var(--font-size-sm);
      font-weight: 500;
      color: var(--color-text);
      margin-bottom: var(--spacing-xs);
      line-height: 1.4;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }

    .trending-views {
      font-size: var(--font-size-xs);
      color: var(--color-text-muted);
    }
  }
}

// 标签云
.tag-cloud {
  display: flex;
  flex-wrap: wrap;
  gap: var(--spacing-sm);

  .tag {
    padding: var(--spacing-xs) var(--spacing-sm);
    background: var(--color-secondary);
    color: var(--color-text-secondary);
    font-size: var(--font-size-xs);
    border-radius: var(--radius-sm);
    cursor: pointer;
    transition: all var(--transition-fast);

    &:hover {
      background: var(--color-primary);
      color: var(--color-white);
    }
  }
}

// 最新文章
.recent-posts {
  margin-top: var(--spacing-3xl);

  .section-title {
    font-size: var(--font-size-xl);
    font-weight: 600;
    color: var(--color-text);
    margin-bottom: var(--spacing-xl);
  }
}

.posts-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: var(--spacing-xl);
}

.post-card {
  background: var(--color-white);
  border-radius: var(--radius-md);
  overflow: hidden;
  box-shadow: var(--shadow-sm);
  transition: all var(--transition-base);

  &:hover {
    transform: translateY(-4px);
    box-shadow: var(--shadow-md);
  }

  .post-image {
    height: 180px;
    overflow: hidden;

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
      transition: transform var(--transition-base);
    }
  }

  &:hover .post-image img {
    transform: scale(1.05);
  }

  .post-body {
    padding: var(--spacing-lg);

    .post-category {
      display: inline-block;
      padding: var(--spacing-xs) var(--spacing-sm);
      background: rgba(22, 93, 255, 0.1);
      color: var(--color-primary);
      font-size: var(--font-size-xs);
      font-weight: 500;
      border-radius: var(--radius-sm);
      margin-bottom: var(--spacing-md);
    }

    .post-title {
      font-size: var(--font-size-base);
      font-weight: 600;
      color: var(--color-text);
      margin-bottom: var(--spacing-sm);
      line-height: 1.4;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }

    .post-excerpt {
      font-size: var(--font-size-sm);
      color: var(--color-text-secondary);
      line-height: 1.6;
      margin-bottom: var(--spacing-lg);
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }

    .post-meta {
      display: flex;
      align-items: center;
      justify-content: space-between;

      .author {
        display: flex;
        align-items: center;
        gap: var(--spacing-sm);

        .author-avatar {
          width: 24px;
          height: 24px;
          border-radius: var(--radius-full);
        }

        .author-name {
          font-size: var(--font-size-xs);
          color: var(--color-text-secondary);
        }
      }

      .post-date {
        font-size: var(--font-size-xs);
        color: var(--color-text-muted);
      }
    }
  }
}
</style>
