# RBAC-
基于 RBAC 的前后端分离权限管理系统，支持用户、角色、菜单、动态路由与接口权限控制。
# RBAC 权限管理系统

基于 **RBAC（Role-Based Access Control，基于角色的访问控制）** 模型实现的前后端分离权限管理系统。系统通过“用户—角色—菜单/权限”的关联关系，实现动态菜单、动态路由、角色授权和接口权限控制，可作为企业后台管理系统的权限管理基础项目。

## 项目简介

本项目采用前后端分离架构，前端使用 Vue.js 构建管理后台页面，后端使用 Spring Boot 提供 RESTful API。系统使用 Spring Security 和 JWT 完成身份认证与接口鉴权，使用 MyBatis-Plus 完成数据库操作，使用 MySQL 存储用户、角色、菜单及关联关系，使用 Redis 存储验证码等临时数据，可视化用的是Redis Insight。测试接口使用的工具是postman。

系统主要解决企业应用中的权限控制问题，支持用户管理、角色管理、菜单管理、权限分配、动态路由和动态菜单等功能。不同角色登录后，只能访问已分配的菜单和功能，后端接口也会进行相应的权限校验。

## 技术栈

### 前端技术栈

| 技术 | 说明 |
|---|---|
| Vue.js | 渐进式 JavaScript 框架，用于构建前端页面 |
| Vue Router | 官方路由管理器，用于页面跳转和动态路由 |
| Vuex | 状态管理模式，用于保存用户信息、Token 和菜单数据 |
| Element UI / Element Plus | 基于 Vue 的后台管理组件库，具体版本以 `package.json` 为准 |
| Axios | 基于 Promise 的 HTTP 请求库，用于调用后端接口 |

### 后端技术栈

| 技术 | 说明 |
|---|---|
| Spring Boot | 快速开发框架，用于构建后端服务 |
| Spring Security | 安全框架，用于认证、授权和接口访问控制 |
| JWT | 令牌认证，用于实现无状态登录 |
| MyBatis-Plus | ORM 框架，用于简化数据库增删改查操作 |
| Redis | 缓存数据库，用于存储验证码、权限缓存等数据 |
| MySQL | 关系型数据库，用于存储业务数据和权限数据 |

### 其他技术

- RESTful API
- 统一响应结果
- 全局异常处理
- 图形验证码
- BCrypt 密码加密
- 前端路由守卫
- 后端方法级权限校验
- 分页查询
- 树形菜单结构

## 系统架构

```text
Vue 前端应用
    │
    │ Axios / REST API
    ▼
Spring Boot 后端服务
    ├── Controller：接收请求、参数校验、返回统一结果
    ├── Service：处理业务逻辑和事务
    ├── Mapper：完成数据库访问
    ├── Spring Security：身份认证与权限校验
    └── JWT Filter：解析 Token 并建立认证上下文
    │
    ├── MySQL：存储用户、角色、菜单及关联关系
    └── Redis：存储验证码、权限缓存等高频数据
