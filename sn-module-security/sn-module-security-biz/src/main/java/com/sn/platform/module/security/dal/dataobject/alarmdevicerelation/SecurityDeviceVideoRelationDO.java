package com.sn.platform.module.security.dal.dataobject.alarmdevicerelation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备与摄像头绑定实体类
 */
@Data
@TableName("security_device_video_relation")
public class SecurityDeviceVideoRelationDO extends BaseNotDeletedDO {

    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 设备第三方标识
     */
    private String deviceCode;

    /**
     * 设备区域id
     */
    private String cameraId;

    /**
     * 多租户编号
     */
    private Long tenantId;
}
