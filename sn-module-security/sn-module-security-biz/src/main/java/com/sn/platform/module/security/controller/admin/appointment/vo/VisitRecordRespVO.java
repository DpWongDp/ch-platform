package com.sn.platform.module.security.controller.admin.appointment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 到访记录列表
 * @author LLD
 * @date 2024/11/9
 */
@Data
@NoArgsConstructor(staticName = "of")
public class VisitRecordRespVO {

    @Schema(description = "访客姓名", example = "李四")
    private String name;

    @Schema(description = "被访人姓名", example = "王五")
    private String passivityName;

    @Schema(description = "通行时间/到访时间")
    private LocalDateTime passTime;

    @Schema(description = "来访地址")
    private String address;
}
