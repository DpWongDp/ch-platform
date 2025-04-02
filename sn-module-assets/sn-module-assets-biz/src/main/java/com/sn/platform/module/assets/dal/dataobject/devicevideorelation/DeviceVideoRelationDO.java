package com.sn.platform.module.assets.dal.dataobject.devicevideorelation;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.Data;

/**
 * 设备与摄像头绑定实体类
 */
@Data
@TableName("assets_device_video_relation")
public class DeviceVideoRelationDO extends BaseNotDeletedDO {

    /**
     * 主键id
     */
    @TableId
    private String id;

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 监控设备ID
     */
    private String cameraId;

    /**
     * 监控设备名称
     */
    private String cameraName;

    /**
     * 监控设备第三方标识
     */
    private String cameraThirdId;

    /**
     * 多租户编号
     */
    private Long tenantId;
}
