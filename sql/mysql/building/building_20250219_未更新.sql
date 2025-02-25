/**
    新增字段
 */

ALTER TABLE `ch-building`.building_use_bill ADD approver_id BIGINT NULL COMMENT '审批人id';
ALTER TABLE `ch-building`.building_use_bill ADD approver_name varchar(255) NULL COMMENT '审批人姓名';
ALTER TABLE `ch-building`.building_use_bill ADD approve_time DATETIME NULL COMMENT '审批时间';

/**
  修改字段类型
 */
ALTER TABLE `ch-building`.building_use_bill MODIFY COLUMN `type` INT NULL COMMENT '类型(参考枚举property_use_type)';
ALTER TABLE `ch-building`.building_use_bill MODIFY COLUMN status INT NULL COMMENT '工单状态 scrap_bill_order_status';

ALTER TABLE `ch-building`.building_store_bill MODIFY COLUMN storage_type INT NULL COMMENT '出入库类型';
ALTER TABLE `ch-building`.building_store_bill MODIFY COLUMN `type` INT NULL COMMENT '类型 参考枚举property_use_type';

ALTER TABLE `ch-building`.building_store_resource ADD `return_type` INT NULL COMMENT '是否退库(领用工单绑定的资产是否已退库)';

ALTER TABLE `ch-building`.building_use_bill ADD link_code varchar(64) NULL COMMENT '关联工单code(退库工单需关联领用工单)';

ALTER TABLE `ch-building`.building_scrap_bill ADD approver_id BIGINT NULL COMMENT '审批人id';
ALTER TABLE `ch-building`.building_scrap_bill ADD approver_name varchar(255) NULL COMMENT '审批人姓名';
ALTER TABLE `ch-building`.building_scrap_bill ADD approver_time DATETIME NULL COMMENT '审批时间';

ALTER TABLE `ch-building`.building_scrap_bill MODIFY COLUMN `type` INT NULL COMMENT '类型(参考枚举property_use_type)';


