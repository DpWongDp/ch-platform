package com.sn.platform.module.risk.controller.admin.project.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <h1>检查项目</h1>
 * @author laona
 * @since 2023/10/24
 */
@Schema(description = "风险管理 - 检查项目导入 Excel VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免导入有问题
public class CheckProjectImportExcelVO {

    @Schema(description = "项目名称", example = "李四")
    @ExcelProperty("检查项目名称")
    private String name;

    @Schema(description = "隐患类型ID", example = "30520")
    @ExcelProperty("隐患类型ID")
    private Long vulnerabilityTypeId;

    @Schema(description = "隐患类型名称", example = "赵六")
    @ExcelProperty("隐患类型名称")
    private String vulnerabilityTypeName;

    @Schema(description = "达到标准(200字)")
    @ExcelProperty("达到标准(200字)")
    private String standard;

    @Schema(description = "检查依据(200字)")
    @ExcelProperty("检查依据(200字)")
    private String inspectBasis;

    @Schema(description = "隐患级别(0一般隐患 1严重隐患)")
    @ExcelProperty("隐患级别(0一般隐患 1严重隐患)")
    private Integer vulnerabilityLevel;

    @Schema(description = "重大隐患判断依据(200字)")
    @ExcelProperty("重大隐患判断依据(200字)")
    private String judgingReference;

    @Schema(description = "检查结果选项1")
    @ExcelProperty("检查结果选项1")
    private String checkbox1;

    @Schema(description = "检查结果选项2")
    @ExcelProperty("检查结果选项2")
    private String checkbox2;

    @Schema(description = "检查结果选项3")
    @ExcelProperty("检查结果选项3")
    private String checkbox3;

}
