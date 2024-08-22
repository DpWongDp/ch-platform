package com.sn.platform.module.infra.controller.admin.fileslice.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 分片文件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FileSlicePageReqVO extends PageParam {

    @Schema(description = "配置编号", example = "5427")
    private Long configId;

    @Schema(description = "父文件key")
    private String parentKey;

    @Schema(description = "文件路径")
    private String path;

    @Schema(description = "文件 URL", example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "文件类型", example = "1")
    private String type;

    @Schema(description = "文件大小")
    private Integer size;

    @Schema(description = "分片文件页数")
    private Integer pageNum;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
