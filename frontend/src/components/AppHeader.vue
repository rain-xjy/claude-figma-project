<template>
  <header class="header">
    <div class="header-container">
      <div class="header-left">
        <router-link to="/" class="logo">
          <span class="logo-icon">📘</span>
          <span class="logo-text">TechAuthored</span>
        </router-link>
        <nav class="nav">
          <router-link to="/" class="nav-link">首页</router-link>
          <router-link to="/category" class="nav-link">分类</router-link>
          <router-link to="/about" class="nav-link">关于</router-link>
        </nav>
      </div>
      <div class="header-right">
        <div class="search-box">
          <el-icon class="search-icon"><Search /></el-icon>
          <input type="text" placeholder="搜索文章..." class="search-input" />
        </div>
        <el-dropdown trigger="click">
          <div class="user-avatar">
            <img src="https://api.dicebear.com/7.x/avataaars/svg?seed=techauthor" alt="用户头像" />
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item>个人中心</el-dropdown-item>
              <el-dropdown-item>写文章</el-dropdown-item>
              <el-dropdown-item divided>退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
  </header>
</template>

<script setup>
import { Search } from '@element-plus/icons-vue'
</script>

<style lang="scss" scoped>
.header {
  position: sticky;
  top: 0;
  z-index: 100;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(8px);
  border-bottom: 1px solid var(--color-border);
}

.header-container {
  display: flex;
  align-items: center;
  justify-content: space-between;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 var(--spacing-xl);
  height: 64px;
}

.header-left {
  display: flex;
  align-items: center;
  gap: var(--spacing-3xl);
}

.logo {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);

  .logo-icon {
    font-size: 24px;
  }

  .logo-text {
    font-size: var(--font-size-lg);
    font-weight: 700;
    color: var(--color-primary);
  }
}

.nav {
  display: flex;
  align-items: center;
  gap: var(--spacing-xl);

  .nav-link {
    font-size: var(--font-size-base);
    color: var(--color-text-secondary);
    transition: color var(--transition-fast);

    &:hover,
    &.router-link-active {
      color: var(--color-primary);
    }
  }
}

.header-right {
  display: flex;
  align-items: center;
  gap: var(--spacing-lg);
}

.search-box {
  position: relative;
  display: flex;
  align-items: center;

  .search-icon {
    position: absolute;
    left: 12px;
    color: var(--color-text-muted);
  }

  .search-input {
    width: 200px;
    height: 36px;
    padding: 0 var(--spacing-md) 0 36px;
    border: 1px solid var(--color-border);
    border-radius: var(--radius-full);
    font-size: var(--font-size-sm);
    background: var(--color-secondary);
    transition: all var(--transition-fast);

    &:focus {
      outline: none;
      border-color: var(--color-primary);
      background: var(--color-white);
      width: 260px;
    }

    &::placeholder {
      color: var(--color-text-muted);
    }
  }
}

.user-avatar {
  width: 36px;
  height: 36px;
  border-radius: var(--radius-full);
  overflow: hidden;
  cursor: pointer;
  border: 2px solid transparent;
  transition: border-color var(--transition-fast);

  &:hover {
    border-color: var(--color-primary);
  }

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
}
</style>
