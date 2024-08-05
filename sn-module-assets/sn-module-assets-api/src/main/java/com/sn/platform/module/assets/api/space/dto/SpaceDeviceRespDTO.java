package com.sn.platform.module.assets.api.space.dto;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import lombok.Data;

import java.util.List;

/**
 * 空间 Response DTO
 *
 * @author ""
 */
@Data
public class SpaceDeviceRespDTO {

    /**
     * id
     */
    private Long id;
    /**
     * 空间编码
     */
    private String spaceCode;
    /**
     * 空间名称
     */
    private String label;
    /**
     * 父空间id
     */
    private Long parentId;
    /**
     * 设备列表
     */
    private List<DeviceRespDTO> devices;
    /**
     * 子空间
     */
    private List<SpaceDeviceRespDTO> children;
}
