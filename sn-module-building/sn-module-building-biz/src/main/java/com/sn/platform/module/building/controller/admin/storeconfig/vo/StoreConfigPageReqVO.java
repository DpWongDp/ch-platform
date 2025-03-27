package com.sn.platform.module.building.controller.admin.storeconfig.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 仓库信息管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StoreConfigPageReqVO extends PageParam {

    @Schema(description = "仓库名称", example = "芋艿")
    private String storeName;

    @Schema(description = "父id", example = "22553")
    private Long parentId;

    @Schema(description = "父名称", example = "芋艿")
    private String parentName;

    @Schema(description = "地址", example = "张三")
    private String spaceName;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "位置id(空间数据的id)")
    private Long locationId;

    @Schema(description = "位置名称(空间数据的名称)")
    private String locationName;


}