package com.sn.platform.module.security.controller.admin.facelist.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.security.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人脸列 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class FacelistExcelVO {

    @ExcelProperty("主键id")
    private String id;

    @ExcelProperty("布控名称")
    private String name;

    @ExcelProperty("任务类型")
    private String taskType;

    @ExcelProperty(value = "黑名单/白名单", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.GROUP_TYPE)
    private Integer groupType;

    @ExcelProperty("相似度(0-100)")
    private String similarity;

    @ExcelProperty("告警级别")
    private String alarmLevel;

    @ExcelProperty("告警类型")
    private String alarmType;

    @ExcelProperty("创建人")
    private String createBy;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("修改人")
    private String updateBy;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("黑/白名单组id")
    private String groupId;

    @ExcelProperty("布控开始时间")
    private LocalDateTime startTime;

    @ExcelProperty("布控结束时间")
    private LocalDateTime endTime;

    @ExcelProperty("返回的人脸分组的唯一标识")
    private String indexCode;

    @ExcelProperty("工号")
    private String jobNo;

    @ExcelProperty("人脸组布控和摄像头关联关系")
    private String deployDeviceRelations;

}
