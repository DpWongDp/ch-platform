package com.sn.platform.module.energy.controller.admin.unitprice.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 能源单价配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class UnitPriceBaseVO {

    @Schema(description = "能源名称", example = "芋艿")
    private String name;

    @Schema(description = "单价", example = "24199")
    private String unitPrice;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "能源类型", example = "2")
    private Integer energyType;

    @Schema(description = "单价单位")
    private String unitPriceUnit;

    @Schema(description = "巡检开始时间")
    @JSONField(format = "HH:mm:ss")
    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "HH:mm:ss")
    private Date startDate;

    @Schema(description = "巡检开始时间")
    @JSONField(format = "HH:mm:ss")
    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "HH:mm:ss")
    private Date endDate;
    
    @Schema(description = "是否启用")
    private Boolean enabled;
    
    @Schema(description = "备注(200字)", example = "随便")
    private String remark;

}
