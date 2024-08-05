package com.sn.platform.module.risk.dal.dataobject.check;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 风险-检查类型 DO
 *
 * @author 广西文船
 */
@TableName("risk_check_type")
@KeySequence("risk_check_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckTypeDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 检查类型编码
     */
    private String code;
    /**
     * 名称
     */
    private String name;
    /**
     * 签到(1需要, 0不需要)
     */
    private Boolean sign;
    /**
     * 描述(200字)
     */
    private String description;

}
