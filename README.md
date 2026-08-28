# AssetFlow

企业资产全生命周期管理与移动盘点平台（个人项目 MVP）。项目采用 Spring Boot 分层设计，按资产台账、审批、盘点、折旧边界组织业务，后续可拆分为 Spring Cloud 微服务。

## 已实现

- 资产入库、查询与状态管理
- 领用/调拨/报废审批，以及审批单据快照和版本校验
- 移动盘点记录，支持 `FOUND` / `MISSING` 结果
- 按月直线法自动折旧和账面净值计算
- Spring Security + HMAC JWT 风格 Token 鉴权（演示实现）
- 全局异常响应、Actuator 健康检查、演示数据

## 启动

```bash
mvn spring-boot:run
```

默认端口 `8080`。演示账号：`admin/admin123`、`operator/operator123`。

## API 示例

```bash
# 登录
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"username":"admin","password":"admin123"}'
# 创建资产（将 TOKEN 替换为登录返回值）
curl -X POST http://localhost:8080/api/assets -H "Authorization: Bearer TOKEN" -H "Content-Type: application/json" -d '{"assetCode":"AF-001","name":"MacBook Pro","category":"IT设备","originalValue":12999,"department":"研发中心","owner":"李四"}'
# 计算折旧
curl http://localhost:8080/api/assets/{id}/depreciation -H "Authorization: Bearer TOKEN"
```

## 生产化路线

将内存仓储替换为 MySQL/PostgreSQL，接入 RocketMQ Outbox 事件表与幂等消费；按 `asset-service`、`approval-service`、`inventory-service`、`depreciation-service` 拆分部署，并将 Token 密钥放入配置中心。
