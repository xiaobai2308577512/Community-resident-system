-- 社区居民信息管理系统 - MySQL 建库脚本（也可由 JPA ddl-auto 自动建表）
CREATE DATABASE IF NOT EXISTS community_db
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE community_db;

-- 若使用纯 SQL 初始化，可取消注释以下建表语句；本项目默认由 Spring JPA 根据实体自动维护表结构。
