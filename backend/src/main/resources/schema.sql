-- 智能客服系统数据库初始化脚本
-- 手动在 MySQL 中执行: mysql -u root -p < schema.sql
-- 或在 Navicat / HeidiSQL / MySQL Workbench 中运行

-- DROP DATABASE IF EXISTS kefu;
-- CREATE DATABASE kefu DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
-- USE kefu;

CREATE TABLE IF NOT EXISTS `user` (
                                      `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `nickname` VARCHAR(50) DEFAULT '',
    `avatar` VARCHAR(255) DEFAULT '',
    `status` INT DEFAULT 1 COMMENT '1正常 0禁用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `admin` (
                                       `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                       `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `name` VARCHAR(50) DEFAULT '',
    `role` INT DEFAULT 1 COMMENT '1管理员',
    `status` INT DEFAULT 1 COMMENT '1正常 0禁用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `kb_category` (
                                             `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             `name` VARCHAR(100) NOT NULL,
    `parent_id` BIGINT DEFAULT 0,
    `sort_order` INT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `kb_document` (
                                             `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             `category_id` BIGINT NOT NULL DEFAULT 0,
                                             `title` VARCHAR(200) NOT NULL,
    `content` LONGTEXT,
    `keywords` VARCHAR(500) DEFAULT '',
    `status` INT DEFAULT 1 COMMENT '1启用 0禁用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX `idx_category_id` (`category_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE  TABLE IF NOT EXISTS `ai_conversation`(
                                                 `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                                 `user_id` BIGINT NOT NULL,
                                                 `title` VARCHAR(100) DEFAULT '新对话',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX `idx_user_id` (`user_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `ai_message` (
                                            `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                            `conversation_id` BIGINT NOT NULL,
                                            `role` VARCHAR(20) NOT NULL COMMENT 'USER/ASSISTANT/SYSTEM/TOOL',
    `content` TEXT,
    `tool_name` VARCHAR(100) DEFAULT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX `idx_conversation_id` (`conversation_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `ai_call_log` (
                                             `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             `user_id` BIGINT NOT NULL,
                                             `conversation_id` BIGINT DEFAULT NULL,
                                             `question` TEXT NOT NULL,
                                             `answer` LONGTEXT,
                                             `knowledge_count` INT DEFAULT 0 COMMENT '命中的知识库数量',
                                             `status` INT DEFAULT 1 COMMENT '1成功 0失败',
                                             `error_message` VARCHAR(500) DEFAULT NULL,
    `cost_time_ms` BIGINT DEFAULT 0 COMMENT '耗时毫秒',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_conversation_id` (`conversation_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
