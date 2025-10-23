package com.sn.platform.module.security.dal.dataobject.parkinginfo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 停车场信息 DO
 *
 * @author 超级管理员
 */
@TableName("security_parking_info")
@KeySequence("security_parking_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingInfoDO extends TenantBaseDO {

    /**
     * 停车场编号
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 停车场名称
     */
    private String name;
    /**
     * 停车场编号
     */
    private String code;
    /**
     * 停车场第三方厂商唯一id
     */
    private String thirdId;
    /**
     * 总车位数
     */
    private Integer totalSpace;
    /**
     * 剩余车位数
     */
    private Integer remainSpace;
    /**
     * 总预定车位数
     */
    private Integer totalBookSpace;
    /**
     * 剩余预定车位数
     */
    private Integer remainBookSpace;
    /**
     * 停车场状态(0:正常;1:异常/已作废)
     */
    private Integer status;

    /**
     * 在场车辆数
     */
    private Integer curUsed;

}