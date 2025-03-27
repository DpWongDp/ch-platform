package com.sn.platform.module.building.controller.admin.storeconfig.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * @author LG
 */
@Schema(description = "管理后台 - 空间信息 Response VO")
@Data
@ToString(callSuper = true)
public class StoreConfigTreeRespVO  {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 仓库名称
     */
    private String storeName;
    /**
     * 父id
     */
    private Long parentId;
    /**
     * 父名称
     */
    private String parentName;
    /**
     * 地址
     */
    private String spaceName;
    /**
     * 备注
     */
    private String remarks;

    /**
     * 位置id(空间数据的id)
     */
    private Integer locationId;
    /**
     * 位置名称(空间数据的名称)
     */
    private String locationName;

    @Schema(description = "空间结构树", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<StoreConfigTreeRespVO> children;

    /**
     * 添加子节点。
     *
     * @param child 子节点
     */
    public void addChild(StoreConfigTreeRespVO child) {
        if (this.children == null) {
            this.children = new ArrayList<>();
        }
        this.children.add(child);
    }

}
