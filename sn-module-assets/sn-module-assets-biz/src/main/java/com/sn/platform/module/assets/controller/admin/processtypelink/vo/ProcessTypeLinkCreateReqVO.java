package com.sn.platform.module.assets.controller.admin.processtypelink.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 生产工艺映射创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProcessTypeLinkCreateReqVO extends ProcessTypeLinkBaseVO {

}
