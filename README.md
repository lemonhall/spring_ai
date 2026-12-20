# Spring AI 演示项目

🤖 一个完整的Spring AI框架体验项目，展示了如何集成和使用Spring AI的各种功能。

## 🌟 功能特性

- **💬 智能聊天** - 与AI进行自然对话
- **💻 代码生成** - 根据描述生成各种编程语言的代码
- **📝 文本总结** - AI驱动的文本摘要功能
- **🌍 语言翻译** - 多语言翻译服务
- **🎨 美观界面** - 现代化的Web界面
- **🔗 REST API** - 完整的API接口

## 🛠️ 技术栈

- **Spring Boot 3.2.0** - 主框架
- **Spring AI 0.8.1** - AI集成框架
- **Thymeleaf** - 模板引擎
- **Maven** - 构建工具
- **Java 17+** - 运行环境

## 🚀 快速开始

### 前置要求

- Java 17 或更高版本
- Maven 3.6 或更高版本

### 1. 克隆项目

```bash
git clone <your-repo-url>
cd spring-ai-demo
```

### 2. 配置AI服务

项目支持两种AI服务：

#### 方式一：使用Ollama（推荐，免费本地运行）

1. 安装Ollama
   ```bash
   # 访问 https://ollama.ai 下载安装
   ```

2. 下载模型
   ```bash
   ollama pull llama2
   # 或者其他模型：ollama pull codellama, ollama pull mistral
   ```

3. 启动Ollama服务
   ```bash
   ollama serve
   ```

#### 方式二：使用OpenAI API

1. 获取OpenAI API Key
2. 设置环境变量：
   ```bash
   export OPENAI_API_KEY=your_api_key_here
   ```
   
   或在`src/main/resources/application.yml`中配置：
   ```yaml
   spring:
     ai:
       openai:
         api-key: your_api_key_here
   ```

### 3. 运行项目

```bash
mvn spring-boot:run
```

### 4. 访问应用

打开浏览器访问：http://localhost:8080

## 📖 使用说明

### Web界面

- **首页** (`/`) - 项目介绍和功能概览
- **聊天页面** (`/chat`) - 完整的AI交互界面

### API接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/api/chat` | POST | 简单聊天 |
| `/api/generate-code` | POST | 代码生成 |
| `/api/summarize` | POST | 文本总结 |
| `/api/translate` | POST | 语言翻译 |
| `/api/status` | GET | 服务状态检查 |

#### API请求示例

**聊天接口：**
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "你好，请介绍一下Spring框架"}'
```

**代码生成接口：**
```bash
curl -X POST http://localhost:8080/api/generate-code \
  -H "Content-Type: application/json" \
  -d '{"description": "创建一个用户实体类", "language": "Java"}'
```

**文本总结接口：**
```bash
curl -X POST http://localhost:8080/api/summarize \
  -H "Content-Type: application/json" \
  -d '{"text": "很长的文本内容..."}'
```

**翻译接口：**
```bash
curl -X POST http://localhost:8080/api/translate \
  -H "Content-Type: application/json" \
  -d '{"text": "Hello World", "targetLanguage": "中文"}'
```

## 📁 项目结构

```
spring-ai-demo/
├── src/
│   └── main/
│       ├── java/com/example/springai/
│       │   ├── SpringAiDemoApplication.java    # 主应用类
│       │   ├── controller/
│       │   │   └── AiChatController.java       # REST控制器
│       │   └── service/
│       │       └── AiChatService.java          # AI服务类
│       └── resources/
│           ├── application.yml                 # 配置文件
│           └── templates/
│               ├── index.html                  # 首页模板
│               └── chat.html                   # 聊天页面模板
├── pom.xml                                     # Maven配置
└── README.md                                   # 项目说明
```

## ⚙️ 配置说明

### application.yml配置项

```yaml
spring:
  ai:
    # OpenAI配置
    openai:
      api-key: ${OPENAI_API_KEY:your-openai-api-key-here}
      chat:
        options:
          model: gpt-3.5-turbo
          temperature: 0.7
          max-tokens: 1000
    
    # Ollama配置
    ollama:
      base-url: http://localhost:11434
      chat:
        options:
          model: llama2
          temperature: 0.7
```

### 可用的Ollama模型

- `llama2` - 通用对话模型
- `codellama` - 代码生成专用模型
- `mistral` - 轻量级高性能模型
- `neural-chat` - 对话优化模型

## 🔧 自定义扩展

### 添加新的AI功能

1. 在`AiChatService`中添加新方法
2. 在`AiChatController`中添加对应的API端点
3. 更新前端界面（如需要）

### 集成其他AI服务

Spring AI还支持：
- Azure OpenAI
- Anthropic Claude
- Hugging Face
- Vertex AI

## 🐛 常见问题

### Q: AI服务显示未配置？
A: 确保已正确安装并启动Ollama，或配置了有效的OpenAI API Key。

### Q: Ollama连接失败？
A: 检查Ollama服务是否在运行（`ollama serve`），确认端口11434可访问。

### Q: OpenAI API调用失败？
A: 验证API Key是否正确，检查网络连接和API配额。

### Q: 代码生成质量不佳？
A: 尝试更详细的描述，或切换到代码专用模型如`codellama`。

## 📝 更新日志

### v1.0.0
- 初始版本发布
- 支持基础聊天功能
- 集成OpenAI和Ollama
- 提供Web界面和REST API
- 支持代码生成、文本总结、翻译功能

## 🤝 贡献

欢迎提交Issue和Pull Request！

## 📄 许可证

本项目采用MIT许可证 - 查看[LICENSE](LICENSE)文件了解详情。

## 🔗 相关链接

- [Spring AI官方文档](https://docs.spring.io/spring-ai/docs/current/reference/html/)
- [Ollama官网](https://ollama.ai/)
- [OpenAI API文档](https://platform.openai.com/docs)

---

🎉 **开始你的Spring AI之旅吧！**

---

> **License notice (2026-12-20):** this repository is licensed under the **MIT + NO CLAUDE License (MITNC-1.0)** — see [LICENSE](LICENSE). It supersedes earlier license statements in this README. Third-party components keep their original licenses. Upstream license: https://github.com/the-shop/mitnc
