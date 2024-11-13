package com.sn.platform.module.security.controller.admin.parkinginfo.vo.req;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 停车场信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ParkingInfoPageReqVO extends PageParam {

    @Schema(description = "停车场名称", example = "芋艿")
    private String name;

    @Schema(description = "停车场编号")
    private String code;

    @Schema(description = "停车场第三方厂商唯一id", example = "24763")
    private String thirdId;

    @Schema(description = "总车位数")
    private Integer totalSpace;

    @Schema(description = "剩余车位数")
    private Integer remainSpace;

    @Schema(description = "总预定车位数")
    private Integer totalBookSpace;

    @Schema(description = "剩余预定车位数")
    private Integer remainBookSpace;

    @Schema(description = "停车场状态(0:正常;1:异常/已作废)", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "是否删除")
    private Integer deleted;

}