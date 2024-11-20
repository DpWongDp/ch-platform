package com.sn.platform.module.security.dal.dataobject.trafficrecord;

import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 通行记录 DO
 *
 * @author ZhangHH
 */
//@TableName("security_traffic_record")
//@KeySequence("security_traffic_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrafficRecordDO extends BaseDO {

    /**
     * id
     */
//    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 文档ID，需要自定义
     */
    private String logId;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件时间
     */
    private LocalDateTime eventTime;
    /**
     * 通行位置
     */
    private String crossPlace;
    /**
     * 门禁点位置
     */
    private String doorName;
    /**
     * 人员名称
     */
    private String personName;
    /**
     * 事件日期
     */
    private String eventDate;
    /**
     * 人员类型
     */
    private Integer userType;
    /**
     * 进出类型（0出 1进）
     */
    private Integer inAndOutType;
    /**
     * 抓拍图片url
     */
    private String picUri;
    /**
     * 所属部门
     */
    private String personDept;
    /**
     * 事件时间
     */
    private LocalDateTime receiveTime;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 所属部门id
     */
    private String personDeptId;
}
