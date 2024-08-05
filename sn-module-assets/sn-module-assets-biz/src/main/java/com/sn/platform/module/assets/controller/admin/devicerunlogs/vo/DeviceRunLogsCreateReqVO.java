package com.sn.platform.module.assets.controller.admin.devicerunlogs.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备运行时长日志记录创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRunLogsCreateReqVO extends DeviceRunLogsBaseVO {

}
