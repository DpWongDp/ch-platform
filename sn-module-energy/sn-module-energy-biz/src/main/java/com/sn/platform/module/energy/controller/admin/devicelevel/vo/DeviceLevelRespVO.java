package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 仪表层级配置管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceLevelRespVO extends DeviceLevelBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5866")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "安装位置")
    private String spaceName;

    @Schema(description = "实时抄表数据响应对象")
    private ElectricMeterDocument respVO;

    @Schema(description = "抄表时间")
    private LocalDateTime collectionTime;

    @Schema(description = "用量")
    private BigDecimal value;
    /**
     * 采集电表(水表,气表)读数
     */
    @Schema(description = "采集读数")
    private BigDecimal total;
    /**
     * 上一次采集读数
     */
    @Schema(description = "上一次采集读数")
    private BigDecimal lastTotal;


    @Schema(description = "租户ID")
    private Long tenantId;
}
