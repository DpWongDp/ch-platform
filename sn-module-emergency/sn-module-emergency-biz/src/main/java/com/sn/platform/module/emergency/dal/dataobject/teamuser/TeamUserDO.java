package com.sn.platform.module.emergency.dal.dataobject.teamuser;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 应急队伍关联人员 DO
 *
 * @author 广西文船
 */
@TableName("emergency_team_user")
@KeySequence("emergency_team_user_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamUserDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 人员编号
     */
    private Integer userId;
    /**
     * 人员电话
     */
    private String userTel;
    /**
     * 人员名字
     */
    @TableField(exist = false)
    private String userName;
    /**
     * 应急队伍编号
     */
    private Long emergencyTeamId;

}
