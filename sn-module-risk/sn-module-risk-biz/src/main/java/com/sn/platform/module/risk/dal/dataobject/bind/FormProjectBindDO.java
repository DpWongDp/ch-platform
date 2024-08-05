package com.sn.platform.module.risk.dal.dataobject.bind;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 风险-项目检查表&检查项目关系 DO
 *
 * @author 广西文船
 */
@TableName("risk_form_project_bind")
@KeySequence("risk_form_project_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormProjectBindDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 检查表ID
     */
    private Long infoId;
    /**
     * 检查项目ID(_risk_check_project.id)
     */
    private Long itemId;

}
