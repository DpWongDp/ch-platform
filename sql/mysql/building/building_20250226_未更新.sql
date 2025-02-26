/**
  资产品类-计量单位非必填项
 */

ALTER TABLE `ch-building`.building_rcategory_config MODIFY COLUMN unit varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '计量单位';

/**
  资产品类-code联合唯一索引
 */
ALTER TABLE building_rcategory_config ADD UNIQUE KEY unique_code (rcategory_code, tenant_id, deleted);
/**
  资产分类-code联合唯一索引
 */
ALTER TABLE building_type_config ADD UNIQUE KEY unique_code (type_code, tenant_id, deleted);