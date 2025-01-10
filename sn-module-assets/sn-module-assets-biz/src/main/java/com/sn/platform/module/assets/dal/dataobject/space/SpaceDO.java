package com.sn.platform.module.assets.dal.dataobject.space;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 空间信息 DO
 *
 * @author lidongming
 */
@TableName("assets_space")
@KeySequence("assets_space_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpaceDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private String id;
    /**
     * 空间名称
     */
    private String spaceName;
    /**
     * 空间编码
     */
    private String spaceCode;
    /**
     * 父id
     */
    private String parentId;
    /**
     * 空间面积
     */
    private Double areaSize;
    /**
     * 空间高度
     */
    private Double height;
    /**
     * 标题
     */
    private String title;
    /**
     * 描述
     */
    private String description;
    /**
     * 图片地址
     */
    private String photoUrl;
    /**
     * 显示顺序
     */
    private Integer sort;

    /**
     * 空间类型
     */
    private Integer spaceType;

}
