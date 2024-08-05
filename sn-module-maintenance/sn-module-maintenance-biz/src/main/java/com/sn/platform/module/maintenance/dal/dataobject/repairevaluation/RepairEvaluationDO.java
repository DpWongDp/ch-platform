package com.sn.platform.module.maintenance.dal.dataobject.repairevaluation;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 报修工单评价管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_repair_evaluation")
@KeySequence("maintenance_repair_evaluation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairEvaluationDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 响应效率评价分
     */
    private Double responseEfficiency;
    /**
     * 服务质量评价分
     */
    private Double serviceQuality;
    /**
     * 满意度评价分
     */
    private Double satisfaction;
    /**
     * 备注
     */
    private String remark;
    /**
     * 工单id
     */
    private Long orderId;
}
