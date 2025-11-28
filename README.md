# Prompt Optimizer

Prompt Optimizer 是一个基于 Spring Boot 的微服务应用，用于优化和解释用户提示词。该服务通过 gRPC 与外部服务通信，提供提示词优化、意图检测和提示词丰富等功能。

## 功能特性

- **提示词优化**: 通过 gRPC 服务优化用户提供的提示词
- **意图检测**: 检测用户输入的意图类型
- **提示词丰富**: 根据用户反馈和关键词丰富提示词内容
- **RESTful API**: 提供标准的 REST API 接口
- **Swagger 文档**: 自动生成 API 文档
- **CORS 支持**: 支持跨域请求

## 技术栈

- Java 21
- Spring Boot 4.0.0
- gRPC (客户端和服务端)
- PostgreSQL 数据库
- Lombok
- Swagger/OpenAPI 3.0
- Gradle 构建工具

## 项目结构

```
src/
├── main/
│   ├── java/
│   │   └── com/ironion/prompt/optimizer/
│   │       ├── config/           # 配置类
│   │       ├── controller/       # REST 控制器
│   │       ├── dto/              # 数据传输对象
│   │       ├── entity/           # 实体类
│   │       ├── grpc/             # gRPC 客户端
│   │       ├── service/          # 服务接口和实现
│   │       └── PromptOptimizerApplication.java  # 主应用类
│   └── resources/
│       ├── application.yaml      # 应用配置
│       └── sql/                 # SQL 脚本
└── test/                        # 测试代码
    └── java/
        └── com/ironion/prompt/optimizer/
            ├── config/          # 配置类测试
            ├── controller/      # 控制器测试
            ├── dto/             # DTO 测试
            ├── entity/          # 实体类测试
            ├── grpc/            # gRPC 客户端测试
            └── service/         # 服务层测试
```

## API 接口

### 1. 优化提示词

```
POST /prompt/optimize
```

优化用户提供的提示词。

### 2. 检测意图

```
POST /prompt/detect-intent
```

检测用户输入的意图类型。

### 3. 丰富提示词

```
POST /prompt/enrich
```

根据用户反馈和关键词丰富提示词内容。

## 配置说明

### 应用配置 (application.yaml)

```yaml
server:
  port: 8080  # 服务端口

spring:
  application:
    name: prompt-optimizer
  datasource:
    url: jdbc:postgresql://localhost:5432/intent_db  # 数据库连接
    username: postgres
    password: postgres

grpc:
  client:
    prompt-service:
      address: 'static://localhost:50051'  # gRPC 服务地址
      plaintext: true  # 明文传输

cors:
  allowed:
    origins: http://localhost:3000  # 允许的跨域来源
    methods: GET,POST,PUT,DELETE,OPTIONS  # 允许的 HTTP 方法
```

## 快速开始

### 环境要求

- Java 21 或更高版本
- PostgreSQL 数据库
- Gradle 构建工具

### 构建项目

```bash
./gradlew build
```

### 运行应用

```bash
./gradlew bootRun
```

或者

```bash
java -jar build/libs/prompt-interpreter-0.0.1-SNAPSHOT.jar
```

### 访问 API 文档

启动应用后，可以通过以下地址访问 Swagger UI：

```
http://localhost:8080/swagger-ui.html
```

## 测试

运行单元测试：

```bash
./gradlew test
```

本项目包含全面的测试覆盖，包括：
- 控制器层测试
- 服务层测试
- gRPC 客户端测试
- DTO 和实体类测试
- 配置类测试
