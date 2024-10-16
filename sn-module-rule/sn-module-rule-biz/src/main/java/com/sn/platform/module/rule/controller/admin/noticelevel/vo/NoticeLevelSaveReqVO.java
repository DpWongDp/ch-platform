package com.sn.platform.module.rule.controller.admin.noticelevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 告警级别新增/修改 Request VO")
@Data
public class NoticeLevelSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1030")
    private String id;

    @Schema(description = "级别排序")
    private Integer ordinal;

    @Schema(description = "告警级别名称", example = "赵六")
    private String name;

    @Schema(description = "推送方式(tel,sms,app,pc,数组封装)", example = "2")
    private String publishType;

    @Schema(description = "备注")
    private String remarks;

}