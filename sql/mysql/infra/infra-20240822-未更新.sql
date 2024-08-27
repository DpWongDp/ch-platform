alter table infra_api_error_log modify column `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号';
alter table infra_api_error_log modify column `user_id` bigint NOT NULL DEFAULT '0' COMMENT '用户编号';