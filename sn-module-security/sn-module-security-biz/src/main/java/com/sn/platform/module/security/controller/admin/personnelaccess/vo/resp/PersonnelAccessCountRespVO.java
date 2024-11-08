package com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录进出园统计响应类
 * @date 2024/11/8
 */
@Data
@Builder
@Schema(description = "人员通行记录进出园统计响应类")
public class PersonnelAccessCountRespVO {

    @Schema(description = "进园总数")
    private Integer enter;

    @Schema(description = "出园总数")
    private Integer exit;

    @Schema(description = "总数")
    private Integer total;

}
