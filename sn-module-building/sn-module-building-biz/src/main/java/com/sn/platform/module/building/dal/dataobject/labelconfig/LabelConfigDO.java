package com.sn.platform.module.building.dal.dataobject.labelconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.util.List;

/**
 * 资产标签管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_label_config")
@KeySequence("building_label_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LabelConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 标签名称
     */
    private String labelName;
    /**
     * 标签类型(0:二维码,1:条形码)
     */
    private Long labelType;
    /**
     * 显示字段
     */
    private String labelFields;
    /**
     * 显示字段-字段
     */
    @TableField(exist = false)
    private List<String> labelFieName;
    /**
     * 备注
     */
    private String remarks;

}