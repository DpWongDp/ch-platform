########################################################################################################################
#
#       资产借调表   author:鱼丝  since: "2025.03.07"
#
########################################################################################################################


ALTER TABLE `ch-building`.building_account_lend ADD approve_time DATETIME NULL COMMENT '审批时间';
ALTER TABLE `ch-building`.building_account_lend ADD results varchar(500) NULL COMMENT '审批意见';

ALTER TABLE `ch-building`.building_check_event_alarm MODIFY COLUMN status INT NULL COMMENT '告警工单状态';
