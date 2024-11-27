package com.sn.platform.module.building.dal.dataobject.meetingorder;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.util.Date;

/**
 * 会议室预约 DO
 *
 * @author ZHH
 */
@TableName("building_meeting_order")
@KeySequence("building_meeting_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingOrderDO extends BaseDO {

    /**
     * 预约记录id
     */
    @TableId
    private Long id;
    /**
     * 会议室id
     */
    private String meetingId;
    /**
     * 主题
     */
    private String theme;
    /**
     * 人数
     */
    private Integer peopleNum;
    /**
     * 会议主讲人
     */
    private String hostPersonName;
    /**
     * 申请人
     */
    private String appointmentPersonId;
    /**
     * 申请时间
     */
    private Date applyTime;
    /**
     * 通过时间
     */
    private Date appointmentDate;
    /**
     * 会议开始时间
     */
    private Date startTime;
    /**
     * 会议结束时间
     */
    private Date endTime;
    /**
     * 预约状态
     */
    private Integer appointmentStatus;
    /**
     * 会议时长
     */
    private String meetingTime;
    /**
     * 会议文件逗号分隔
     */
    private String meetingFiles;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 审核人
     */
    private String reviewId;
    /**
     * 审核时间
     */
    private Date reviewTime;
    /**
     * 预约人手机号
     */
    private String mobile;
    /**
     * 参会人员id逗号分隔
     */
    private String meetingPeople;
    /**
     * 会议内容
     */
    private String meetingDetail;

}