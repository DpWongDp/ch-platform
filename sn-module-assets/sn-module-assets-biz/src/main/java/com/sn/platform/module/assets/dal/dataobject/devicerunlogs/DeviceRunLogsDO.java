package com.sn.platform.module.assets.dal.dataobject.devicerunlogs;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 设备运行时长日志记录 DO
 *
 * @author 超级管理员
 */
@TableName("assets_device_run_logs")
@KeySequence("assets_device_run_logs_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRunLogsDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 设备code
     */
    private Long deviceId;
    /**
     * 运行开始时间
     */
    private LocalDateTime collectionTime;
    /**
     * 运行停止时间
     */
    private LocalDateTime lastCollectionTime;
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
     * 运行时间(分钟)
     */
    private String runTime;

}
