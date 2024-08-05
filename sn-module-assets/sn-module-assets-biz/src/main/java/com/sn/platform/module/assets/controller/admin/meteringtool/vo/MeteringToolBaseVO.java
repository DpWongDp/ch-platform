package com.sn.platform.module.assets.controller.admin.meteringtool.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 计量工具 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MeteringToolBaseVO {

    @Schema(description = "仪器名称", example = "李四")
    @NotBlank(message = "仪器名称不能为空")
    @Size(max = 50, message = "仪器名称长度不能超过50个字符")
    private String name;

    @Schema(description = "管理编号")
    @NotBlank(message = "管理编号不能为空")
    @Size(max = 50, message = "管理编号长度不能超过50个字符")
    private String manageCode;

    @Schema(description = "机身编号")
    @NotBlank(message = "机身编号不能为空")
    @Size(max = 50, message = "机身编号长度不能超过50个字符")
    private String robotCode;

    @Schema(description = "规格型号")
    @NotBlank(message = "规格型号不能为空")
    @Size(max = 100, message = "规格型号长度不能超过100个字符")
    private String spec;

    @Schema(description = "制造厂家", example = "芋艿")
    @NotBlank(message = "制造厂家不能为空")
    @Size(max = 100, message = "制造厂家长度不能超过100个字符")
    private String makeName;

    @Schema(description = "有效日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime validTime;

    @Schema(description = "存放地址ID", example = "30671")
    @NotNull(message = "存放地址不能为空")
    private Long spaceId;

    @Schema(description = "存放地址名称", example = "30671")
    @NotNull(message = "存放地址名称不能为空")
    private String spaceName;

}
