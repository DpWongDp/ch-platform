package com.sn.platform.module.assets.dal.dataobject.productplan;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 生产计划 DO
 *
 * @author ZhangHH
 */
@TableName("assets_product_plan")
@KeySequence("assets_product_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductPlanDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 工艺类型（参考process_type）
     */
    private Integer processType;
    /**
     * 工程名称
     */
    private String projectName;
    /**
     * 计划名称
     */
    private String planName;
    /**
     * 关联设备产品类型（逗号分割）
     */
    private String productCodes;
    /**
     * 物量类型
     */
    private Integer quantityType;
    /**
     * 计划产量
     */
    private String plannedOutput;
    /**
     * 已完成
     */
    private String finish;
    /**
     * 待完成
     */
    private String toFinish;
    /**
     * 生产进度
     */
    private String productProgress;
    /**
     * 时间进度
     */
    private String timeProgress;
    /**
     * 计划周期
     */
    private Integer planCycle;
    /**
     * 计划周期开始时间
     */
    private LocalDateTime planCycleBeginTime;
    /**
     * 计划周期结束时间
     */
    private LocalDateTime planCycleEndTime;
    /**
     * 描述
     */
    private String description;

    /**
     * 实际开始时间
     */
    private LocalDateTime actualBeginTime;

    /**
     * 实际完成时间
     */
    private LocalDateTime actualEndTime;

    /**
     * 关联设备codes（逗号分割）
     */
    private String deviceCodes;

}
