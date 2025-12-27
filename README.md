# Overwatch - 分布式机群监管系统

> 基于 Spring Cloud 和 Vue 3 构建的通过分布式架构，对机群进行实时监控的强壮系统。

## 📚 项目概览

**Overwatch** 是一个分布式监控系统，旨在收集、聚合和可视化来自多台远程机器的实时状态数据（CPU、负载、操作系统信息）。它允许管理员监控服务器健康状况，查看历史趋势，并执行远程管理命令。

### 核心特性
*   **实时监控**：每秒收集一次 CPU 使用率、系统负载和操作系统信息。
*   **分布式架构**：基于 **Spring Cloud** 的可扩展 Agent-Server 设计。
*   **服务发现**：使用 **Eureka** 进行动态服务注册与发现。
*   **远程管理**：支持向 Agent 发送远程命令（例如：重启、更新配置）。
*   **可视化大屏**：基于 **Vue 3** 和 **ECharts** 的现代化仪表盘，实时展示数据。
*   **多平台支持**：Agent 兼容 Linux, macOS 和 Windows 系统。

---

## 🏗 系统架构

系统采用微服务架构设计：

| 模块名称 | 端口 | 描述 |
| :--- | :--- | :--- |
| **overwatch-eureka** | `8761` | **注册中心**。管理所有组件的服务发现与注册。 |
| **overwatch-provider** | `9090` | **核心服务**。处理数据持久化 (MySQL) 和核心业务逻辑。 |
| **overwatch-web** | `8080` | **API 网关 / 后端入口**。前端访问的入口，通过 OpenFeign 转发请求。 |
| **overwatch-agent** | `随机`| **监控探针 (Agent)**。部署在目标机器上，负责采集并上报数据。 |
| **overwatch-ui** | `3000` | **前端界面**。基于 Vue 3 + Vite 的单页应用 (SPA)。 |

---

## 🛠 环境要求

*   **Java**: JDK 1.8+ (推荐 JDK 17 进行开发)
*   **Maven**: 3.6+
*   **Node.js**: 16+
*   **MySQL**: 5.7 或 8.0

---

## 🚀 安装与构建

### 1. 数据库设置
创建一个名为 `overwatch` 的 MySQL 数据库，并根据需要修改 `overwatch-provider/src/main/resources/application.yml` 中的数据库账号密码。
系统使用 MyBatis-Plus，通常可以自动处理基本映射，但请确保数据库服务已启动。

### 2. 构建后端
在项目根目录下，构建所有模块：
```bash
mvn clean install
```

### 3. 构建前端
进入 UI 目录并安装依赖：
```bash
cd overwatch-ui
npm install
npm run build
```

---

## ▶️ 运行说明

请严格按照以下顺序启动服务：

### 1. 启动基础服务
*   **运行 `overwatch-eureka`**:
    *   主类: `ustc.kane.overwatch.eureka.EurekaApplication`
    *   访问地址: `http://localhost:8761`

### 2. 启动后端服务
*   **运行 `overwatch-provider`**:
    *   主类: `ustc.kane.overwatch.provider.ProviderApplication`
    *   端口: `9090`
*   **运行 `overwatch-web`**:
    *   主类: `ustc.kane.overwatch.web.WebApplication`
    *   端口: `8080`

### 3. 启动 Agent (目标机器)
*   **运行 `overwatch-agent`**:
    *   主类: `ustc.kane.overwatch.agent.AgentApplication`
    *   **注意**: 如果连接远程服务器，请添加 VM 参数：
        `-Deureka.client.serviceUrl.defaultZone=http://<SERVER_IP>:8761/eureka/`

### 4. 启动前端
开发模式 (热重载):
```bash
cd overwatch-ui
npm run dev
```
访问仪表盘: `http://localhost:3000`

---

## 📦 部署指南

### 远程部署 Agent
1.  打包 Agent 模块: `mvn clean package -pl overwatch-agent -am`。
2.  将生成的 `overwatch-agent-1.0-SNAPSHOT.jar` 复制到目标机器。
3.  执行命令启动:
    ```bash
    java -jar overwatch-agent-1.0-SNAPSHOT.jar --eureka.client.serviceUrl.defaultZone=http://192.168.1.100:8761/eureka/
    ```

### 部署前端 (Nginx)
将 `overwatch-ui/dist` 文件夹复制到 Nginx 的 html 目录，并配置反向代理将 `/api` 请求转发到 `http://localhost:8080`。

---

## 👥 贡献者

*   **Group ID**: `ustc.kane`
*   **项目成员**: (已隐藏)

---
*Created for Software Architecture Course.*
