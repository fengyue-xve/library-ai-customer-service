# 图书馆智能客服系统前端

这是智能客服项目的最小可用前端，采用 Vue 3 + Vite + Element Plus 实现。

## 功能

- 用户登录、注册
- JWT 本地保存和请求头自动携带
- 智能问答页面
- 会话列表和历史消息展示
- 知识库文档新增、修改、删除、查询
- AI 调用日志查询

## 启动

```bash
npm install
npm run dev
```

默认访问：

```text
http://localhost:5173
```

前端通过 Vite 代理访问后端：

```text
/api -> http://localhost:8080
```

## 后端要求

启动后端 Spring Boot 服务：

```text
http://localhost:8080
```

当前前端依赖的后端接口：

```text
POST /api/user/login
POST /api/user/register
POST /api/conversation
GET  /api/conversation/list
GET  /api/conversation/{conversationId}/messages
POST /api/chat/send
GET  /api/kb/document/list
POST /api/kb/document
PUT  /api/kb/document/{id}
DELETE /api/kb/document/{id}
GET  /api/ai/log/list
```

## 目录

```text
src/api         请求封装和接口方法
src/router      前端路由
src/views       页面组件
src/styles.css  全局样式
```
