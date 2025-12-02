-- ============================================
-- 地质互助平台数据库设计
-- 数据库: sorn_web
-- MySQL版本: 8.0+
-- 字符集: utf8mb4
-- 排序规则: utf8mb4_unicode_ci
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `sorn_web` 
    DEFAULT CHARACTER SET utf8mb4 
    DEFAULT COLLATE utf8mb4_unicode_ci
    COMMENT '地质互助平台数据库';

USE `sorn_web`;

-- ============================================
-- 1. 用户信息表 (user_info)
-- ============================================
DROP TABLE IF EXISTS `user_info`;
CREATE TABLE `user_info` (
    `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `wx_open_id` VARCHAR(64) NOT NULL COMMENT '微信OpenID，用于标识微信用户',
    `wx_session_key` VARCHAR(64) DEFAULT NULL COMMENT '微信SessionKey，用于解密用户信息',
    `wx_nick_name` VARCHAR(100) DEFAULT NULL COMMENT '微信昵称',
    `wx_avatar_url` VARCHAR(500) DEFAULT NULL COMMENT '微信头像URL',
    `wx_random_avatar_url` VARCHAR(500) DEFAULT NULL COMMENT '随机头像URL',
    `area_code` VARCHAR(10) DEFAULT NULL COMMENT '地区编码',
    `mobile` VARCHAR(20) DEFAULT NULL COMMENT '手机号码',
    `is_enable` TINYINT UNSIGNED NOT NULL DEFAULT 1 COMMENT '是否启用：0-禁用，1-启用',
    `is_delete` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
    `update_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_wx_open_id` (`wx_open_id`) COMMENT '微信OpenID唯一索引',
    KEY `idx_mobile` (`mobile`) COMMENT '手机号索引',
    KEY `idx_is_enable` (`is_enable`) COMMENT '启用状态索引',
    KEY `idx_is_delete` (`is_delete`) COMMENT '删除状态索引',
    KEY `idx_create_time` (`create_time`) COMMENT '创建时间索引'
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='用户信息表';

-- ============================================
-- 2. 项目信息表 (project_info)
-- ============================================
DROP TABLE IF EXISTS `project_info`;
CREATE TABLE `project_info` (
    `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` BIGINT UNSIGNED NOT NULL COMMENT '发布用户ID，关联user_info.id',
    `project_type` TINYINT UNSIGNED NOT NULL COMMENT '项目类型：1-发包，2-承接',
    `province` VARCHAR(50) NOT NULL COMMENT '省份',
    `city` VARCHAR(50) NOT NULL COMMENT '城市',
    `district` VARCHAR(50) DEFAULT NULL COMMENT '区县',
    `latitude` DECIMAL(10, 7) DEFAULT NULL COMMENT '纬度（GCJ-02坐标系）',
    `longitude` DECIMAL(10, 7) DEFAULT NULL COMMENT '经度（GCJ-02坐标系）',
    `category` VARCHAR(50) DEFAULT NULL COMMENT '职业类别（发包方和承接方都可选），如：岩土工程勘察、地质勘查等',
    `content` VARCHAR(500) NOT NULL COMMENT '项目描述，约50字',
    `extra` VARCHAR(500) DEFAULT NULL COMMENT '补充信息',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话（发包方和承接方都可选）',
    `image_urls` TEXT DEFAULT NULL COMMENT '图片URL列表（JSON格式），最多9张',
    `status` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '状态：0-待审核，1-已发布，2-已下架',
    `is_enable` TINYINT UNSIGNED NOT NULL DEFAULT 1 COMMENT '是否启用：0-禁用，1-启用',
    `is_delete` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
    `view_count` INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '浏览次数',
    `update_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`) COMMENT '用户ID索引',
    KEY `idx_project_type` (`project_type`) COMMENT '项目类型索引',
    KEY `idx_province` (`province`) COMMENT '省份索引',
    KEY `idx_city` (`city`) COMMENT '城市索引',
    KEY `idx_status` (`status`) COMMENT '状态索引',
    KEY `idx_is_enable` (`is_enable`) COMMENT '启用状态索引',
    KEY `idx_is_delete` (`is_delete`) COMMENT '删除状态索引',
    KEY `idx_create_time` (`create_time`) COMMENT '创建时间索引',
    KEY `idx_province_city_type` (`province`, `city`, `project_type`) COMMENT '省份城市类型联合索引',
    CONSTRAINT `fk_project_user` FOREIGN KEY (`user_id`) REFERENCES `user_info` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='项目信息表（发包和承接）';

-- ============================================
-- 3. 拍摄信息表 (shooting_info)
-- ============================================
DROP TABLE IF EXISTS `shooting_info`;
CREATE TABLE `shooting_info` (
    `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` BIGINT UNSIGNED NOT NULL COMMENT '上传用户ID，关联user_info.id',
    `project_id` BIGINT UNSIGNED DEFAULT NULL COMMENT '关联项目ID（可选），关联project_info.id',
    `title` VARCHAR(100) DEFAULT NULL COMMENT '标题',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '描述',
    `image_urls` TEXT DEFAULT NULL COMMENT '图片URL列表（逗号分隔的云存储地址），最多9张，例如：url1,url2,url3',
    `location` VARCHAR(100) DEFAULT NULL COMMENT '拍摄地点',
    `latitude` DECIMAL(10, 7) DEFAULT NULL COMMENT '纬度（GCJ-02坐标系）',
    `longitude` DECIMAL(10, 7) DEFAULT NULL COMMENT '经度（GCJ-02坐标系）',
    `view_count` INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '浏览次数',
    `is_watermark` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否带水印：0-无水印，1-有水印',
    `status` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '状态：0-待审核，1-已发布，2-已下架',
    `is_enable` TINYINT UNSIGNED NOT NULL DEFAULT 1 COMMENT '是否启用：0-禁用，1-启用',
    `is_delete` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
    `update_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`) COMMENT '用户ID索引',
    KEY `idx_project_id` (`project_id`) COMMENT '项目ID索引',
    KEY `idx_status` (`status`) COMMENT '状态索引',
    KEY `idx_is_enable` (`is_enable`) COMMENT '启用状态索引',
    KEY `idx_is_delete` (`is_delete`) COMMENT '删除状态索引',
    KEY `idx_create_time` (`create_time`) COMMENT '创建时间索引',
    CONSTRAINT `fk_shooting_user` FOREIGN KEY (`user_id`) REFERENCES `user_info` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT `fk_shooting_project` FOREIGN KEY (`project_id`) REFERENCES `project_info` (`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='拍摄信息表（现场拍摄照片）';

-- ============================================
-- 4. 索引优化说明
-- ============================================
-- 1. user_info表：
--    - wx_open_id: 唯一索引，用于快速查找用户
--    - mobile: 普通索引，用于手机号查询
-- 
-- 2. project_info表：
--    - user_id: 外键索引，用于查询用户发布的项目
--    - province, city: 索引，用于地区筛选
--    - project_type: 索引，用于类型筛选
--    - province_city_type: 联合索引，用于多条件查询
-- 
-- 3. shooting_info表：
--    - user_id: 外键索引，用于查询用户的拍摄
--    - project_id: 外键索引，用于查询项目相关的拍摄

-- ============================================
-- 5. 数据字典说明
-- ============================================
-- project_type（项目类型）：
--   1: 发包
--   2: 承接
-- 
-- status（项目/拍摄状态）：
--   0: 待审核
--   1: 已发布
--   2: 已下架
-- 
-- is_enable（启用状态）：
--   0: 禁用
--   1: 启用
-- 
-- is_delete（删除状态）：
--   0: 未删除
--   1: 已删除
-- 
-- is_watermark（水印状态）：
--   0: 无水印
--   1: 有水印

-- ============================================
-- 6. 注意事项
-- ============================================
-- 1. 所有表使用utf8mb4字符集，支持emoji等特殊字符
-- 2. 所有表使用InnoDB引擎，支持事务和外键
-- 3. 时间字段使用TIMESTAMP类型，自动维护创建和更新时间
-- 4. 软删除使用is_delete字段，物理删除需谨慎
-- 5. 经纬度使用DECIMAL(10,7)类型，精度足够
-- 6. project_info的image_urls使用JSON格式存储
-- 7. shooting_info的image_urls使用逗号分隔存储
-- 8. 外键约束使用RESTRICT或CASCADE，保证数据完整性
-- 9. 索引设计考虑了常用查询场景

