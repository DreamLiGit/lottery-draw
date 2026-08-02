# 幸运抽奖活动

一个面向 Vue 3 入门学习的前后端分离示例：前端展示奖品列表、剩余抽奖次数和中奖结果，后端提供抽奖及重置次数接口。

## 技术栈

- 前端：Vue 3、Vite、Axios
- 后端：Spring Boot 3、Java 17、Maven

## 环境要求

Spring Boot 3 要求 Java 17 或更高版本。请确认 `mvn -version` 中的 `Java version` 为 17；若仍显示 Java 8，可在 PowerShell 当前窗口临时切换：

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

## 启动后端

在 `backend` 目录执行：

```bash
mvn spring-boot:run
```

服务默认运行在 `http://localhost:8080`。

## 启动前端

在 `frontend` 目录执行：

```bash
npm install
npm run dev
```

打开命令行显示的地址（通常为 `http://localhost:5173`）。Vite 已配置将 `/api` 请求代理到后端。

## 接口

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| GET | `/api/lottery/activity` | 获取活动、奖品和剩余次数 |
| POST | `/api/lottery/draw` | 抽一次奖 |
| POST | `/api/lottery/reset` | 重置为 3 次抽奖机会 |

> 此示例把数据保存在内存中，重启后端会恢复初始状态。真实活动应接入数据库、登录鉴权及防刷机制。
