<template>
  <div class="category-page">
    <AppHeader />

    <main class="main">
      <div class="container">
        <header class="page-header">
          <h1 class="page-title">分类</h1>
          <p class="page-desc">探索不同技术领域的深度内容</p>
        </header>

        <div class="categories-grid">
          <div class="category-card" v-for="cat in categories" :key="cat.id">
            <div class="category-icon" :style="{ background: cat.bgColor }">
              <span>{{ cat.icon }}</span>
            </div>
            <div class="category-info">
              <h3 class="category-name">{{ cat.name }}</h3>
              <p class="category-desc">{{ cat.desc }}</p>
              <span class="category-count">{{ cat.count }} 篇文章</span>
            </div>
          </div>
        </div>

        <section class="articles-section">
          <h2 class="section-title">{{ currentCategory || '全部分类' }}</h2>
          <div class="articles-list">
            <article class="article-card" v-for="article in articles" :key="article.id">
              <div class="article-image">
                <img :src="article.image" :alt="article.title" />
              </div>
              <div class="article-content">
                <span class="article-category" :style="{ color: article.categoryColor }">{{ article.category }}</span>
                <h3 class="article-title">{{ article.title }}</h3>
                <p class="article-excerpt">{{ article.excerpt }}</p>
                <div class="article-meta">
                  <div class="author">
                    <img :src="article.authorAvatar" :alt="article.author" />
                    <span>{{ article.author }}</span>
                  </div>
                  <span class="date">{{ article.date }}</span>
                </div>
              </div>
            </article>
          </div>
        </section>
      </div>
    </main>

    <AppFooter />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import AppHeader from '@/components/AppHeader.vue'
import AppFooter from '@/components/AppFooter.vue'

const currentCategory = ref('')

const categories = ref([
  { id: 1, name: '前端开发', icon: '🎨', desc: 'Vue、React、TypeScript 等前端技术', count: 128, bgColor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
  { id: 2, name: '后端开发', icon: '⚙️', desc: 'Spring Boot、Node.js、Python 等后端技术', count: 96, bgColor: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
  { id: 3, name: '人工智能', icon: '🤖', desc: '机器学习、深度学习、AI 应用', count: 64, bgColor: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' },
  { id: 4, name: 'DevOps', icon: '🚀', desc: 'Docker、Kubernetes、CI/CD', count: 52, bgColor: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)' },
  { id: 5, name: '移动开发', icon: '📱', desc: 'iOS、Android、跨平台开发', count: 38, bgColor: 'linear-gradient(135deg, #fa709a 0%, #fee140 100%)' },
  { id: 6, name: '数据库', icon: '💾', desc: 'MySQL、Redis、MongoDB', count: 45, bgColor: 'linear-gradient(135deg, #a18cd1 0%, #fbc2eb 100%)' }
])

const articles = ref([
  {
    id: 1,
    title: 'Vue 3.4 新特性：SFC 语法改进与性能提升',
    excerpt: '深入解析 Vue 3.4 中的 SFC 语法改进、编译时优化以及新的 defineModel 宏。',
    category: '前端开发',
    categoryColor: '#667eea',
    image: 'https://images.unsplash.com/photo-1617400941196-56d5ae9d7e8a?w=600&q=80',
    author: '前端小明',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author2',
    date: '2024-03-14'
  },
  {
    id: 2,
    title: 'Spring Boot 3.2 响应式编程实战',
    excerpt: '全面解析 Spring Boot 3.2 的响应式编程支持，包括 WebFlux、Reactor 和 R2DBC。',
    category: '后端开发',
    categoryColor: '#f5576c',
    image: 'https://images.unsplash.com/photo-1555949963-aa79dcee981c?w=600&q=80',
    author: '后端老王',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author3',
    date: '2024-03-13'
  },
  {
    id: 3,
    title: 'LangChain 与大语言模型应用开发',
    excerpt: '使用 LangChain 框架快速构建基于 LLM 的智能应用，包含多个实战案例。',
    category: '人工智能',
    categoryColor: '#00f2fe',
    image: 'https://images.unsplash.com/photo-1677442136019-21780ecad995?w=600&q=80',
    author: 'AI 工程师',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author4',
    date: '2024-03-12'
  },
  {
    id: 4,
    title: 'Argo CD 进阶：多集群管理与 GitOps 最佳实践',
    excerpt: '深入探讨 Argo CD 在多集群环境下的应用，包括应用集、项目和集群管理。',
    category: 'DevOps',
    categoryColor: '#38f9d7',
    image: 'https://images.unsplash.com/photo-1667372393119-3d4c48d07fc9?w=600&q=80',
    author: '运维小李',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=author5',
    date: '2024-03-11'
  }
])
</script>

<style lang="scss" scoped>
.category-page {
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

.page-header {
  text-align: center;
  margin-bottom: var(--spacing-3xl);

  .page-title {
    font-size: var(--font-size-3xl);
    font-weight: 700;
    color: var(--color-text);
    margin-bottom: var(--spacing-md);
  }

  .page-desc {
    color: var(--color-text-secondary);
    font-size: var(--font-size-lg);
  }
}

.categories-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: var(--spacing-xl);
  margin-bottom: var(--spacing-4xl);
}

.category-card {
  display: flex;
  align-items: flex-start;
  gap: var(--spacing-lg);
  background: var(--color-white);
  padding: var(--spacing-xl);
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-sm);
  transition: all var(--transition-base);
  cursor: pointer;

  &:hover {
    transform: translateY(-4px);
    box-shadow: var(--shadow-md);
  }

  .category-icon {
    width: 56px;
    height: 56px;
    border-radius: var(--radius-md);
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 24px;
    flex-shrink: 0;
  }

  .category-info {
    flex: 1;

    .category-name {
      font-size: var(--font-size-base);
      font-weight: 600;
      color: var(--color-text);
      margin-bottom: var(--spacing-xs);
    }

    .category-desc {
      font-size: var(--font-size-sm);
      color: var(--color-text-secondary);
      margin-bottom: var(--spacing-sm);
      line-height: 1.5;
    }

    .category-count {
      font-size: var(--font-size-xs);
      color: var(--color-text-muted);
    }
  }
}

.articles-section {
  .section-title {
    font-size: var(--font-size-xl);
    font-weight: 600;
    color: var(--color-text);
    margin-bottom: var(--spacing-xl);
  }
}

.articles-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-xl);
}

.article-card {
  display: flex;
  background: var(--color-white);
  border-radius: var(--radius-md);
  overflow: hidden;
  box-shadow: var(--shadow-sm);
  transition: all var(--transition-base);

  &:hover {
    transform: translateX(4px);
    box-shadow: var(--shadow-md);
  }

  .article-image {
    width: 280px;
    height: 180px;
    flex-shrink: 0;

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }
  }

  .article-content {
    flex: 1;
    padding: var(--spacing-xl);
    display: flex;
    flex-direction: column;
    justify-content: center;

    .article-category {
      font-size: var(--font-size-xs);
      font-weight: 600;
      margin-bottom: var(--spacing-sm);
    }

    .article-title {
      font-size: var(--font-size-lg);
      font-weight: 600;
      color: var(--color-text);
      margin-bottom: var(--spacing-md);
      line-height: 1.4;
    }

    .article-excerpt {
      font-size: var(--font-size-sm);
      color: var(--color-text-secondary);
      line-height: 1.6;
      margin-bottom: var(--spacing-lg);
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }

    .article-meta {
      display: flex;
      align-items: center;
      justify-content: space-between;

      .author {
        display: flex;
        align-items: center;
        gap: var(--spacing-sm);

        img {
          width: 24px;
          height: 24px;
          border-radius: var(--radius-full);
        }

        span {
          font-size: var(--font-size-sm);
          color: var(--color-text-secondary);
        }
      }

      .date {
        font-size: var(--font-size-sm);
        color: var(--color-text-muted);
      }
    }
  }
}
</style>
