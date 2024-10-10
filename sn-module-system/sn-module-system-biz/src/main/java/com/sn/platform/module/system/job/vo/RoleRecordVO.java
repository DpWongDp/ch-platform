package com.sn.platform.module.system.job.vo;

import com.sn.platform.framework.common.pojo.PageResult;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 角色记录信息VO类
 * @date 2024/10/9
 */
@Data
@Schema(description = "定时任务-角色记录信息vo类")
public class RoleRecordVO {

    @Schema(description = "角色id")
    private String roleId;

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色标识")
    private String roleKey;

    @Schema(description = "角色显示排序")
    private Integer roleSort;

    @Schema(description = "数据范围")
    private String dataScope;

    @Schema(description = "状态")
    private String status;

    @Schema(description = "删除标志")
    private String delFlag;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "管理人员接口")
    private List<String> staffs;

    @Schema(description = "用户集合")
    private List<String> userGroups;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "创建时间")
    private String createTime;

    @Schema(description = "更新人")
    private String updateBy;

    @Schema(description = "更新时间")
    private String updateTime;

    @Schema(description = "记录")
    private String remark;

}
