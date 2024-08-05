package com.sn.platform.module.assets.dal.dataobject.space;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.util.List;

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
public class SpaceTreeDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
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
    private Long parentId;
    /**
     * 空间面积
     */
    private Integer areaSize;
    /**
     * 空间高度
     */
    private Integer height;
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
     * 子项
     */
    private List<SpaceTreeDO> node;

    /**
     * 空间类型
     */
    private Integer spaceType;
}
