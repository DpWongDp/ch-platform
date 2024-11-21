package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/10/9
 */
@Data
@Schema(description = "定时任务-用户信息响应VO类")
public class UserInfoRespInfoVO extends RespTemplateVO {

    @Schema(description = "用户信息")
    private List<UserRecordVO> data;

}
