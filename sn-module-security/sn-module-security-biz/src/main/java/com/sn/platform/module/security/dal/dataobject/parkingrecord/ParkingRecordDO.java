package com.sn.platform.module.security.dal.dataobject.parkingrecord;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 停车场过车记录 DO
 *
 * @author 超级管理员
 */
@TableName("security_parking_record")
@KeySequence("security_parking_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingRecordDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 停车场名称
     */
    private String parkName;

    /**
     * 停车场编号
     */
    private String parkCode;

    /**
     * 车牌号
     */
    private String carNumber;

    /**
     * 车辆类型/停车类型(0:月保车辆;1:临时车辆)
     */
    private Integer carType;


    /**
     * 进出类型(0:出;1:进)
     */
    private Integer accessType;

    /**
     * 入场时间
     */
    private LocalDateTime inTime;

    /**
     * 入场图片路径
     */
    private String inCarPhoto;

    /**
     * 入场通行位置
     */
    private String inAccessLocation;

    /**
     * 出场时间
     */
    private LocalDateTime outTime;

    /**
     * 出场图片路径
     */
    private String outCarPhoto;

    /**
     * 出场通行位置
     */
    private String outAccessLocation;

    /**
     * 入场卡口相机通道编码
     */
    private String enterItcDevChnid;

    /**
     * 出场卡口相机通道编码
     */
    private String exitItcDevChnid;

    /**
     * 相机通道名称
     */
    private String channelName;

}