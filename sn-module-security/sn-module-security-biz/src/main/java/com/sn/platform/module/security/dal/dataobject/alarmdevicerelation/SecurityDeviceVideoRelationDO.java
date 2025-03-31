package com.sn.platform.module.security.dal.dataobject.alarmdevicerelation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备与摄像头绑定实体类
 */
@Data
@TableName("security_device_video_relation")
public class SecurityDeviceVideoRelationDO {

    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 设备第三方标识
     */
    private String thirdId;

    /**
     * 设备区域id
     */
    private String spaceId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;
}
