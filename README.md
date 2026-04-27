# TechAuthored - 技术博客全栈项目

基于 Vue3 + Spring Boot 的现代化技术博客系统。

## 项目结构

```
D:\project\vue-model\
├── frontend/                 # Vue3 前端项目
│   ├── src/
│   │   ├── api/             # API 请求封装
│   │   ├── assets/          # 静态资源
│   │   ├── components/       # 公共组件
│   │   ├── router/          # 路由配置
│   │   ├── store/           # Pinia 状态管理
│   │   ├── views/           # 页面组件
│   │   ├── App.vue          # 根组件
│   │   └── main.js          # 入口文件
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
│
├── backend/                  # Spring Boot 后端项目
│   ├── src/main/java/com/techauthored/
│   │   ├── config/          # 配置类
│   │   ├── controller/       # 控制器
│   │   ├── dto/             # 数据传输对象
│   │   ├── entity/          # 实体类
│   │   ├── repository/      # 数据访问层
│   │   ├── security/        # 安全相关
│   │   └── service/         # 业务逻辑层
│   ├── src/main/resources/
│   │   └── application.yml  # 配置文件
│   └── pom.xml
│
└── README.md
```

## 技术栈

### 前端
- Vue 3.4 + Vite 5
- Vue Router 4
- Pinia 2 (状态管理)
- Axios (HTTP 客户端)
- Element Plus (UI 组件库)
- Sass (样式预处理)

### 后端
- Spring Boot 3.2
- Spring Security (安全框架)
- Spring Data JPA (ORM)
- MySQL 8 (数据库)
- JWT (身份认证)
- Lombok (简化代码)

## 设计规范 (来自 Figma)

- 主色: #165dff (蓝色)
- 强调色: #ff6a00 (橙色)
- 字体: Inter + Noto Sans SC
- 圆角: 8px / 12px / 16px
- 阴影: 0 2px 8px rgba(0,0,0,0.06) 等

## 快速开始

### 前置条件
- Node.js 18+
- JDK 17+
- MySQL 8+
- Maven 3.8+

### 1. 数据库设置

```sql
CREATE DATABASE techauthored DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 启动后端

```bash
cd backend
# 修改 src/main/resources/application.yml 中的数据库配置
mvn spring-boot:run
```

后端地址: http://localhost:8080

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端地址: http://localhost:5173

## 页面路由

| 路径 | 页面 |
|------|------|
| / | 首页 |
| /category | 分类页 |
| /about | 关于页 |

## API 接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/v1/articles/featured | 获取精选文章 |
| GET | /api/v1/articles/latest | 获取最新文章 |
| GET | /api/v1/articles/trending | 获取热门文章 |
| GET | /api/v1/articles/{id} | 获取文章详情 |
| GET | /api/v1/categories | 获取所有分类 |
| GET | /api/v1/categories/{id} | 获取分类详情 |

## 页面预览

### 首页
- 精选文章横幅
- AI 助手组件
- 分类标签
- 热门文章排行
- 标签云
- 最新文章列表

### 分类页
- 分类卡片网格
- 文章列表

### 关于页
- 个人介绍 Hero
- 技能 Bento 网格
- 时间线
- 社交链接 CTA
