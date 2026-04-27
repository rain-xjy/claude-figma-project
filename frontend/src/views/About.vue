<template>
  <div class="about-page">
    <AppHeader />

    <main class="main">
      <div class="container">
        <!-- Hero Section -->
        <section class="hero">
          <div class="hero-avatar">
            <img src="https://api.dicebear.com/7.x/avataaars/svg?seed=techauthor" alt="Avatar" />
          </div>
          <div class="hero-info">
            <h1 class="hero-title">你好，我是 TechAuthored</h1>
            <p class="hero-subtitle">全栈开发工程师 | 技术作者 | 开源贡献者</p>
            <p class="hero-desc">
              热爱技术，专注于 Vue.js、Spring Boot、云原生等领域的开发与分享。
              希望通过技术博客帮助更多开发者成长，共同探索技术的无限可能。
            </p>
            <div class="hero-links">
              <a href="#" class="hero-link">
                <svg width="18" height="18" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M12 0C5.37 0 0 5.37 0 12c0 5.31 3.435 9.795 8.205 11.385.6.105.825-.255.825-.57 0-.285-.015-1.23-.015-2.235-3.015.555-3.795-.735-4.035-1.41-.135-.345-.72-1.41-1.23-1.695-.42-.225-1.02-.78-.015-.795.945-.015 1.62.87 1.845 1.23 1.08 1.815 2.805 1.305 3.495.99.105-.78.42-1.305.765-1.605-2.67-.3-5.46-1.335-5.46-5.925 0-1.305.465-2.385 1.23-3.225-.12-.3-.54-1.53.12-3.18 0 0 1.005-.315 3.3 1.23.96-.27 1.98-.405 3-.405s2.04.135 3 .405c2.295-1.56 3.3-1.23 3.3-1.23.66 1.65.24 2.88.12 3.18.765.84 1.23 1.905 1.23 3.225 0 4.605-2.805 5.625-5.475 5.925.435.375.81 1.095.81 2.22 0 1.605-.015 2.895-.015 3.3 0 .315.225.69.825.57A12.02 12.02 0 0024 12c0-6.63-5.37-12-12-12z"/>
                </svg>
                GitHub
              </a>
              <a href="#" class="hero-link">
                <svg width="18" height="18" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M20 4H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 4l-8 5-8-5V6l8 5 8-5v2z"/>
                </svg>
                联系我
              </a>
            </div>
          </div>
        </section>

        <!-- Skills Bento Grid -->
        <section class="skills-section">
          <h2 class="section-title">技能专长</h2>
          <div class="skills-bento">
            <div class="bento-card development">
              <div class="bento-icon">💻</div>
              <h3 class="bento-title">Development</h3>
              <p class="bento-desc">5 年+全栈开发经验，精通 Vue.js、React、Spring Boot、Node.js 等主流技术栈</p>
              <div class="bento-tags">
                <span class="bento-tag">Vue.js</span>
                <span class="bento-tag">React</span>
                <span class="bento-tag">Spring Boot</span>
                <span class="bento-tag">Node.js</span>
                <span class="bento-tag">TypeScript</span>
              </div>
            </div>
            <div class="bento-card design">
              <div class="bento-icon">🎨</div>
              <h3 class="bento-title">Design</h3>
              <p class="bento-desc">追求极致的用户体验，擅长响应式设计、UI/UX 设计与前端性能优化</p>
              <div class="bento-tags">
                <span class="bento-tag">Figma</span>
                <span class="bento-tag">CSS/Sass</span>
                <span class="bento-tag">动画</span>
              </div>
            </div>
          </div>
        </section>

        <!-- Timeline -->
        <section class="timeline-section">
          <h2 class="section-title">经历与成就</h2>
          <div class="timeline">
            <div class="timeline-item" v-for="item in timeline" :key="item.year">
              <div class="timeline-year">{{ item.year }}</div>
              <div class="timeline-content">
                <h3 class="timeline-title">{{ item.title }}</h3>
                <p class="timeline-desc">{{ item.desc }}</p>
              </div>
            </div>
          </div>
        </section>

        <!-- CTA Section -->
        <section class="cta-section">
          <h2 class="cta-title">开始探索技术的世界</h2>
          <p class="cta-desc">订阅博客，获取最新技术文章与实战经验</p>
          <div class="cta-social">
            <a href="#" class="cta-btn">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                <path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/>
              </svg>
              Twitter
            </a>
            <a href="#" class="cta-btn">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                <path d="M12 0C5.37 0 0 5.37 0 12c0 5.31 3.435 9.795 8.205 11.385.6.105.825-.255.825-.57 0-.285-.015-1.23-.015-2.235-3.015.555-3.795-.735-4.035-1.41-.135-.345-.72-1.41-1.23-1.695-.42-.225-1.02-.78-.015-.795.945-.015 1.62.87 1.845 1.23 1.08 1.815 2.805 1.305 3.495.99.105-.78.42-1.305.765-1.605-2.67-.3-5.46-1.335-5.46-5.925 0-1.305.465-2.385 1.23-3.225-.12-.3-.54-1.53.12-3.18 0 0 1.005-.315 3.3 1.23.96-.27 1.98-.405 3-.405s2.04.135 3 .405c2.295-1.56 3.3-1.23 3.3-1.23.66 1.65.24 2.88.12 3.18.765.84 1.23 1.905 1.23 3.225 0 4.605-2.805 5.625-5.475 5.925.435.375.81 1.095.81 2.22 0 1.605-.015 2.895-.015 3.3 0 .315.225.69.825.57A12.02 12.02 0 0024 12c0-6.63-5.37-12-12-12z"/>
              </svg>
              GitHub
            </a>
            <a href="#" class="cta-btn">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                <path d="M20 4H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 4l-8 5-8-5V6l8 5 8-5v2z"/>
              </svg>
              邮箱
            </a>
          </div>
        </section>
      </div>
    </main>

    <AppFooter />
  </div>
</template>

<script setup>
import AppHeader from '@/components/AppHeader.vue'
import AppFooter from '@/components/AppFooter.vue'

const timeline = [
  {
    year: '2024',
    title: '技术博客正式上线',
    desc: '创建 TechAuthored 技术博客，分享全栈开发经验与前沿技术见解'
  },
  {
    year: '2022',
    title: '成为开源贡献者',
    desc: '参与多个开源项目，为 Vue.js、Spring Boot 等项目提交 PR'
  },
  {
    year: '2019',
    title: '开始全栈开发之路',
    desc: '从零开始学习 Vue.js 和 Spring Boot，踏上了全栈开发的技术之旅'
  }
]
</script>

<style lang="scss" scoped>
.about-page {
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

// Hero Section
.hero {
  display: flex;
  align-items: center;
  gap: var(--spacing-3xl);
  background: var(--color-white);
  padding: var(--spacing-3xl);
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-sm);
  margin-bottom: var(--spacing-3xl);

  .hero-avatar {
    width: 160px;
    height: 160px;
    border-radius: var(--radius-lg);
    overflow: hidden;
    flex-shrink: 0;
    border: 4px solid var(--color-primary);
    box-shadow: var(--shadow-md);

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }
  }

  .hero-info {
    flex: 1;

    .hero-title {
      font-size: var(--font-size-3xl);
      font-weight: 700;
      color: var(--color-text);
      margin-bottom: var(--spacing-sm);
    }

    .hero-subtitle {
      font-size: var(--font-size-base);
      color: var(--color-primary);
      font-weight: 500;
      margin-bottom: var(--spacing-lg);
    }

    .hero-desc {
      font-size: var(--font-size-base);
      color: var(--color-text-secondary);
      line-height: 1.7;
      margin-bottom: var(--spacing-xl);
    }

    .hero-links {
      display: flex;
      gap: var(--spacing-lg);

      .hero-link {
        display: inline-flex;
        align-items: center;
        gap: var(--spacing-sm);
        padding: var(--spacing-md) var(--spacing-xl);
        background: var(--color-secondary);
        color: var(--color-text);
        font-size: var(--font-size-sm);
        font-weight: 500;
        border-radius: var(--radius-full);
        transition: all var(--transition-fast);

        &:hover {
          background: var(--color-primary);
          color: var(--color-white);
          transform: translateY(-2px);
        }
      }
    }
  }
}

// Section Title
.section-title {
  font-size: var(--font-size-xl);
  font-weight: 600;
  color: var(--color-text);
  margin-bottom: var(--spacing-xl);
}

// Skills Section
.skills-section {
  margin-bottom: var(--spacing-4xl);

  .skills-bento {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: var(--spacing-xl);
  }

  .bento-card {
    background: var(--color-white);
    padding: var(--spacing-xl);
    border-radius: var(--radius-md);
    box-shadow: var(--shadow-sm);

    .bento-icon {
      font-size: 32px;
      margin-bottom: var(--spacing-md);
    }

    .bento-title {
      font-size: var(--font-size-lg);
      font-weight: 600;
      color: var(--color-text);
      margin-bottom: var(--spacing-sm);
    }

    .bento-desc {
      font-size: var(--font-size-sm);
      color: var(--color-text-secondary);
      line-height: 1.6;
      margin-bottom: var(--spacing-lg);
    }

    .bento-tags {
      display: flex;
      flex-wrap: wrap;
      gap: var(--spacing-sm);

      .bento-tag {
        padding: var(--spacing-xs) var(--spacing-md);
        background: var(--color-secondary);
        color: var(--color-text-secondary);
        font-size: var(--font-size-xs);
        border-radius: var(--radius-full);
      }
    }

    &.development .bento-icon { font-size: 36px; }
    &.design .bento-icon { font-size: 36px; }
  }
}

// Timeline Section
.timeline-section {
  margin-bottom: var(--spacing-4xl);

  .timeline {
    background: var(--color-white);
    padding: var(--spacing-xl);
    border-radius: var(--radius-md);
    box-shadow: var(--shadow-sm);
  }

  .timeline-item {
    display: flex;
    gap: var(--spacing-xl);
    padding: var(--spacing-lg) 0;
    border-bottom: 1px solid var(--color-border);

    &:last-child {
      border-bottom: none;
    }

    .timeline-year {
      font-size: var(--font-size-lg);
      font-weight: 700;
      color: var(--color-primary);
      min-width: 60px;
    }

    .timeline-content {
      flex: 1;

      .timeline-title {
        font-size: var(--font-size-base);
        font-weight: 600;
        color: var(--color-text);
        margin-bottom: var(--spacing-xs);
      }

      .timeline-desc {
        font-size: var(--font-size-sm);
        color: var(--color-text-secondary);
        line-height: 1.6;
      }
    }
  }
}

// CTA Section
.cta-section {
  background: linear-gradient(135deg, #165dff 0%, #0047cf 100%);
  padding: var(--spacing-3xl);
  border-radius: var(--radius-lg);
  text-align: center;
  color: var(--color-white);
  margin-bottom: var(--spacing-3xl);

  .cta-title {
    font-size: var(--font-size-2xl);
    font-weight: 700;
    margin-bottom: var(--spacing-md);
  }

  .cta-desc {
    font-size: var(--font-size-base);
    opacity: 0.9;
    margin-bottom: var(--spacing-xl);
  }

  .cta-social {
    display: flex;
    justify-content: center;
    gap: var(--spacing-lg);

    .cta-btn {
      display: inline-flex;
      align-items: center;
      gap: var(--spacing-sm);
      padding: var(--spacing-md) var(--spacing-xl);
      background: var(--color-white);
      color: var(--color-primary);
      font-size: var(--font-size-sm);
      font-weight: 600;
      border-radius: var(--radius-full);
      transition: all var(--transition-fast);

      &:hover {
        transform: translateY(-2px);
        box-shadow: var(--shadow-md);
      }
    }
  }
}
</style>
