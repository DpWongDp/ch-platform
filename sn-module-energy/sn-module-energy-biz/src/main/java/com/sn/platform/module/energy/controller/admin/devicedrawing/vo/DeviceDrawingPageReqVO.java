package com.sn.platform.module.energy.controller.admin.devicedrawing.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 能源设备图纸关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceDrawingPageReqVO extends PageParam {

    @Schema(description = "图纸名称", example = "张三")
    private String energyDrawingName;

    @Schema(description = "设备id", example = "25481")
    private Integer deviceId;

    @Schema(description = "附件信息")
    private String file;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "产品分类", example = "2")
    private Integer productType;

    @Schema(description = "文件类型(information_file_type)", example = "1")
    private Integer fileType;
}
