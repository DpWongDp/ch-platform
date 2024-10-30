package com.sn.platform.module.security.controller.admin.visitrecord.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 访客到访记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VisitorVisitRecordPageReqVO extends PageParam {

    @Schema(description = "预约编号", example = "2378")
    private String code;

    @Schema(description = "访客姓名", example = "李四")
    private String name;

    @Schema(description = "访客电话")
    private String phone;

    @Schema(description = "来访事由，详见字典(visitor_reason_type)", example = "1")
    private Integer reasonType;

    @Schema(description = "通行地址")
    private String passAddress;

    @Schema(description = "通行时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] passTime;

}