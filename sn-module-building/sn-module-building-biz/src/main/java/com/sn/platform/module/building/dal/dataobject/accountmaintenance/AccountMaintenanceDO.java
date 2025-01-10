package com.sn.platform.module.building.dal.dataobject.accountmaintenance;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 资产维保 DO
 *
 * @author 超级管理员
 */
@TableName("building_account_maintenance")
@KeySequence("building_account_maintenance_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountMaintenanceDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 工单编号
     */
    private String code;
    /**
     * 保修人ID
     */
    private Long reportId;
    /**
     * 报修人
     */
    private String reportName;
    /**
     * 联系电话
     */
    private String mobile;
    /**
     * 状态(0待派单,1处理中,2已处理,3审批通过,4审批驳回)
     */
    private Integer status;
    /**
     * 保修描述
     */
    private String remarks;
    /**
     * 资产ID
     */
    private Long accountId;
    /**
     * 资产名称
     */
    private String accountName;
    /**
     * 资产编号
     */
    private String accountCode;
    /**
     * 资产位置id
     */
    private Long accountSpaceId;
    /**
     * 资产位置名称
     */
    private String accountSpaceName;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 规格编号
     */
    private String specificationModel;
    /**
     * 资产所属部门ID 
     */
    private Long accountDeptId;
    /**
     * 资产所属部门
     */
    private String accountDeptName;
    /**
     * 保修图片(最多3张,逗号分隔)
     */
    private String reqPics;
    /**
     * 维修人员ID
     */
    private Long maintainerId;
    /**
     * 维修人员
     */
    private String maintainerName;
    /**
     * 维修人员ID
     */
    private Long maintainerDeptId;
    /**
     * 维修人员部分
     */
    private String maintainerDeptName;
    /**
     * 维修人员手机
     */
    private String maintainerMobile;
    /**
     * 维修情况描述
     */
    private String resultDescription;
    /**
     * 维修图片(最多3张,逗号分隔)
     */
    private String resultPics;
    /**
     * 审批人ID
     */
    private Long approver;
    /**
     * 审批人
     */
    private String approverName;
    /**
     * 审批意见(500字)
     */
    private String approveRemarks;
    /**
     * 审批结果(0驳回,1通过)
     */
    private Integer approveResult;
    /**
     * 审批时间
     */
    private LocalDateTime approveTime;
    /**
     * 报修时间
     */
    private LocalDateTime reportTime;
    /**
     * 资产品类ID
     */
    private Long accountConfigId;
    /**
     * 资产品类名称
     */
    private String accountConfigName;
}