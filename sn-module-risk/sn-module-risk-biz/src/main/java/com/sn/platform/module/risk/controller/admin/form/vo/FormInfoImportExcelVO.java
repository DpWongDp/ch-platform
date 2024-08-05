package com.sn.platform.module.risk.controller.admin.form.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Schema(description = "风险管理 - 风险检查表导入 Excel VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免导入有问题
public class FormInfoImportExcelVO {

    @ExcelProperty("编号")
    private String code;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("类型(1作业/岗位隐患排查, 2设备隐患排查)")
    private Integer type;

    @ExcelProperty("适用设备类型")
    private String deviceType;

    @ExcelProperty("状态(1启用, 0禁用)")
    private Integer enabled;

    @ExcelProperty("描述(200字)")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
}
