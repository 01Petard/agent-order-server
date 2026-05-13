# agent-order-server — 订单 MCP 服务

基于 Spring Boot 3 + Spring AI MCP Server 的独立订单管理微服务，通过 MCP (Model Context Protocol) 协议向外暴露订单操作工具。

> **注意**：当前版本已将订单服务逻辑集成到 `agent-client-server` 中，此服务作为独立部署备选方案。直接启动 `agent-client-server` 即可使用完整订单功能，无需部署此服务。

## 技术栈

| 模块      | 选型                                    |
|---------|----------------------------------------|
| 框架      | Spring Boot 3.5.3                      |
| MCP 协议  | spring-ai-starter-mcp-server-webmvc    |
| 数据存储   | 内存（`ArrayList`）                       |
| Java    | 17+                                    |
| 构建工具   | Maven                                  |

## 项目结构

```
src/main/java/cn/sg/orderserver/
├── OrderServerApplication.java   # 启动类
├── config/
│   └── McpConfiguration.java     # MCP 工具注册
├── controller/
│   └── OrderController.java      # REST 接口
├── mcp/
│   └── OrderMcpController.java   # MCP @Tool 定义
├── service/
│   ├── OrderService.java         # 订单服务接口
│   └── impl/OrderServiceImpl.java # 内存实现
├── entity/
│   └── Order.java                # 订单实体
└── dto/
    ├── CreateOrderCmd.java       # 创建订单请求
    └── CreateOrderResponse.java  # 创建订单响应
```

## 配置

```yaml
server:
  port: 8083

spring:
  ai:
    mcp:
      server:
        enabled: true
        name: order-service
        version: 1.0.0
        description: Order Management Service
```

## 启动方式

```bash
cd agent-order-server

# 编译
mvn clean package -DskipTests

# 运行
java -jar target/order-server-0.0.1-SNAPSHOT.jar
```

默认监听 `http://localhost:8083`

## MCP Tools

MCP 方式暴露以下工具供 AI Agent 调用（通过 `spring-ai-starter-mcp-server-webmvc` 暴露）：

| 工具名           | 说明         | 参数                                          |
|---------------|------------|---------------------------------------------|
| `createOrder` | 创建订单       | userId, userName, userPhone, price, itemName |
| `orderDetail` | 查询订单详情     | orderNumber                                  |
| `userOrder`   | 查询用户的所有订单  | userId                                       |
| `orderCancel` | 取消/退款订单    | orderNumber                                  |

## REST API

| 方法   | 路径               | 说明     |
|------|------------------|--------|
| POST | `/order/list`    | 订单列表   |
| POST | `/order/complete` | 完成订单   |
| POST | `/order/cancel`  | 取消订单   |

## 部署说明

### 独立部署

```bash
# 构建
mvn clean package -DskipTests

# 运行
java -jar target/order-server-0.0.1-SNAPSHOT.jar --server.port=8083
```

### 与 agent-client-server 配合

`agent-client-server` 默认已集成订单业务逻辑，无需启动此服务也可使用完整订单功能。
