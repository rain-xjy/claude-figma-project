<template>
  <footer class="footer">
    <div class="footer-container">
      <div class="footer-main">
        <div class="footer-brand">
          <div class="footer-logo">
            <span class="logo-icon">📘</span>
            <span class="logo-text">TechAuthored</span>
          </div>
          <p class="footer-desc">专注技术博客，分享开发心得与前沿科技见解</p>
        </div>
        <div class="footer-links">
          <div class="footer-column">
            <h4 class="footer-title">导航</h4>
            <ul class="footer-list">
              <li><router-link to="/">首页</router-link></li>
              <li><router-link to="/category">分类</router-link></li>
              <li><router-link to="/about">关于</router-link></li>
            </ul>
          </div>
          <div class="footer-column">
            <h4 class="footer-title">法律</h4>
            <ul class="footer-list">
              <li><a href="#">隐私政策</a></li>
              <li><a href="#">服务条款</a></li>
              <li><a href="#">RSS</a></li>
            </ul>
          </div>
        </div>
        <div class="footer-social">
          <h4 class="footer-title">关注我</h4>
          <div class="social-icons">
            <a href="#" class="social-icon" title="GitHub">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                <path d="M12 0C5.37 0 0 5.37 0 12c0 5.31 3.435 9.795 8.205 11.385.6.105.825-.255.825-.57 0-.285-.015-1.23-.015-2.235-3.015.555-3.795-.735-4.035-1.41-.135-.345-.72-1.41-1.23-1.695-.42-.225-1.02-.78-.015-.795.945-.015 1.62.87 1.845 1.23 1.08 1.815 2.805 1.305 3.495.99.105-.78.42-1.305.765-1.605-2.67-.3-5.46-1.335-5.46-5.925 0-1.305.465-2.385 1.23-3.225-.12-.3-.54-1.53.12-3.18 0 0 1.005-.315 3.3 1.23.96-.27 1.98-.405 3-.405s2.04.135 3 .405c2.295-1.56 3.3-1.23 3.3-1.23.66 1.65.24 2.88.12 3.18.765.84 1.23 1.905 1.23 3.225 0 4.605-2.805 5.625-5.475 5.925.435.375.81 1.095.81 2.22 0 1.605-.015 2.895-.015 3.3 0 .315.225.69.825.57A12.02 12.02 0 0024 12c0-6.63-5.37-12-12-12z"/>
              </svg>
            </a>
            <a href="#" class="social-icon" title="Twitter">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                <path d="M23.953 4.57a10 10 0 01-2.825.775 4.958 4.958 0 002.163-2.723c-.951.555-2.005.959-3.127 1.184a4.92 4.92 0 00-8.384 4.482C7.69 8.095 4.067 6.13 1.64 3.162a4.822 4.822 0 00-.666 2.475c0 1.71.87 3.213 2.188 4.096a4.904 4.904 0 01-2.228-.616v.06a4.923 4.923 0 003.946 4.827 4.996 4.996 0 01-2.212.085 4.936 4.936 0 004.604 3.417 9.867 9.867 0 01-6.102 2.105c-.39 0-.779-.023-1.17-.067a13.995 13.995 0 007.557 2.209c9.053 0 13.998-7.496 13.998-13.985 0-.21 0-.42-.015-.63A9.935 9.935 0 0024 4.59z"/>
              </svg>
            </a>
            <a href="#" class="social-icon" title="邮箱">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
                <path d="M20 4H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 4l-8 5-8-5V6l8 5 8-5v2z"/>
              </svg>
            </a>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        <p class="copyright">© 2024 TechAuthored. All rights reserved.</p>
      </div>
    </div>
  </footer>
</template>

<script setup>
</script>

<style lang="scss" scoped>
.footer {
  background: var(--color-white);
  border-top: 1px solid var(--color-border);
  margin-top: var(--spacing-4xl);
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 var(--spacing-xl);
}

.footer-main {
  display: grid;
  grid-template-columns: 1.5fr 1fr 1fr;
  gap: var(--spacing-3xl);
  padding: var(--spacing-3xl) 0;
}

.footer-brand {
  .footer-logo {
    display: flex;
    align-items: center;
    gap: var(--spacing-sm);
    margin-bottom: var(--spacing-lg);

    .logo-icon {
      font-size: 24px;
    }

    .logo-text {
      font-size: var(--font-size-lg);
      font-weight: 700;
      color: var(--color-primary);
    }
  }

  .footer-desc {
    color: var(--color-text-secondary);
    font-size: var(--font-size-sm);
    max-width: 280px;
  }
}

.footer-links {
  display: flex;
  gap: var(--spacing-3xl);
}

.footer-column {
  .footer-title {
    font-size: var(--font-size-sm);
    font-weight: 600;
    color: var(--color-text);
    margin-bottom: var(--spacing-lg);
  }

  .footer-list {
    display: flex;
    flex-direction: column;
    gap: var(--spacing-md);

    li a {
      color: var(--color-text-secondary);
      font-size: var(--font-size-sm);
      transition: color var(--transition-fast);

      &:hover {
        color: var(--color-primary);
      }
    }
  }
}

.footer-social {
  .footer-title {
    font-size: var(--font-size-sm);
    font-weight: 600;
    color: var(--color-text);
    margin-bottom: var(--spacing-lg);
  }

  .social-icons {
    display: flex;
    gap: var(--spacing-md);
  }

  .social-icon {
    display: flex;
    align-items: center;
    justify-content: center;
    width: 40px;
    height: 40px;
    border-radius: var(--radius-sm);
    background: var(--color-secondary);
    color: var(--color-text-secondary);
    transition: all var(--transition-fast);

    &:hover {
      background: var(--color-primary);
      color: var(--color-white);
      transform: translateY(-2px);
    }
  }
}

.footer-bottom {
  padding: var(--spacing-xl) 0;
  border-top: 1px solid var(--color-border);

  .copyright {
    color: var(--color-text-muted);
    font-size: var(--font-size-xs);
    text-align: center;
  }
}
</style>
