/*
 Navicat Premium Dump SQL

 Source Server         : wenchuan-211
 Source Server Type    : MySQL
 Source Server Version : 80034 (8.0.34)
 Source Host           : 192.168.1.211:3308
 Source Schema         : kxc-rule

 Target Server Type    : MySQL
 Target Server Version : 80034 (8.0.34)
 File Encoding         : 65001

 Date: 16/10/2024 16:00:54
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for rule_notice_level
-- ----------------------------
DROP TABLE IF EXISTS `rule_notice_level`;
CREATE TABLE `rule_notice_level`  (
  `id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键ID',
  `ordinal` int NULL DEFAULT NULL COMMENT '级别排序',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '告警级别名称',
  `publish_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '推送方式(tel,sms,app,pc,数组封装)',
  `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `deleted` bit(1) NULL DEFAULT b'0' COMMENT '是否删除(0未删除,1删除,默认0)',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '告警级别表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for rule_rule_info
-- ----------------------------
DROP TABLE IF EXISTS `rule_rule_info`;
CREATE TABLE `rule_rule_info`  (
  `id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '规则名称',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '规则类型(所有设备product,节选设备device)',
  `alarm_type` int NULL DEFAULT NULL COMMENT '告警类型(1超规范报警、2故障报警)',
  `frequency` bigint NULL DEFAULT NULL COMMENT '规则处理频率(只处理n秒内的第一次)',
  `product_id` bigint NOT NULL COMMENT '产品ID',
  `devices` json NULL COMMENT '设备信息(取决于rule_type)',
  `trigger_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '触发条件(同时满足matchAll, 任意任一matchAny)',
  `triggers` json NULL COMMENT '触发属性(json数组)',
  `level_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '告警级别ID',
  `auto_cancel` tinyint NULL DEFAULT 0 COMMENT '是否自动消警(1是,0否)',
  `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '规则描述(200字内)',
  `enabled` tinyint NULL DEFAULT NULL COMMENT '是否启用(1启动,0停用;默认0)',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '更新人id',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint NULL DEFAULT NULL COMMENT '是否已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '规则表' ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
