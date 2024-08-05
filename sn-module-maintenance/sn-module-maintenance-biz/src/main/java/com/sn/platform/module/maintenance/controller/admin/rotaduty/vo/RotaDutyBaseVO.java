package com.sn.platform.module.maintenance.controller.admin.rotaduty.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 值班管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RotaDutyBaseVO {

    @Schema(description = "值班人员id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "值班人员id不能为空")
    private Long dutyUser;

    @Schema(description = "班次类型id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18610")
    @NotNull(message = "班次类型id不能为空")
    private String typeId;

    @Schema(description = "值班时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date dutyTime;

}
