package com.sn.platform.module.risk.dal.dataobject.accident;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 安全风险管理-事故类型 DO
 *
 * @author 广西文船
 */
@TableName("risk_accident_type")
@KeySequence("risk_accident_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccidentTypeDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 事故类型编号
     */
    private String code;
    /**
     * 事故类型名称
     */
    private String name;
    /**
     * 事故发生应急处理措施(200字)
     */
    private String measure;

}
