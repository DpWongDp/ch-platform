package com.sn.platform.module.emergency.controller.admin.team.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 应急队伍分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeamPageReqVO extends PageParam {

    @Schema(description = "负责人id", example = "17886")
    private Long majorPeopleId;

    @Schema(description = "负责人电话")
    private String majorPeopleTel;

    @Schema(description = "分管负责人id", example = "1117")
    private Long deputyPeopleId;

    @Schema(description = "分管负责人电话")
    private String deputyPeopleTel;

    @Schema(description = "文件地址", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "队伍类型", example = "2")
    private Integer teamType;

    @Schema(description = "队伍名称", example = "芋艿")
    private String teamName;

}
