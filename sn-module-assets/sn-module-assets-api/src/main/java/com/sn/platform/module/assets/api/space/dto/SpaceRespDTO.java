package com.sn.platform.module.assets.api.space.dto;

import lombok.Data;

import java.util.List;

/**
 * 空间 Response DTO
 *
 * @author ""
 */
@Data
public class SpaceRespDTO {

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
    private String spaceName;
    /**
     * 空间名称
     */
    private String name;
    /**
     * 父空间id
     */
    private String parentId;

    /**
     * 租户id
     */
    private Long tenantId;

    private List<SpaceRespDTO> children;
}
