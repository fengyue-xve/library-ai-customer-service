# 图书馆智能客服系统

一个基于 Spring Boot + Vue 3 的图书馆智能客服系统，支持用户登录、会话管理、知识库维护、AI 问答、Redis 缓存和 AI 调用日志记录。

## 项目结构

```text
.
├── backend/      Spring Boot 后端
├── frontend/     Vue 3 前端
└── PROJECT_STRUCTURE.md
```

## 技术栈

后端：

- Java 21
- Spring Boot 3.1.5
- MyBatis-Plus 3.5.5
- MySQL 8
- Redis
- JWT
- BCrypt
- DeepSeek API

前端：

- Vue 3
- Vite
- Element Plus
- Axios
- Vue Router

## 核心功能

- 用户注册和登录
- JWT 鉴权
- 智能客服会话管理
- 聊天消息持久化
- 图书馆知识库管理
- 基于关键词的知识库检索
- Redis 缓存知识库检索结果
- DeepSeek 大模型问答
- AI 调用日志记录

## 后端启动

进入后端目录：

```bash
cd backend
```

配置环境变量：

```bash
MYSQL_PASSWORD=你的MySQL密码
DEEPSEEK_API_KEY=你的DeepSeek密钥
REDIS_HOST=你的Redis地址
```

Windows PowerShell 示例：

```powershell
$env:MYSQL_PASSWORD="你的MySQL密码"
$env:DEEPSEEK_API_KEY="你的DeepSeek密钥"
$env:REDIS_HOST="localhost"
mvn spring-boot:run
```

默认后端端口：

```text
http://localhost:8080
```

## 前端启动

进入前端目录：

```bash
cd frontend
npm install
npm run dev
```

默认前端地址：

```text
http://localhost:5173
```

前端通过 Vite 代理访问后端：

```text
/api -> http://localhost:8080
```

## 环境变量

后端配置位于：

```text
backend/src/main/resources/application.yml
```

主要环境变量：

| 变量名 | 说明 | 默认值 |
| --- | --- | --- |
| MYSQL_URL | MySQL 连接地址 | jdbc:mysql://localhost:3306/kefu... |
| MYSQL_USERNAME | MySQL 用户名 | root |
| MYSQL_PASSWORD | MySQL 密码 | 无 |
| REDIS_HOST | Redis 地址 | localhost |
| REDIS_PORT | Redis 端口 | 6379 |
| DEEPSEEK_API_KEY | DeepSeek API Key | 无 |
| DEEPSEEK_BASE_URL | DeepSeek API 地址 | https://api.deepseek.com/v1 |
| DEEPSEEK_MODEL | 模型名称 | deepseek-chat |

## 说明

本项目用于学习 Java 后端开发和 AI 应用后端集成，重点展示传统后端 CRUD、JWT 鉴权、Redis 缓存、知识库检索和大模型调用链路。
