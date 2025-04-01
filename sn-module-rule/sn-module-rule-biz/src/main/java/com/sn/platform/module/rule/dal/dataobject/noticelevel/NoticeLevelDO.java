package com.sn.platform.module.rule.dal.dataobject.noticelevel;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 告警级别 DO
 *
 * @author laona
 */
@TableName("rule_notice_level")
@KeySequence("rule_notice_level_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeLevelDO {

    /**
     * 主键ID
     */
    @TableId
    private String id;
    /**
     * 级别排序
     */
    private Integer ordinal;
    /**
     * 告警级别名称
     */
    private String name;
    /**
     * 推送方式(tel,sms,app,pc,数组封装)
     */
    private String publishType;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 是否删除
     */
    @TableLogic
    private Boolean deleted;

    /**
     * 多租户编号
     */
    private Long tenantId;
}