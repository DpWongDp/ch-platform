package com.sn.platform.module.assets.controller.admin.meteringtool.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 计量工具分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeteringToolPageReqVO extends PageParam {

    @Schema(description = "仪器名称", example = "李四")
    private String name;

    @Schema(description = "管理编号")
    private String manageCode;

    @Schema(description = "机身编号")
    private String robotCode;

    @Schema(description = "规格型号")
    private String spec;

    @Schema(description = "制造厂家", example = "芋艿")
    private String makeName;

    @Schema(description = "有效日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime validTime;

    @Schema(description = "位置ID", example = "30671")
    private Long spaceId;

    @Schema(description = "存放地址名称", example = "30671")
    private String spaceName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime createTime;

    @Schema(description = "是否有效，0 无效 1有效")
    private Integer valid;

}
