package com.sn.platform.module.security.api.personnelaccess.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 统计访客记录数 Response DTO
 * @date 2025/1/6
 */
@Data
@Builder
public class CountRecordReqDTO {

    @Schema(description = "人员类型(0:园区内部人员;1:外部访客)")
    private Integer personnelType;

    @Schema(description = "设备id集合")
    private List<String> deviceIdList;

}
