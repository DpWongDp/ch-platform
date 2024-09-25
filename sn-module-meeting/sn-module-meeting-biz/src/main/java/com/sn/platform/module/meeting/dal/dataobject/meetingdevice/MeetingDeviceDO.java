package com.sn.platform.module.meeting.dal.dataobject.meetingdevice;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 会议室设备绑定关系 DO
 *
 * @author ZHH
 */
@TableName("meeting_device")
@KeySequence("meeting_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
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