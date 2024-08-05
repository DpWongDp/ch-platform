package com.sn.platform.module.assets.dal.dataobject.deviceruntime;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.util.Date;

/**
 * 设备运行时长记录 DO
 *
 * @author 超级管理员
 */
@TableName("assets_device_run_time")
@KeySequence("assets_device_run_time_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRunTimeDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 类型,online在线 offline离线 running运行 fault故障
     */
    private String type;
    /**
     * 设备code
     */
    private String deviceCode;
    /**
     * 年
     */
    private Integer year;
    /**
     * 月
     */
    private Integer month;
    /**
     * 日
     */
    private Integer day;
    /**
     * 小时
     */
    private Integer hour;
    /**
     * 分
     */
    private Integer minute;
    /**
     * 运行时间
     */
    private Date runTime;

}
