# 教学科研管理系统（Spring Boot + Vue3）

中国计量大学研究生课程项目 ——《工程基础与创新设计 B》。

本项目在 [若依 RuoYi-Vue](https://gitee.com/y_project/RuoYi-Vue) 开源框架基础上进行**二次开发**，
实现了一套前后端分离的教学科研管理系统，并独立完成了「科研管理」「数据管理」等业务模块。

## 技术栈

- **后端**：Spring Boot + MyBatis + MySQL，Spring Security + JWT 认证、Redis 缓存、PageHelper 分页（运行端口 8880）
- **前端**：Vue3 + TypeScript + Vite + Element Plus，axios 请求封装，高德地图 JS API 可视化
- **工具**：Maven 多模块、IntelliJ IDEA、VS Code、Navicat

## 目录结构

```
teach-research-system/
├── RuoYi-Vue-Svn/        后端（Maven 多模块，自定义业务在 ruoyi-teach 模块）
└── VueProjectFront/      前端（Vue3 + TypeScript）
```

## 主要自建模块

| 模块 | 说明 |
|------|------|
| 科研项目 | 完整增删改查、条件检索、唯一校验、CSV 导出 |
| 科研论文 | 完整增删改查，按级别（SCI/EI/核心）统计 |
| 科研业绩点 | 无独立数据表，由论文与项目数据按作者实时聚合计分排行 |
| 搅拌桩施工监测 | 完整增删改查（新建 `mixing_pile` 表） |
| 报警器地图 / 地图模式 | 基于高德地图 JS API 的点位标记与热力图可视化 |

## 运行说明

### 后端
1. IntelliJ IDEA 打开 `RuoYi-Vue-Svn/`
2. 启动 MySQL，创建数据库 `vueworkdb_teach` 并导入表结构
3. 修改 `ruoyi-admin/src/main/resources/application-druid.yml` 中的数据库
   用户名与密码（仓库中密码已脱敏为 `your_db_password`）
4. 运行 `ruoyi-admin` 模块的启动类（端口 8880）

### 前端
```bash
cd VueProjectFront
npm install
npm run dev
```
高德地图功能需在 `src/utils/amap.ts` 中填入高德 Web 端 Key。

## 说明

本项目用于课程学习，框架部分版权归若依（RuoYi）原作者所有，自建业务模块为本人完成。
