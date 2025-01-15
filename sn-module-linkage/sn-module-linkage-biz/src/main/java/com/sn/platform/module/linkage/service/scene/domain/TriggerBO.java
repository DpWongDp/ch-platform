// package com.sn.platform.module.linkage.service.scene.domain;
//
// import io.swagger.v3.oas.annotations.media.Schema;
// import lombok.Data;
//
// import java.io.Serial;
// import java.io.Serializable;
// import java.util.Map;
//
// /**
//  * @author laona
//  * @since 2025/1/15
//  */
// @Data
// public class TriggerBO implements Serializable {
//     @Serial
//     private static final long serialVersionUID = -7143349148801079097L;
//
//     @Schema(description = "触发方式")
//     private String type;
//
//     // @Schema(description = "防抖配置")
//     // private GroupShakeLimit shakeLimit;
//
//     @Schema(description = "[type]为[device]时不能为空")
//     private DeviceTriggerBO device;
//
//     // @Schema(description = "[type]为[timer]时不能为空")
//     // private TimerTrigger timer;
//
//     @Schema(description = "[type]不为[device,timer]时不能为空")
//     private Map<String, Object> configuration;
// }
