package com.sn.platform.framework.es.doc;

import lombok.Data;
import lombok.experimental.Accessors;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author ZHH
 * @description 通行记录es存储实体
 * @date 2024/7/22 13:37
 */
@Data
@Accessors(chain = true)
public class TrafficRecordDocument implements IDocument {


    /**
     * id
     */
    private Long id;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件时间
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
     * 时间戳（为数据上报的原始时间戳，数据上报的时间）事件时间
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime receiveTime;

    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 所属部门id
     */
    private String personDeptId;

    /**
     * 时间戳（为数据上报的原始时间戳，数据上报的时间）
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "epoch_millis")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Long timestamp;
    /**
     * 创建时间（当前数据保存的时间，业务创建时间）
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 文档ID，需要自定义
     */
    @IndexId(type = IdType.CUSTOMIZE)
    private String logId;

}
