package com.sn.platform.module.visitor.dal.dataobject.visitrecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 访客到访记录 DO
 *
 * @author 系统管理员
 */
@TableName("visitor_visit_record")
@KeySequence("visitor_visit_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitRecordDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 访客预约ID
     */
    private String appointmentId;
    /**
     * 通行地址
     */
    private String passAddress;
    /**
     * 通行时间
     */
    private LocalDateTime passTime;

}