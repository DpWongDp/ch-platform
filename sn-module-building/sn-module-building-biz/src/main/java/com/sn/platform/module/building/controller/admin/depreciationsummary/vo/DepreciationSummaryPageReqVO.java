package com.sn.platform.module.building.controller.admin.depreciationsummary.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author laona
 * @since 2025/1/6
 */
@Data
public class DepreciationSummaryPageReqVO extends PageParam implements Serializable{
    @Serial
    private static final long serialVersionUID = -323750144273135809L;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 品类编号
     */
    private String rcategoryCode;
    /**
     * 位置ID
     */
    private Long spaceId;
}
