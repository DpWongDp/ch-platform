package com.sn.platform.module.linkage.dal.dataobject.scene;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.util.Date;

/**
 * 场景 DO
 *
 * @author ZHH
 */
@TableName("el_scene")
@KeySequence("el_scene_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LinkageSceneDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 场景名称
     */
    private String name;
    /**
     * 场景类型（0单场景1混合场景）
     */
    private Integer type;
    /**
     * 混合场景ids
     */
    private String sceneIds;
    /**
     * 备注
     */
    private String remark;
    /**
     * 场景有效时间
     */
    private Date sceneEffectiveTime;
    /**
     * 场景失效时间
     */
    private Date sceneExpiresTime;
    /**
     * 场景状态(0:禁用;1:启用)
     */
    private int status;

    /**
     * 分类编号
     */
    private String categoryCode;

}