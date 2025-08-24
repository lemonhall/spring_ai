# 🚀 Spring AI 项目快速使用指南

## 环境要求

### 必需环境
- **Java 17+** - [下载地址](https://adoptium.net/)
- **Maven 3.6+** - [下载地址](https://maven.apache.org/download.cgi)

### 推荐IDE
- **IntelliJ IDEA** (推荐)
- **Visual Studio Code** + Java Extension Pack
- **Eclipse**

## 🎯 启动方式

### 方式一：使用批处理脚本（Windows）
```bash
# 双击运行
start.bat
```

### 方式二：使用Maven命令
```bash
mvn spring-boot:run
```

### 方式三：使用IDE
1. 用IDE打开项目文件夹
2. 等待依赖下载完成
3. 运行 `SpringAiDemoApplication.java`

## 🔧 AI服务配置

### 选项1：本地Ollama（推荐）
```bash
# 1. 安装Ollama
# 访问 https://ollama.ai 下载

# 2. 安装模型
ollama pull llama2

# 3. 启动服务
ollama serve
```

### 选项2：OpenAI API
```bash
# 设置环境变量
set OPENAI_API_KEY=your_api_key_here
```

## 📱 访问应用
启动成功后访问：
- **首页**: http://localhost:8080
- **聊天界面**: http://localhost:8080/chat

## ⚡ 功能演示

### 1. 聊天对话
- 访问聊天页面
- 输入问题，如："介绍一下Spring框架"

### 2. 代码生成
- 切换到"代码生成"标签
- 输入："创建一个用户登录方法"
- 选择编程语言

### 3. 文本总结
- 切换到"文本总结"标签
- 粘贴一段长文本

### 4. 语言翻译
- 切换到"翻译"标签
- 输入要翻译的文本

## 🐛 常见问题

### Q: 启动失败？
A: 检查Java和Maven是否正确安装并配置环境变量

### Q: AI功能不可用？
A: 确保已安装并启动Ollama，或配置了OpenAI API Key

### Q: 端口被占用？
A: 修改 `application.yml` 中的端口号

### Q: 依赖下载慢？
A: 配置Maven国内镜像源

## 📞 获取帮助
如有问题，请查看 `README.md` 获取详细信息。