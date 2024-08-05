package com.sn.platform.module.emergency.dal.dataobject.proposaluser;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 应急预案关联人员 DO
 *
 * @author 广西文船
 */
@TableName("emergency_proposal_user")
@KeySequence("emergency_proposal_user_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProposalUserDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 应急预案编号
     */
    @Schema(description = "应急预案编号")
    private Long emergencyProposalId;
    /**
     * 人员编号
     */
    @Schema(description = "人员编号")
    private Long userId;
    /**
     * 人员名字
     */
    @TableField(exist = false)
    private String userName;
    /**
     * 人员电话或者
     */
    @Schema(description = "人员电话")
    private String userTel;
    /**
     * 参与单位名称
     */
    @Schema(description = "参与单位名称")
    private String joinUnitName;
    /**
     * 参与单位主要负责人
     */
    @Schema(description = "参与单位主要负责人")
    private String joinUnitUser;
    /**
     * 人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)
     */
    @Schema(description = "人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)")
    private String type;
    /**
     * 参与单位主要负责人电话
     */
    @Schema(description = "参与单位主要负责人电话")
    private String joinUnitTel;
    /**
     * 关联应急物资或者应急队伍的id
     */
    @Schema(description = "关联应急物资或者应急队伍的id")
    private Long relationId;

}
