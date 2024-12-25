package com.sn.platform.module.building.dal.dataobject.meetingdevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 会议室设备绑定关系 DO
 *
 * @author ZHH
 */
@TableName("building_meeting_device")
@KeySequence("building_meeting_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingDeviceDO extends BaseDO {

    /**
     * 会议室设备绑定关系id
     */
    @TableId
    private Long id;
    /**
     * 会议室id
     */
    private String meetingId;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 备注
     */
    private String remarks;

}