# 校园生活小助手 (Campus Assistant)

校园生活小助手是一个基于Spring Boot和MyBatis的失物招领管理系统，提供用户注册登录、失物信息发布、查询、修改和删除等功能。(天气预报功能在前端接入和风天气API实现)

## 项目简介

该系统主要面向校园用户，帮助解决校园内失物招领信息分散、难以查找的问题。用户可以通过系统发布失物或招领信息，也可以查询他人发布的相关信息。

## 技术栈

- **后端框架**: Spring Boot 3.5.6
- **持久层框架**: MyBatis
- **数据库**: MySQL
- **构建工具**: Maven
- **Java版本**: Java 23

## 功能模块

### 1. 用户认证模块
- 用户注册（带用户名重复检查和格式验证）
- 用户登录
- 用户信息管理

### 2. 失物招领模块
- 失物信息列表查询
- 失物信息发布
- 失物信息修改
- 失物信息删除
- 失物信息搜索（按名称和分类）

## 项目结构

```
campus-assistant/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── CampusAssistantApplication.java  (启动类)
│   │   │       ├── controller/                     (控制器层)
│   │   │       ├── mapper/                         (数据访问层)
│   │   │       ├── pojo/                           (实体类)
│   │   │       └── service/                        (业务逻辑层)
│   │   │           └── impl/                       (业务逻辑实现)
│   │   └── resources/
│   │       ├── application.yml                     (配置文件)
│   │       ├── static/                             (静态资源)
│   │       └── templates/                          (模板文件)
│   └── test/                                       (测试代码)
├── pom.xml                                         (Maven配置文件)
└── README.md                                       (项目说明文件)
```

## 数据库设计

### 用户表 (users)
```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);
```

### 失物招领表 (lost_found)
```sql
CREATE TABLE lost_found (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    type INT NOT NULL,                    -- 类型：1失物 2招领
    category_code INT NOT NULL,           -- 分类代码
    description TEXT,                     -- 描述
    contact VARCHAR(100),                 -- 联系方式
    location VARCHAR(100),                -- 地点
    lost_time DATETIME,                   -- 丢失时间
    create_time DATETIME,                 -- 创建时间
    update_time DATETIME,                 -- 更新时间
    user_id INT                           -- 用户ID
);
```

## API接口

### 用户认证接口

#### 注册
- **URL**: `/login/register`
- **方法**: POST
- **参数**: 
  ```json
  {
    "username": "用户名",
    "password": "密码"
  }
  ```

#### 登录
- **URL**: `/login`
- **方法**: POST
- **参数**: 
  ```json
  {
    "username": "用户名",
    "password": "密码"
  }
  ```

### 失物招领接口

#### 获取失物招领列表
- **URL**: `/lost-found`
- **方法**: GET

#### 添加失物招领信息
- **URL**: `/lost-found`
- **方法**: POST
- **参数**: 
  ```json
  {
    "name": "物品名称",
    "type": 1,            
    "categoryCode": 3,    
    "description": "物品描述",
    "contact": "联系方式",
    "location": "地点",
    "lostTime": "2024-10-01T19:30:00"
  }
  ```

#### 修改失物招领信息
- **URL**: `/lost-found`
- **方法**: PATCH
- **参数**: 同添加接口

#### 删除失物招领信息
- **URL**: `/lost-found/{id}`
- **方法**: DELETE

#### 搜索失物招领信息
- **URL**: `/lost-found/search`
- **方法**: GET
- **参数**: 
  - `name`: 物品名称（可选）
  - `categoryCode`: 分类代码（可选）

## 配置说明

根据个人数据表位置在 `src/main/resources/application.yml` 中配置数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/lost_found
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root
    password: 1234
```

## 运行方式

1. 确保已安装Java 17和Maven
2. 创建MySQL数据库 `lost_found`
3. 执行数据库脚本创建表结构
4. 修改 `application.yml` 中的数据库连接配置
5. 在项目根目录执行以下命令：

```bash
mvn clean install
mvn spring-boot:run
```

或者打包后运行：

```bash
mvn clean package
java -jar target/campus-assistant-0.0.1-SNAPSHOT.jar
```

## 注意事项

1. 项目默认运行在8081端口（如需修改在yml文件中修改配置）
2. 前后端分离架构，前端需单独部署
3. 用户密码未进行加密存储，生产环境需增加加密处理
4. 项目中使用了Lombok插件，IDE需要安装相应插件支持

## 许可证
作者:Elaineye周
本项目仅供学习交流使用。