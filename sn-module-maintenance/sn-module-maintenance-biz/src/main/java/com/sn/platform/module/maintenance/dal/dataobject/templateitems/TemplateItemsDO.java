package com.sn.platform.module.maintenance.dal.dataobject.templateitems;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 保养标准关联工具 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_template_items")
@KeySequence("maintenance_template_items_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplateItemsDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 标准id
     */
    private Long templateId;
    /**
     * 名称
     */
    private String name;
    /**
     * 工具数量
     */
    private Integer toolNum;
    /**
     * 资料图纸编号
     */
    private Long drawId;
    /**
     * (tool_type)0,资料图纸,1,工具,2,耗材,3,项目
     */
    private String toolType;
    /**
     * 答案A
     */
    private String column1;
    /**
     * 答案C
     */
    private String column2;
    /**
     * 答案B
     */
    private String column3;
    /**
     * 答案D
     */
    private String column4;
    /**
     * 答案E
     */
    private String column5;

}
