package com.sn.platform.module.building.controller.admin.storeresource.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产仓库台账信息中间分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StoreResourcePageReqVO extends PageParam {

    @Schema(description = "编号")
    private String useNumber;

    @Schema(description = "资产台账id", example = "29448")
    private Long propertyId;
    /**
     * 类型
     */
    private String type;
    /**
     * 空间名字
     */
    private String spaceName;
    /**
     *  rfidCode
     */
    private String rfidCode;
    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}