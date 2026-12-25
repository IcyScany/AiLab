# AI Lab - Deepseek Chat Tool

一个基于 Expo + React Native + Node.js 的 AI 聊天应用，使用 Deepseek API 作为后端 LLM。

## ✨ 功能特点

- 📱 跨平台（iOS、Android、Web）
- 💬 实时聊天界面
- 📝 对话历史保存（本地持久化）
- 🤖 集成 Deepseek API
- 🎨 简洁美观的 UI
- ⚡ 快速响应

## 🏗️ 架构

```
┌─────────────────────────────────────┐
│  Mobile/Web (Expo + React Native)   │
│  - Conversation List                 │
│  - Chat Screen                       │
│  - Message History (AsyncStorage)    │
└──────────────────┬──────────────────┘
                   │ HTTP/REST
                   ▼
┌──────────────────────────────────────┐
│  Node.js Backend (Express)           │
│  - Chat API                          │
│  - Conversation Management           │
│  - Local File Storage                │
└──────────────────┬──────────────────┘
                   │ API Call
                   ▼
         ┌─────────────────────┐
         │  Deepseek API       │
         │  (AI Model)         │
         └─────────────────────┘
```

## 📋 快速开始

### 前置要求

- Node.js >= 16
- npm / yarn
- Deepseek API Key（从 https://platform.deepseek.com 获取）

### 1️⃣ 安装依赖

```bash
# 前端
npm install --legacy-peer-deps

# 后端
cd backend
npm install
cd ..
```

### 2️⃣ 配置 API Key

编辑 `backend/.env`：

```env
DEEPSEEK_API_KEY=sk_your_api_key_here
```

### 3️⃣ 启动项目

**终端1 - 后端：**
```bash
cd backend
npm start
```

**终端2 - 前端：**
```bash
npm start
```

然后选择：
- `i` - iOS 模拟器
- `a` - Android 模拟器  
- `w` - Web 浏览器
- 扫描二维码 - Expo Go 应用（真实设备）

## 📁 项目结构

```
ailab/
├── App.tsx                           # 应用入口
├── src/
│   ├── app/                          # Expo Router 路由
│   │   ├── _layout.tsx              # 路由配置
│   │   ├── index.tsx                # 对话列表屏幕
│   │   └── chat/
│   │       └── index.tsx            # 聊天屏幕
│   ├── components/
│   │   └── ChatMessage.tsx          # 消息气泡组件
│   └── hooks/
│       └── useChat.ts               # 聊天逻辑 hook
├── backend/
│   ├── src/
│   │   ├── index.js                 # 服务器入口
│   │   ├── routes/
│   │   │   └── chat.js              # 聊天路由
│   │   └── services/
│   │       ├── deepseek.js          # Deepseek API 集成
│   │       └── storage.js           # 文件存储
│   ├── data/                        # 对话历史存储
│   ├── .env                         # 环境变量
│   └── package.json
├── package.json
├── tsconfig.json
├── SETUP.md                         # 详细设置指南
└── README.md                        # 本文件
```

## 🔌 API 端点

### POST /api/chat
发送消息并获取 AI 回复

**请求：**
```json
{
  "message": "你好，你能做什么？",
  "conversationId": "conv_12345"
}
```

**响应：**
```json
{
  "reply": "你好！我是 Deepseek AI...",
  "conversationId": "conv_12345"
}
```

### GET /api/chat/history/:conversationId
获取对话历史

**响应：**
```json
{
  "conversationId": "conv_12345",
  "history": [
    {"role": "user", "content": "你好", "timestamp": "..."},
    {"role": "assistant", "content": "你好！", "timestamp": "..."}
  ]
}
```

## 🚀 开发命令

```bash
# 类型检查
npx tsc --noEmit

# 代码检查
npx expo lint

# 诊断
npx expo-doctor

# 后端开发（自动重启）
cd backend
npm run dev
```

## 📲 部署

### 前端部署
- 本地测试：`npm start`
- EAS 构建：`npx eas build`
- Expo Go：扫描二维码

### 后端部署
- 本地：`npm start`
- 云服务（Heroku/Railway/Vercel）：修改 `API_BASE_URL` 指向云端地址

## 🛠️ 技术栈

**前端：**
- React Native / Expo
- TypeScript
- Expo Router
- AsyncStorage

**后端：**
- Node.js / Express
- Deepseek API
- File Storage

## 📝 功能列表

- [x] 基础对话
- [x] 多对话管理
- [x] 消息历史保存
- [x] Deepseek 集成
- [ ] 流式响应
- [ ] 用户认证
- [ ] 文件上传
- [ ] 数据库存储
- [ ] 消息编辑/删除
- [ ] 对话分享

## ⚠️ 注意事项

1. **API Key 安全**：
   - 不要在代码中硬编码 API Key
   - 使用 `.env` 文件管理敏感信息
   - 生产环境使用环境变量

2. **网络配置**：
   - 本地开发：后端在 `localhost:3001`
   - 移动设备：使用实际 IP 地址
   - 添加 CORS 支持

3. **数据存储**：
   - 前端：AsyncStorage（本地）
   - 后端：JSON 文件（开发用）
   - 生产：迁移到数据库

## 🐛 常见问题

**Q: 后端无法连接**
A: 确保后端运行在 `http://localhost:3001`，检查防火墙设置

**Q: API Key 不生效**
A: 重新检查 `.env` 文件中的 Key，确保没有空格或特殊字符

**Q: 消息无法保存**
A: 检查 `backend/data/` 目录权限

**Q: 在真实设备上无法连接后端**
A: 使用电脑的实际 IP 地址替换 `localhost`

## 📚 参考资源

- [Expo 文档](https://docs.expo.dev)
- [Expo Router](https://docs.expo.dev/router/introduction/)
- [Deepseek API](https://platform.deepseek.com)
- [React Native](https://reactnative.dev)

## 📄 许可证

MIT

## 👨‍💻 下一步改进

1. 实现流式响应（SSE）提升用户体验
2. 添加消息搜索功能
3. 支持 Markdown 渲染
4. 添加语音输入/输出
5. 实现暗黑模式
6. 添加用户登录认证
7. 迁移到 PostgreSQL/MongoDB
8. 部署到云平台

---

**有任何问题？** 查看 [SETUP.md](./SETUP.md) 获取更详细的设置指南。
