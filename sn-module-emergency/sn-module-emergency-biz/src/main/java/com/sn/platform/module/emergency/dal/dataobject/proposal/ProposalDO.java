package com.sn.platform.module.emergency.dal.dataobject.proposal;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import lombok.*;

import java.util.List;

/**
 * 应急预案管理 DO
 *
 * @author 广西文船
 */
@TableName("emergency_proposal")
@KeySequence("emergency_proposal_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProposalDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 文件地址
     */
    private String fileUrl;
    /**
     * 指挥长id
     */
    private Long majorPeopleId;
    /**
     * 指挥长电话
     */
    private String majorPeopleTel;
    /**
     * 指挥长名字
     */
    @TableField(exist = false)
    private String majorPeopleName;
    /**
     * 采取措施
     */
    private String measures;
    /**
     * 应急预案编号
     */
    private String emergencyProposalCode;
    /**
     * 应急预案名称
     */
    private String emergencyProposalName;
    /**
     * 应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案
     */
    private int emergencyProposalType;
    /**
     * 应急预案类型名字
     */
    @TableField(exist = false)
    private String emergencyProposalTypeName;
    /**
     * 事故类型(knowl_incident_type) 0 其他爆炸,1 起重伤害,2 火灾
     */
    private int accidentType;
    /**
     * 事故类型名字
     */
    @TableField(exist = false)
    private String accidentTypeName;
    /**
     * 状态(emergency_record_state)0 不备案,1 备案
     */
    private int status;
    @TableField(exist = false)
    private String statusName;
    @TableField(exist = false)
    private List<ProposalUserDO> deputPeopleList;
    @TableField(exist = false)
    private List<ProposalUserDO> orderPeopleList;
    @TableField(exist = false)
    private List<ProposalUserDO> joinUnitList;
    @TableField(exist = false)
    private List<FileResultRespVO> fileList;
    @TableField(exist = false)
    private String deputPeopleExcelList;
    @TableField(exist = false)
    private String orderPeopleExcelList;
    @TableField(exist = false)
    private String joinUnitExcelList;
}
