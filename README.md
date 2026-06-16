# springboot-template

Spring Boot JDBC 项目模板，包含一个简单的用户 CRUD API。

## 技术栈

- Java 17
- Spring Boot
- Spring Web MVC
- Spring JDBC
- MySQL

## 项目结构

```text
Controller -> Service -> DAO -> Database
```

- `controller`：处理 HTTP 请求和响应
- `service`：处理业务逻辑
- `dao`：使用 `JdbcTemplate` 处理数据库访问
- `database`：MySQL 数据库

## 数据库配置

编辑 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/gym?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: 114514
    driver-class-name: com.mysql.cj.jdbc.Driver
```

当前 CRUD 代码使用 MySQL 表 `user`，并假定主键列为 `id`。

示例表结构：

```sql
create table `user` (
  id bigint primary key auto_increment,
  username varchar(50),
  password varchar(100),
  age int
);
```

## API 接口

```text
GET    /users        查询用户列表
GET    /users/{id}   根据 ID 查询用户
POST   /users        创建用户
PUT    /users/{id}   根据 ID 更新用户
DELETE /users/{id}   根据 ID 删除用户
```

创建用户请求示例：

```json
{
  "username": "tom",
  "password": "123456",
  "age": 18
}
```

更新用户请求示例：

```json
{
  "username": "jack",
  "age": 20
}
```

## 运行项目

```bash
./mvnw spring-boot:run
```

然后访问：

```text
http://localhost:8080/users
```