package com.sn.platform.module.maintenance.api.ferry.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>摆渡推送维保模块 DTO</h1>
 * @author laona
 * @since 2024-07-09
 */
@Data
public class MaintenanceFerrySyncDTO implements Serializable {
    private static final long serialVersionUID = -1722090690350047719L;
    
    @Schema(description = "主键ID")
    private Long id;
    
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "业务ID")
    private String businessId;
    
    @Schema(description = "业务类型")
    @NotEmpty(message = "业务类型不能为空！")
    private String businessType;
    
    @Schema(description = "推送内容")
    @NotEmpty(message = "内容不能为空！")
    private String content;
    
    @Schema(description = "动作,insert新增 update更新 delete删除")
    private String action;
    /**
     * 当前操作的用户ID
     * 数据同步时需要用户的信息，可以根据 ID 进行 mock
     */
    private String operator;
    
}
