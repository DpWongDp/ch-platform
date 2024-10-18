package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 部门信息响应VO类
 * @date 2024/10/8
 */
@Data
@Schema(description = "定时任务-部门信息响应VO类")
public class DeptInfoRespVO extends RespTemplateVO{

    @Schema(description = "部门信息")
    private List<DeptTemplateVO> data;

}
