package com.sn.platform.module.risk.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全风险管理-事故类型创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccidentTypeCreateReqVO extends AccidentTypeBaseVO {

}
