package com.sn.platform.module.maintenance.controller.admin.rotaduty.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "管理后台 - 值班管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RotaDutyRespVO extends RotaDutyBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "30787")
    private Long id;

    @Schema(description = "创建时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @Schema(description = "编辑时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    @Schema(description = "值班人员电话")
    private String dutyUserNumber;
    /**
     * 值班人员名字
     */
    @Schema(description = "值班人员名字")
    private String dutyUserName;
    /**
     * 值班人员部门
     */
    @Schema(description = "值班人员部门")
    private String dutyUserDepartment;
    /**
     * 值班人员岗位
     */
    @Schema(description = "值班人员岗位")
    private String dutyUserPost;

    /**
     * 班次详情信息
     */
    @Schema(description = "班次详情信息")
    private RotaTypeDO rotaTypeDO;
}
