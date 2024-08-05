package com.sn.platform.module.risk.dal.dataobject.casualphoto;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 随手拍 DO
 *
 * @author 广西文船
 */
@TableName("risk_casual_photo")
@KeySequence("risk_casual_photo_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CasualPhotoDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 隐患问题描述
     */
    private String name;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 隐患类型ID(vulnerability_type.id)
     */
    private Long vulnerabilityTypeId;
    /**
     * 隐患类型名称
     */
    private String vulnerabilityTypeName;
    /**
     * 隐患级别(0一般隐患 1严重隐患)
     */
    private Integer vulnerabilityLevel;
    /**
     * 隐患时间
     */
    private LocalDateTime occurTime;
    /**
     * 发生区域
     */
    private String occurLocation;
    /**
     * 关联设备IDS(逗号分割)
     */
    private String deviceIds;
    /**
     * 关联设备名称(逗号分割)
     */
    private String deviceNames;
    /**
     * 隐患审核人ID
     */
    private Long judgeId;
    /**
     * 隐患审核人姓名
     */
    private String judgeName;
    /**
     * 抄送人IDS
     */
    private String copierForIds;
    /**
     * 抄送人姓名
     */
    private String copierForName;
    /**
     * 备注
     */
    private String description;
    /**
     * 附件
     */
    private String attach;
    /**
     * 整改部门ID
     */
    private Long deptId;
    /**
     * 整改部门名称
     */
    private String deptName;
    /**
     * 限制整改日期
     */
    private LocalDateTime limitTime;
    /**
     * 实际整改日期
     */
    private LocalDateTime actualTime;
    /**
     * 随后拍状态(0审核中,1无隐患,2待整改,3待验收,4验收不合格,5已整改)
     */
    private Integer state;
    /**
     * 整改人ID
     */
    private Long reformId;
    /**
     * 整改人姓名
     */
    private String reformName;
    /**
     * 整改结果(图片URL)
     */
    private String reformResult;
    /**
     * 整改意见
     */
    private String reformRemark;
    /**
     * 验收人ID
     */
    private Long reviewId;
    /**
     * 验收人姓名
     */
    private String reviewName;
    /**
     * 验收结果(图片URL)
     */
    private String reviewResult;
    /**
     * 验收意见
     */
    private String reviewRemark;
    /**
     * 整改时间
     */
    private LocalDateTime reformTime;
    /**
     * 验收时间
     */
    private LocalDateTime reviewTime;
    /**
     * 是否逾期(0否,1是)
     */
    private Integer expired;
}
