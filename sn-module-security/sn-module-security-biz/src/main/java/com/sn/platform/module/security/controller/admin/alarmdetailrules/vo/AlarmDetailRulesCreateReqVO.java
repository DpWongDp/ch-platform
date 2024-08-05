package com.sn.platform.module.security.controller.admin.alarmdetailrules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 告警类型接收规则创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmDetailRulesCreateReqVO extends AlarmDetailRulesBaseVO {

}
