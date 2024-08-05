package com.sn.platform.module.assets.dal.dataobject.devicemodelhis;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 设备历史数据关联 DO
 *
 * @author 广西文船
 */
@TableName("assets_device_model_his")
@KeySequence("assets_device_model_his_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceModelHisDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(value = "id",type = IdType.INPUT)
    private Long id;
    /**
     * 事件id
     */
    private String eventId;
    /**
     * 驱动唯一标识
     */
    private String driveIdentify;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备code	
     */
    private String deviceCode;
    /**
     * 属性名
     */
    private String attr;
    /**
     * 属性值
     */
    private String value;
    /**
     * 是否处理过,0否,1是
     */
    private String process;

}
