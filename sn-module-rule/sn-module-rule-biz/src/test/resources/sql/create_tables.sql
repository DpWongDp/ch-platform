-- 将该建表 SQL 语句，添加到 sn-module-rule-biz 模块的 test/resources/sql/create_tables.sql 文件里
CREATE TABLE IF NOT EXISTS "rule_notice_level"
(
    "id"           varchar NOT NULL,
    "ordinal"      int,
    "name"         varchar,
    "publish_type" varchar,
    "remarks"      varchar,
    "create_time"  datetime DEFAULT CURRENT_TIMESTAMP,
    "deleted"      bit      DEFAULT FALSE,
    PRIMARY KEY ("id")
) COMMENT '告警级别表';


-- 将该建表 SQL 语句，添加到 sn-module-rule-biz 模块的 test/resources/sql/create_tables.sql 文件里
CREATE TABLE IF NOT EXISTS "rule_rule_info"
(
    "id"           varchar NOT NULL,
    "name"         varchar,
    "type"         varchar NOT NULL,
    "alarm_type"   int,
    "frequency"    bigint,
    "product_id"   bigint  NOT NULL,
    "devices"      varchar,
    "trigger_type" varchar,
    "triggers"     varchar,
    "level_id"     varchar,
    "auto_cancel"  bit,
    "remarks"      varchar,
    "enabled"      bit,
    "creator"      bigint   DEFAULT '',
    "create_time"  datetime DEFAULT CURRENT_TIMESTAMP,
    "updater"      bigint   DEFAULT '',
    "deleted"      bit      DEFAULT FALSE,
    "update_time"  datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY ("id")
) COMMENT '规则表';