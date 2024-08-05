package com.sn.platform.module.maintenance.dal.dataobject.template;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import lombok.*;

import java.util.List;

/**
 * 维保标准配置(保养,巡检) DO
 *
 * @author 广西文船
 */
@TableName("maintenance_template")
@KeySequence("maintenance_template_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplateDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 标准名称
     */
    private String templateName;
    /**
     * 备注
     */
    private String remark;

    /**
     * 标准编号
     */
    private String templateCode;
    /**
     * 适用设备类型
     */
    private Long deviceTypeId;
    @TableField(exist = false)
    private List<TemplateItemsDO> projectDOList;
    @TableField(exist = false)
    private List<TemplateItemsDO> drawList;
    @TableField(exist = false)
    private List<TemplateItemsDO> toolList;
    @TableField(exist = false)
    private List<TemplateItemsDO> materialList;
}
