package com.sn.platform.module.building.dal.dataobject.meeting;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 会议室信息管理 DO
 *
 * @author ZHH
 */
@TableName("building_meeting")
@KeySequence("building_meeting_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 会议室名称
     */
    private String name;
    /**
     * 会议室类型
     */
    private String type;
    /**
     * 会议室地点绑定
     */
    private String locationId;
    /**
     * 可容纳人数
     */
    private Integer capacity;
    /**
     * 管理部门
     */
    private String adminDept;
    /**
     * 启用状态
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;

}