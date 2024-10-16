CREATE TABLE `security_alarm_handler` (
                                          `id` varchar(64) NOT NULL COMMENT '主键ID',
                                          `user_id` bigint DEFAULT NULL COMMENT '人员Id',
                                          `nickname` varchar(30) DEFAULT NULL COMMENT '昵称',
                                          `dept_id` bigint DEFAULT NULL COMMENT '部门ID',
                                          `dept_name` varchar(30) DEFAULT NULL COMMENT '部门名称',
                                          `mobile` varchar(11) DEFAULT NULL COMMENT '手机号码',
                                          `remarks` varchar(255) DEFAULT NULL COMMENT '备注(200字)',
                                          `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                          `deleted` tinyint DEFAULT '0' COMMENT '是否删除',
                                          `tenant_id` int DEFAULT NULL COMMENT '租户ID',
                                          PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='告警处理人';