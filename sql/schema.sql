-- ============================================================
-- 博客后台管理系统 建库建表脚本（MySQL 8）
-- 用法：mysql -u root -p < sql/schema.sql
-- 表结构依据 src/main/resources/mapper/*.xml 与 pojo 实体推导
-- ============================================================

CREATE DATABASE IF NOT EXISTS blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE blog;

-- 用户（管理员）表
CREATE TABLE IF NOT EXISTS `user` (
    id          INT          NOT NULL AUTO_INCREMENT,
    name        VARCHAR(50)  NOT NULL COMMENT '登录名',
    password    VARCHAR(100) NOT NULL COMMENT 'BCrypt 哈希（60 字符），禁止存明文',
    nick_name   VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    email       VARCHAR(100) DEFAULT NULL,
    phone       VARCHAR(20)  DEFAULT NULL,
    image       VARCHAR(255) DEFAULT NULL COMMENT '头像文件名，经 /pic/** 访问',
    status      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1 正常 0 禁用',
    role        TINYINT      NOT NULL DEFAULT 0 COMMENT '角色',
    deleted     TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除：0 未删 1 已删',
    gmt_create  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    gmt_modified DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_name (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- 博客分类表
CREATE TABLE IF NOT EXISTS blog_type (
    id   INT         NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT '分类名',
    PRIMARY KEY (id),
    UNIQUE KEY uk_blog_type_name (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- 博客表
CREATE TABLE IF NOT EXISTS blog (
    id           INT          NOT NULL AUTO_INCREMENT,
    title        VARCHAR(200) NOT NULL COMMENT '标题',
    image        VARCHAR(255) DEFAULT NULL COMMENT '封面图文件名，经 /pic/** 访问',
    click_count  INT          NOT NULL DEFAULT 0 COMMENT '点击量',
    content      LONGTEXT     COMMENT '正文（KindEditor 富文本 HTML）',
    type_id      INT          DEFAULT NULL COMMENT '分类 id，关联 blog_type.id',
    status       TINYINT      NOT NULL DEFAULT 1,
    deleted      TINYINT      NOT NULL DEFAULT 0,
    gmt_create   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    gmt_modified DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_blog_type_id (type_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- 示例分类
INSERT INTO blog_type (name) VALUES ('技术'), ('生活'), ('随笔')
    ON DUPLICATE KEY UPDATE name = VALUES(name);

-- 示例管理员账号
-- 注意：password 列必须填 BCrypt 哈希，不能填明文。
-- 生成方式二选一：
--   1) 启动应用后，用「管理员管理 - 新增」创建用户，Service 层会自动哈希；
--   2) 用任意 BCrypt 工具生成哈希后，把下面 '<在此粘贴 BCrypt 哈希>' 替换掉再执行本行。
-- INSERT INTO `user` (name, password, email, status, role)
-- VALUES ('admin', '<在此粘贴 BCrypt 哈希>', 'admin@example.com', 1, 1);
