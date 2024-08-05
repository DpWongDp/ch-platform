package com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 工单关联设备填写管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_template_order_deitems")
@KeySequence("maintenance_template_order_deitems_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplateOrderDeitemsDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 工单设备列表id
     */
    private String deviceInfId;
    /**
     * 标准项id
     */
    private String itemId;
    /**
     * 标准项类型
     */
    private Integer itemsType;
    /**
     * 题目
     */
    private String itemsName;
    /**
     * 答案1
     */
    private String column1;
    /**
     * 答案2
     */
    private String column2;
    /**
     * 答案3
     */
    private String column3;
    /**
     * 答案4
     */
    private String column4;
    /**
     * 答案5
     */
    private String column5;

}
