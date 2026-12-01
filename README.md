# 博客后台管理系统（Spring Boot）

2024 年实训项目的复盘修复版：一个带登录的博客后台管理系统，包含用户管理、博客管理与分类统计图表。

## 功能

- **登录与会话管理**：基于 HttpSession 的登录/退出，`LoginInterceptor` 拦截未登录请求并跳转登录页；密码以 BCrypt 哈希存储与校验，历史明文密码在登录成功后自动升级为哈希
- **用户（管理员）管理**：新增、单条/批量删除、分页 + 姓名/邮箱模糊查询（LayUI 表格）
- **博客管理**：新增、单条/批量删除、分页 + 标题模糊查询；KindEditor 富文本编辑正文
- **图片上传**：UUID 重命名、扩展名白名单（jpg/jpeg/png/gif）、单文件 5MB 限制、保存目录可配置，经 `/pic/**` 虚拟路径访问
- **分类统计**：按博客分类 JOIN + GROUP BY 统计数量，ECharts 图表展示

## 技术栈

- Spring Boot 2.7.2 / Java 17 / Spring MVC
- MyBatis（XML Mapper + 动态 SQL）+ PageHelper 分页插件
- MySQL 8
- Thymeleaf + LayUI + Bootstrap 3 + jQuery，前端图表 ECharts，富文本 KindEditor
- 密码哈希：spring-security-crypto 的 BCryptPasswordEncoder（仅用哈希工具，不引入整套 Spring Security）
- Lombok

> 说明：本项目使用的是 MyBatis，不是 Spring Data JPA；没有评论功能。

## 目录结构

```
src/main/java/com/jia/springboot1
├── Springboot1Application.java   启动类（@MapperScan）
├── config/WebConfig.java         拦截器注册 + /pic/** 资源映射
├── controller/                   User / Blog / Upload / ECharts
├── service/ + service/impl/      业务层（写操作带 @Transactional）
├── mapper/                       MyBatis 接口
├── interceptor/LoginInterceptor.java
├── pojo/                         User / Blog / query / vo
└── util/                         Result / LayUITableResult / PasswordUtil
src/main/resources
├── application.properties
├── mapper/                       UserMapper.xml / BlogMapper.xml
├── templates/                    login / index / user_* / blog_* / echarts
└── static/                       layui / bootstrap / kindeditor / echarts 等
sql/schema.sql                    建库建表 + 示例分类
```

## 运行方式

环境要求：JDK 17、Maven、MySQL 8。

```bash
# 1. 建库建表
mysql -u root -p < sql/schema.sql

# 2. 设置数据库账号密码（不要写进配置文件）
export DB_USER=root
export DB_PASSWORD=你的数据库密码
# 可选：自定义上传目录
# export UPLOAD_PATH=/data/blog-uploads/

# 3. 启动
mvn spring-boot:run
```

访问 http://localhost:8080/user/toLogin 。首次使用先按 `sql/schema.sql` 中注释的方式创建管理员账号（通过应用内「管理员管理 - 新增」创建的用户密码会自动哈希）。

## 修复记录（2026-11-30 复盘修复）

本版本在原始实训代码基础上做了以下修复，原始缺陷详见审阅记录：

1. **登录拦截器真正生效**：`LoginInterceptor.java` 原位于项目根目录的 `interceptor/` 文件夹、不在 `src/main/java` 内、根本不参与编译，现已移入 `src/main/java/com/jia/springboot1/interceptor/`；`WebConfig` 原包名为模板残留的 `com.situ.springboot.config`、不在启动类扫描范围内，现改为 `com.jia.springboot1.config`，并真正实现了 `addInterceptors`（拦截 `/**`，放行 `/user/toLogin`、`/user/login`、`/static/**`、`/pic/**`）。
2. **EChartsController 包名修复**：由 `com.situ.springboot.controller` 改为 `com.jia.springboot1.controller`，`/echarts/*` 接口恢复注册。
3. **密码 BCrypt 化**：新增依赖 `spring-security-crypto` 与 `util/PasswordUtil`；登录改为按用户名查用户后用 BCrypt 校验，历史明文密码登录成功后自动回写哈希（透明升级）；新增用户时入库前哈希；用户列表查询改为显式列名，不再返回 password 列；删除了原按明文比对的 `login` 查询。
4. **上传加固与路径可配置**：上传目录改由配置项 `app.upload.path=${UPLOAD_PATH:uploads/}` 注入，不再写死 `D:\240220\mypic\`；`WebConfig` 的 `/pic/**` 映射同样取该配置；增加扩展名白名单（jpg/jpeg/png/gif）校验与 5MB 大小限制，目录不存在时自动创建。
5. **批量删除改一条 SQL + 事务**：User/Blog 两个 Mapper 新增 `deleteByIds`（`<foreach>` 拼 IN 子句），Service 的 `deleteAll` 单次调用完成；Service 写方法（add / deleteById / deleteAll，及会回写密码的 login）加 `@Transactional`，避免部分成功。
6. **代码清理**：删除整文件被注释的死代码 `UserController1.java`；pom 移除未使用的 Kotlin 依赖与 kotlin-maven-plugin、仅为 Kotlin 存在的 maven-compiler-plugin 执行覆盖、重复声明的 commons-io，并把 groupId 由模板残留的 `com.situ` 改为 `com.jia`；`User` 实体的 `gmtCreate`/`gmtModified` 类型由误写的 `Data` 改为 `java.util.Date`；删除 `BlogServiceImpl` 的重复 import；删除后台首页模板中指向不存在 JSP 页面的模板残留菜单；移除 IDE 文件 `springboot.iml`。
7. **配置去密**：`application.properties` 中数据库账号密码改为环境变量占位 `${DB_USER:root}` / `${DB_PASSWORD:}`，旧明文口令已移除（注意：旧口令曾进入原仓库 git 历史，公开仓库前应更换数据库口令）。

另新增：`sql/schema.sql`（建库建表 + 示例分类 + 管理员创建说明）、`.gitignore` 增加 `uploads/`。
