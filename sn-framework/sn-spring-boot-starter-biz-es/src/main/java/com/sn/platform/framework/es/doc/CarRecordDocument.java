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
public class CarRecordDocument implements IDocument {

    /**
     * id
     */
    private Long id;
    /**
     * 过车记录唯一标识
     */
    private String crossRecordSyscode;
    /**
     * 停车库唯一标识
     */
    private String parkSyscode;
    /**
     * 停车库名称
     */
    private String parkName;
    /**
     * 出入口唯一标识
     */
    private String entranceSyscode;
    /**
     * 出入口名称
     */
    private String entranceName;
    /**
     * 车道唯一标识
     */
    private String roadwaySyscode;
    /**
     * 车道名称
     */
    private String roadwayName;
    /**
     * 是否出场 0-进场，1-出场
     */
    private Integer vehicleOut;
    /**
     * 放行模式 0-禁止放行，1-固定车包期，2-临时车入场，3-预约车入场，10-离线出场，11-缴费出场，12-预付费出场，13-免费出场，30- 非法卡不放行，31-手动放行，32-特殊车辆放行，33-节假日放行，35-群组放行，36-遥控器开闸
     */
    private Integer releaseMode;
    /**
     * 放行结果 0-未放行 1-正常放行 2-离线放行
     */
    private Integer releaseResult;
    /**
     * 放行方式 10-未开闸 11-自动开闸 12-人工/人工开闸 13-遥控器开闸
     */
    private Integer releaseWay;
    /**
     * 放行原因，100-固定车自动放行 101-临时车自动放行 102-预约车自动放行 103-一户多车自动放行
     */
    private Integer releaseReason;
    /**
     * 车牌号码
     */
    private String plateNo;
    /**
     * 卡片号码
     */
    private String cardNo;
    /**
     * 车辆颜色 0：其他颜色；1：白色；2：银色；3：灰色；4：黑色；5：红色；6：深蓝色；7：蓝色；8：黄色；9：绿色；10：棕色；11：粉色；12：紫色
     */
    private Integer vehicleColor;
    /**
     * 车辆类型 0：其他车；1：小型车；2：大型车；3：摩托车
     */
    private Integer vehicleType;
    /**
     * 车牌颜色 0:蓝色,1:黄色,2:白色,3:黑色,4:绿色,5:民航黑色, 255:其他颜色
     */
    private Integer plateColor;
    /**
     * 车牌类型 0:标准民用车,1:02式民用车,2:武警车,3:警车,4:民用车双行尾牌车,5:使馆车,6:农用车,7:摩托车,8:新能源车
     */
    private Integer plateType;
    /**
     * 车辆分类
     */
    private String carCategory;
    /**
     * 车辆分类名称
     */
    private String carCategoryName;
    /**
     * 车辆图片uri
     */
    private String vehiclePicUri;
    /**
     * 车牌图片uri
     */
    private String plateNoPicUri;
    /**
     * 人脸图片uri
     */
    private String facePicUri;
    /**
     * 图片服务唯一标识
     */
    private String aswSyscode;
    /**
     * 通过时间
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime crossTime;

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

    /**
     * 设备id
     */
    private String deviceId;

}
