package com.sn.platform.module.rule.controller.admin.sceneaction.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 场景执行器 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SceneActionRespVO {
    /**
     * 主键ID
     */
    private String id;
    /**
     * 场景ID
     */
    private String sceneId;
    /**
     * 触发器ID
     */
    private String triggerId;
    /**
     * 是否并行执行动作
     */
    private Integer parallel;
    /**
     * 拓展字段
     */
    private String options;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 执行器(json)
     */
    private String executors;

}