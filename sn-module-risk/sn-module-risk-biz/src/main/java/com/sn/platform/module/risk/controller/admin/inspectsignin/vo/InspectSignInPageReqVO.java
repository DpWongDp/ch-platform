package com.sn.platform.module.risk.controller.admin.inspectsignin.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 检查人员签到分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectSignInPageReqVO extends PageParam {

    @Schema(description = "检查记录ID", example = "21792")
    private Long recordId;

    @Schema(description = "检查记录名称", example = "芋艿")
    private String recordName;

    @Schema(description = "类型(0未报到,1已签到,2请假)", example = "2")
    private Integer type;

    @Schema(description = "检查人员ID", example = "31052")
    private String inspectorId;

    @Schema(description = "检查人员姓名", example = "李四")
    private String inspectorName;

    @Schema(description = "签发人签名图片")
    private String signInPic;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] signInTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
