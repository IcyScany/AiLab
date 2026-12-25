# 启动项目

## 1. 配置 Deepseek API Key

设置环境变量：
```bash
# macOS/Linux
export DEEPSEEK_API_KEY=sk_your_key_here

# Windows PowerShell
$env:DEEPSEEK_API_KEY='sk_your_key_here'
```

或编辑 `backend/src/main/resources/application.yml`：
```yaml
deepseek:
  api:
    key: sk_your_key_here
```

## 2. 启动后端（Java Spring Boot）

**终端1：**
```bash
cd backend
mvn spring-boot:run
```

后端运行在 `http://localhost:8080/api`

验证：
```bash
curl http://localhost:8080/api/chat/health
```

## 3. 启动前端（Expo）

**终端2：**
```bash
npm install --legacy-peer-deps
npm start -- --clear
```

然后选择：
- `w` - Web（推荐先用这个）
- `i` - iOS 模拟器
- `a` - Android 模拟器

## 4. 测试应用

1. 创建新对话
2. 发送消息
3. 应该看到 AI 的回复

## 常见问题

**后端无法启动**
- 确保 Java 17+ 已安装：`java -version`
- 确保 Maven 已安装：`mvn -version`

**前端无法连接后端**
- 确保后端正在运行
- 检查 API_BASE_URL 是否正确

**消息无法保存**
- 检查 `data/` 目录是否存在且可写
