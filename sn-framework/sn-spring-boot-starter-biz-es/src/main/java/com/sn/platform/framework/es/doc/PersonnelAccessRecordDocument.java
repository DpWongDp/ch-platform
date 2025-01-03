package com.sn.platform.framework.es.doc;

import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;
import org.springframework.format.annotation.DateTimeFormat;
import com.sn.platform.framework.common.util.date.DateUtils;

import java.time.LocalDateTime;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行es存储对象类
 * @date 2024/11/7
 */
@Data
public class PersonnelAccessRecordDocument implements IDocument{

    /**
     * 主键-文档id
     */
    @IndexId(type = IdType.CUSTOMIZE)
    private String logId;

    /**
     * 业务id(第三方厂商人员通行记录唯一id)
     */
    private String businessId;

    /**
     * 人员姓名
     */
    private String personnelName;

    /**
     * 人员类型(0:园区普通人员;1:外部访客) -- 判断逻辑待确认
     */
    private Integer personnelType;

    /**
     * 所属部门名称
     */
    private String organizationName;

    /**
     * 产品Id
     */
    private String productId;

    /**
     * 设备id
     */
    private String deviceId;

    /**
     * 门禁设备id(即业务平台设备的第三方id)
     */
    private String thirdId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 所属产品类型 -- 待确定是否可以用来区分不同产品(人行道闸、门禁等)
     */
    private Integer productType;

    /**
     * 通行时间(即开门时间)es中存时间戳
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "epoch_millis")
    @DateTimeFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long accessTime;

    /**
     * 通行位置(即：设备的安装位置)
     */
    private String accessLocation;

    /**
     * 抓拍照片
     */
    private String pictureUrl;

    /**
     * 通行类型(0:出;1:进)
     */
    private Integer accessType;

    /**
     * 时间戳（为数据上报的原始时间戳，数据上报的时间）
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "epoch_millis")
    @DateTimeFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long timestamp;

    /**
     * 创建时间（当前数据保存的时间，业务创建时间）
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @DateTimeFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime createTime;

    /**
     * 租户id
     */
    private String tenantId;

}
