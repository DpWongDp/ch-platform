package com.sn.platform.module.visitor.dal.dataobject.appointmentfollow;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 预约随访人员 DO
 *
 * @author 系统管理员
 */
@TableName("visitor_appointment_follow")
@KeySequence("visitor_appointment_follow_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentFollowDO extends BaseDO {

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
     * 访客姓名
     */
    private String name;
    /**
     * 访客电话
     */
    private String phone;
    /**
     * 访客照片
     */
    private String imageUrl;
    /**
     * 证件类型，详见字典(visitor_certificate_type)
     */
    private Integer certificateType;
    /**
     * 证件号码
     */
    private String certificateCode;

}