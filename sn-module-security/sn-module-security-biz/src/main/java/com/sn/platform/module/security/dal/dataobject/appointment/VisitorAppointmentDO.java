package com.sn.platform.module.security.dal.dataobject.appointment;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 访客预约 DO
 *
 * @author 系统管理员
 */
@TableName("security_visitor_appointment")
@KeySequence("security_visitor_appointment_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorAppointmentDO extends TenantBaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 预约编号
     */
    private String code;
    /**
     * 访客姓名
     */
    private String name;
    /**
     * 访客电话
     */
    private String phone;
    /**
     * 所在公司
     */
    private String company;
    /**
     * 访客照片
     */
    private String imageUrl;
    /**
     * 二维码图片地址
     */
    private String qrcodeUrl;
    /**
     * 证件类型，详见字典(visitor_certificate_type)
     */
    private Integer certificateType;
    /**
     * 证件号码
     */
    private String certificateCode;
    /**
     * 车牌号码
     */
    private String licenseNumber;
    /**
     * 随访人数
     */
    private Integer followQuality;
    /**
     * 被访人姓名
     */
    private String passivityName;
    /**
     * 被访人电话
     */
    private String passivityPhone;
    /**
     * 来访事由，详见字典(visitor_reason_type)
     */
    private Integer reasonType;
    /**
     * 来访地址
     */
    private String address;
    /**
     * 预约到访时间
     */
    private LocalDateTime passivityTime;
    /**
     * 流程实例ID
     */
    private String instanceId;
    /**
     * 预约状态，详见字典(visitor_appointment_state)
     */
    private Integer state;
    /**
     * 备注
     */
    private String remark;

    /**
     * 数据来源，详见字典(visitor_source_type)
     */
    private Integer sourceType;

}