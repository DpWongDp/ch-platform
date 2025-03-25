package com.sn.platform.module.building.controller.admin.storeconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 仓库信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreConfigRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8247")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("仓库名称")
    private String storeName;

    @Schema(description = "父id", example = "22553")
    @ExcelProperty("父id")
    private Long parentId;

    @Schema(description = "父名称", example = "芋艿")
    @ExcelProperty("父名称")
    private String parentName;

    @Schema(description = "地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("地址")
    private String spaceName;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "启用状态", example = "2")
    @ExcelProperty("启用状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "位置id(空间数据的id)")
    private String locationId;

    @Schema(description = "位置名称(空间数据的名称)")
    private String locationName;

}