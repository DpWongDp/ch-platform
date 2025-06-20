package com.sn.platform.module.security.dal.dataobject.visitrecord;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 访客到访记录 DO
 *
 * @author 系统管理员
 */
@TableName("security_visitor_visit_record")
@KeySequence("security_visitor_visit_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorVisitRecordDO extends TenantBaseDO {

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

    /**
     * 通行方式
     */
    private Integer type;

    /**
     * 通行设备编号
     */
    private String thirdId;

}