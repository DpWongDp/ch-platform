package com.sn.platform.module.emergency.dal.dataobject.team;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import lombok.*;

import java.util.List;

/**
 * 应急队伍 DO
 *
 * @author 广西文船
 */
@TableName("emergency_team")
@KeySequence("emergency_team_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 负责人id
     */
    private Long majorPeopleId;
    /**
     * 负责人电话
     */
    private String majorPeopleTel;
    /**
     * 负责人姓名
     */
    @TableField(exist = false)
    private String majorPeopleName;
    /**
     * 分管负责人id
     */
    private Long deputyPeopleId;
    /**
     * 分管负责人电话
     */
    private String deputyPeopleTel;
    /**
     * 分管负责人姓名
     */
    @TableField(exist = false)
    private String deputyPeopleName;
    /**
     * 文件地址
     */
    private String fileUrl;
    /**
     * 队伍类型
     */
    private int teamType;
    /**
     * 队伍类型名字
     */
    @TableField(exist = false)
    private String teamTypeName;
    /**
     * 队伍名称
     */
    private String teamName;
    /**
     * 队伍队员列表
     */
    @TableField(exist = false)
    private List<TeamUserDO> teamPropleList;
    @TableField(exist = false)
    private String teamPropleExcelList;
    /**
     * 文件列表
     */
    @TableField(exist = false)
    private List<FileResultRespVO> fileResultList;
    /**
     * 应急预案编号
     */
    @TableField(exist = false)
    private String emergencyProposalId;
    /**
     * 应急预案名字
     */
    @TableField(exist = false)
    private String emergencyProposalName;
}
