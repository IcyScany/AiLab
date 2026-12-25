# AI Lab Backend - Spring Boot

Java Spring Boot 后端，集成 Deepseek API

## 前置要求

- Java 17+
- Maven 3.8+

## 配置

1. 创建 `.env` 文件或设置环境变量：
```bash
export DEEPSEEK_API_KEY=your_api_key_here
```

2. 编辑 `src/main/resources/application.yml`，配置 API Key

## 构建

```bash
mvn clean package
```

## 运行

### 开发模式
```bash
mvn spring-boot:run
```

### 生产构建后运行
```bash
java -jar target/ailab-backend-1.0.0.jar
```

## API 端点

### POST /api/chat
发送消息并获取 AI 回复

**请求**：
```json
{
  "message": "你好",
  "conversationId": "conv123"
}
```

**响应**：
```json
{
  "reply": "你好！很高兴认识你。",
  "conversationId": "conv123"
}
```

### GET /api/chat/health
健康检查

## 项目结构

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/ailab/
│   │   │   ├── controller/      # 控制器
│   │   │   ├── service/         # 业务逻辑
│   │   │   ├── dto/             # 数据对象
│   │   │   ├── model/           # 实体模型
│   │   │   └── AiLabBackendApplication.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
├── pom.xml
└── README.md
```

## 数据存储

对话数据存储在 `data/` 目录下，每个对话是一个 JSON 文件：
```
data/
├── conv1234567890.json
└── conv9876543210.json
```
