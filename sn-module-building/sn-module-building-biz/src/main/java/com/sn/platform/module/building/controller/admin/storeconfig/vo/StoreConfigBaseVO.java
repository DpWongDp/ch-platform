package com.sn.platform.module.building.controller.admin.storeconfig.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;

/**
 * @author lg
 */
@Data
public class StoreConfigBaseVO extends BaseDO {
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

}
