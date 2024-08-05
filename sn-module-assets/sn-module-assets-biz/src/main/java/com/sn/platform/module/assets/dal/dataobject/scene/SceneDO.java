package com.sn.platform.module.assets.dal.dataobject.scene;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 生产设备场景管理 DO
 *
 * @author 广西文船
 */
@TableName("assets_scene")
@KeySequence("assets_scene_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 生产设备场景名字
     */
    private String assetsSceneName;
    /**
     * 状态 0 未启用,1 启用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;

}
