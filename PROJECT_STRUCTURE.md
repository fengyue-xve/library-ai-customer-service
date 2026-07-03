# 项目结构说明

当前项目采用前后端分离结构，后端和前端保存在同一个项目目录下，便于学习、演示和提交 GitHub。

```text
智能客服/
├── backend/             Spring Boot 后端工程
├── frontend/            Vue 前端工程
├── README.md            项目总说明，后续可补充
└── PROJECT_STRUCTURE.md 当前结构说明
```

## 后端

后端路径：

```text
backend/src/main/java/com/example/kefu
```

主要能力：

- 用户注册登录
- JWT 鉴权
- 会话管理
- 消息管理
- 知识库文档管理
- 知识库关键词检索
- Redis 缓存知识库检索结果
- DeepSeek API 调用
- Prompt 构造
- AI 调用日志

## 前端

前端路径：

```text
frontend
```

主要能力：

- 登录注册
- 智能问答
- 会话列表
- 知识库管理
- 调用日志查看

## 启动顺序

1. 启动 MySQL。
2. 启动 Ubuntu 中的 Redis。
3. 进入 `backend` 后启动 Spring Boot 后端。
4. 进入 `frontend` 后启动 Vue 前端。

后端：

```bash
cd backend
mvn spring-boot:run
```

前端：

```bash
cd frontend
npm install
npm run dev
```
