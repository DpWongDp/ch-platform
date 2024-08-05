package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 应急演练记录管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DrillLogsBaseVO {

    @Schema(description = "应急演练计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20502")
    @NotNull(message = "应急演练计划id不能为空")
    private String emergencyDrilId;

    @Schema(description = "演练计划(emergency_dril_logs_type) 0 未演练,1 演练", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "演练计划(emergency_dril_logs_type) 0 未演练,1 演练不能为空")
    private int emergencyDrilLogsType;

    @Schema(description = "实际演练时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "实际演练时间不能为空")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date realityTime;

    @Schema(description = "演练地点", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "演练地点不能为空")
    private String emergencyDrilLocation;

    @Schema(description = "演练人数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "演练人数不能为空")
    private Long emergencyDrilNum;

    @Schema(description = "演练内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "演练内容不能为空")
    private String emergencyDrilContent;

    @Schema(description = "演练日期")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date emergencyDrilTime;

    @Schema(description = "演练照片上传id列表")
    private String emergencyDrilPicture;

    @Schema(description = "演练评估上传文件列表")
    private String emergencyDrilFile;

}
