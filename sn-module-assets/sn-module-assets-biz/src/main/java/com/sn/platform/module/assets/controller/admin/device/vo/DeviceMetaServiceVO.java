package com.sn.platform.module.assets.controller.admin.device.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>设备物模型服务数据VO类</h1>
 * 【暂未使用，但是可以预留扩展点】
 * @author laona
 * @since 2024/12/23
 */
@Deprecated
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceMetaServiceVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -232320093974995818L;
    /**
     * 输入参数
     */
    private String inputParam;
    /**
     * 输出参数
     */
    private String outputParam;
    /**
     * 服务编码
     */
    private String serviceCode;
    /**
     * 服务名称
     */
    private String serviceName;
    /**
     * 数据描述
     */
    private String dataDescribe;
    /**
     * 是否异步
     */
    private Boolean isAsync;
    /**
     * 备注
     */
    private String remark;
    /**
     * 是否自有属性(默认0,1是自有可修改删除)
     */
    private Integer itsOwn;

    public static DeviceMetaServiceVO of() {
        return new DeviceMetaServiceVO();
    }

}
