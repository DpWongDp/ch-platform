package com.sn.platform.module.building.controller.admin.typeconfig.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author LG
 */
@Schema(description = "管理后台 - 空间信息 Response VO")
@Data
@ToString(callSuper = true)
public class TypeConfigTreeRespVO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 类型code
     */
    private String typeCode;
    /**
     * 类型名称
     */
    private String typeName;
    /**
     * 父id
     */
    private Long parentId;
    /**
     * 父名称
     */
    private String parentName;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 启用状态
     */
    private Integer status;


    @Schema(description = "空间结构树", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TypeConfigTreeRespVO> children;

}
