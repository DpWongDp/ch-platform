/**
  资产品类-计量单位非必填项
 */

ALTER TABLE `ch-building`.building_rcategory_config MODIFY COLUMN unit varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '计量单位';
