# 校园招聘管理系统 (CampusRecruitment)

一个基于 Spring Boot + Thymeleaf + H2 的校园招聘管理平台，支持企业注册、岗位发布、学生简历投递、面试安排和 Offer 管理。

## 技术栈

- **后端**: Java 17 + Spring Boot 3.2 + Spring Security + Spring Data JPA
- **前端**: Thymeleaf + Bootstrap 5 + Bootstrap Icons
- **数据库**: H2 (内存数据库)
- **构建工具**: Maven

## 功能特性

- 企业注册与信息管理
- 招聘岗位发布、搜索与管理
- 学生简历创建与投递
- 申请状态跟踪
- 面试安排与结果管理
- Offer 发放与接受管理
- 管理后台统计面板
- 基于角色的权限控制 (管理员 / HR / 学生)

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+

### 运行项目

```bash
cd repo
mvn spring-boot:run
```

启动后访问: http://localhost:8080

### 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| HR | hr | hr123 |
| 学生 | student | student123 |

## 项目结构

```
repo/
├── pom.xml
├── src/main/java/com/recruit/
│   ├── RecruitApplication.java          # 启动类
│   ├── config/                          # 配置类
│   │   ├── SecurityConfig.java          # Spring Security 配置
│   │   ├── WebConfig.java               # Web MVC 配置
│   │   └── DataInitializer.java         # 种子数据初始化
│   ├── model/                           # 实体类
│   │   ├── Company.java                 # 企业
│   │   ├── Job.java                     # 岗位
│   │   ├── Student.java                 # 学生
│   │   ├── Resume.java                  # 简历
│   │   ├── Application.java             # 申请
│   │   ├── Interview.java               # 面试
│   │   ├── Offer.java                   # Offer
│   │   └── User.java                    # 用户
│   ├── repository/                      # 数据访问层
│   ├── service/                         # 业务逻辑层
│   ├── controller/                      # 控制器层
│   ├── dto/                             # 数据传输对象
│   └── exception/                       # 异常处理
├── src/main/resources/
│   ├── application.properties           # 应用配置
│   ├── templates/                       # Thymeleaf 模板
│   └── static/                          # 静态资源
└── src/test/java/                       # 测试代码
```

## 数据库

H2 内存数据库，应用启动时自动创建表结构并初始化种子数据。

H2 控制台: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:recruitdb`
- 用户名: `sa`
- 密码: 留空

## Docker 部署

```bash
docker build -t campus-recruit -f ../Dockerfile .
docker run -p 8080:8080 -p 22:22 campus-recruit
```

## 许可证

MIT License