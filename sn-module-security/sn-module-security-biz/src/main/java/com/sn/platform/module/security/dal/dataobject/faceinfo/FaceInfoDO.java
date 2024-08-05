package com.sn.platform.module.security.dal.dataobject.faceinfo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 人脸信息 DO
 *
 * @author ZhangHH
 */
@TableName("security_face_info")
@KeySequence("security_face_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FaceInfoDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 布控名称
     */
    private String name;
    /**
     * 任务类型
     */
    private String taskType;
    /**
     * 人员信息id
     */
    private String personnelId;
    /**
     * 相似度(0-100)
     */
    private String similarity;
    /**
     * 告警级别
     */
    private String alarmLevel;
    /**
     * 告警类型
     */
    private String alarmType;
    /**
     * 所属人脸组ID
     */
    private String listId;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 黑名单组/白名单组
     */
    private Integer groupType;
    /**
     * 布控开始时间
     */
    private LocalDateTime startTime;
    /**
     * 布控结束时间
     */
    private LocalDateTime endTime;

}
