package com.sn.platform.module.event.controller.admin.eventtohik.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 事件类型-海康事件编码映射创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EventToHikCreateReqVO extends EventToHikBaseVO {

}
