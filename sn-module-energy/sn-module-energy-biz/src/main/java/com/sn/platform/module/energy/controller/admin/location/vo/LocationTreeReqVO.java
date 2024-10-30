package com.sn.platform.module.energy.controller.admin.location.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * <h1>能源区域维度列表(树) ReqVO</h1>
 * @author laona
 * @since 2024-10-30
 */
@Schema(description = "管理后台 - 能源区域维度列表(树) ReqVO")
@Data
public class LocationTreeReqVO extends LocationListReqVO {
    
    @Schema(description = "主键", defaultValue = "0")
    @ExcelProperty("主键")
    private String id;
    
    @Schema(description = "子集")
    private List<LocationTreeReqVO> children;
}
