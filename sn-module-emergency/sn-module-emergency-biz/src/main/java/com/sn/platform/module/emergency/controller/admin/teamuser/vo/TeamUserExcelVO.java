package com.sn.platform.module.emergency.controller.admin.teamuser.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 应急队伍关联人员 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TeamUserExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("人员编号")
    private Integer userId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("应急队伍编号")
    private Long emergencyTeamId;

    @ExcelProperty("人员电话")
    private String userTel;

}
