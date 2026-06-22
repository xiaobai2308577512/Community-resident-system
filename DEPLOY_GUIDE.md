# Railway 部署指南

## 社区居民信息管理系统 - 云端部署

---

## 一、部署前准备

### 1.1 需要准备的内容

| 项目 | 说明 | 必需 |
|------|------|------|
| GitHub 账号 | 用于托管代码 | 是 |
| Railway 账号 | 用于部署 | 是 |
| 代码上传到 GitHub | 让 Railway 能获取代码 | 是 |

### 1.2 项目已添加的文件

已在项目中添加以下文件：

1. `Dockerfile` - Docker 容器配置
2. `railway.json` - Railway 部署配置
3. `.gitignore` - Git 忽略文件

已修改以下文件：

1. `pom.xml` - 添加了 actuator 依赖（健康检查）
2. `application.yml` - 支持环境变量配置
3. `SecurityConfig.java` - 开放健康检查端点

---

## 二、部署步骤

### 第一步：将代码上传到 GitHub

1. **创建 GitHub 仓库**
   - 访问 https://github.com
   - 点击右上角 "+" -> "New repository"
   - 仓库名称：`community-resident-system`
   - 选择 "Private" 或 "Public"（公开仓库可免费部署）
   - 点击 "Create repository"

2. **在本地初始化 Git 并推送**
   ```bash
   # 进入项目目录
   cd c:\Users\Lenovo\Desktop\课设

   # 初始化 Git
   git init

   # 添加所有文件
   git add .

   # 提交
   git commit -m "添加部署配置"

   # 添加远程仓库（替换 YOUR_USERNAME 为你的GitHub用户名）
   git remote add origin https://github.com/YOUR_USERNAME/community-resident-system.git

   # 推送
   git branch -M main
   git push -u origin main
   ```

### 第二步：在 Railway 部署

1. **注册 Railway**
   - 访问 https://railway.app
   - 可以用 GitHub 账号登录

2. **创建新项目**
   - 点击 "New Project"
   - 选择 "Deploy from GitHub repo"
   - 授权 GitHub 并选择 `community-resident-system` 仓库

3. **添加 MySQL 数据库**
   - 在项目面板点击 "Add Plugin"
   - 选择 "MySQL"
   - Railway 会自动创建数据库并提供连接信息

4. **配置环境变量**
   - 点击部署的服务
   - 选择 "Variables" 标签
   - Railway 会自动添加 `DATABASE_URL`，格式如下：
   ```
   mysql://用户名:密码@主机:端口/数据库名
   ```
   - 如果需要，可以手动添加（可选）：
   ```
   JWT_SECRET=你的JWT密钥（可以不改，用默认的）
   JWT_EXPIRATION_MS=86400000
   ```

5. **部署**
   - Railway 会自动检测 Dockerfile 并开始构建
   - 等待构建完成（约3-5分钟）
   - 部署成功后，会分配一个 URL

### 第三步：访问应用

部署成功后，Railway 会提供类似这样的 URL：
```
https://community-resident-system.up.railway.app
```

这就是你的云端访问地址！

---

## 三、数据库初始化

首次部署时，Spring Boot JPA 会自动创建表结构。

但需要初始化数据的话，有两种方式：

### 方式1：使用 DataInitializer（推荐）

项目中的 `DataInitializer.java` 会在启动时自动创建初始数据，包括：
- 3个系统用户（admin, community, grid）
- 30+条房屋记录
- 25+条居民记录
- 其他演示数据

**注意**：DataInitializer 只在数据为空时才会插入。如果想重新初始化，可以：
1. 在 Railway 控制台重启服务
2. 或者清空数据库后再重启

### 方式2：手动执行 SQL

在 Railway 的 MySQL 控制台执行初始化脚本。

---

## 四、默认登录账号

部署后使用以下账号登录：

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 超级管理员 | admin | admin123 |
| 社区管理员 | community | community123 |
| 网格员 | grid | grid123 |

---

## 五、注意事项

### 5.1 免费额度

Railway 免费额度：
- 每月 $5 可用额度
- 构建时间约3-5分钟
- 30天无活动会自动休眠

### 5.2 唤醒应用

如果应用休眠（30天无活动），访问 URL 时会自动唤醒，可能需要等待10-20秒。

### 5.3 数据持久化

Railway 免费版的数据库在应用休眠时会被保留，但如果超过30天不活动，数据库可能会被清除。

**建议**：定期访问你的应用以保持活跃状态。

### 5.4 前端适配

目前前端是纯静态的，无需额外配置。应用部署后，前端会自动连接到后端 API。

但需要确保前端请求的 API 地址正确。由于使用的是相对路径 `/api/...`，所以只要前端和后端部署在同一个域名下就无需修改。

---

## 六、故障排查

### 部署失败

检查 Railway 的构建日志，常见问题：
- Dockerfile 语法错误
- Maven 依赖下载超时
- Java 版本不兼容

### 数据库连接失败

检查环境变量 `DATABASE_URL` 是否正确设置。

### 应用启动失败

查看 Railway 的运行时日志，常见问题：
- 端口配置错误（Railway 会设置 `$PORT` 环境变量）
- 数据库连接超时

---

## 七、成本估算

对于课程设计/学习用途：

| 项目 | 免费额度 | 费用 |
|------|----------|------|
| Railway 部署 | $5/月 | ¥0 |
| Railway MySQL | 包含在额度内 | ¥0 |
| GitHub | 免费 | ¥0 |
| **总计** | | **¥0** |

完全免费！

---

## 八、后续维护

### 更新代码

```bash
# 修改代码后
git add .
git commit -m "更新内容"
git push
```

Railway 会自动检测到 GitHub 上的更新并重新部署。

### 查看日志

在 Railway 控制台，点击部署的服务 -> "Logs" 查看运行日志。

### 重启服务

在 Railway 控制台，点击 "Redeploy" 重启服务。

---

如有问题，请查看 Railway 官方文档：https://docs.railway.app
