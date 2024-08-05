package com.sn.platform.module.risk.dal.dataobject.form;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 风险-检查 DO
 *
 * @author 广西文船
 */
@TableName("risk_form_info")
@KeySequence("risk_form_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormInfoDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 编号
     */
    private String code;
    /**
     * 名称
     */
    private String name;
    /**
     * 类型(1作业/岗位隐患排查, 2设备隐患排查)
     */
    private Integer type;
    /**
     * 适用设备类型
     */
    private String deviceType;
    /**
     * 状态(1启用, 0禁用)
     */
    private Integer enabled;
    /**
     * 描述(200字)
     */
    private String description;

}
