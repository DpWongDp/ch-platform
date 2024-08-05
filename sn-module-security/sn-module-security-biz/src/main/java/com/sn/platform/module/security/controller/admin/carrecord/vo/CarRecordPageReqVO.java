package com.sn.platform.module.security.controller.admin.carrecord.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车辆通行记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarRecordPageReqVO extends PageParam {

    @Schema(description = "过车记录唯一标识")
    private String crossRecordSyscode;

    @Schema(description = "停车库唯一标识")
    private String parkSyscode;

    @Schema(description = "停车库名称", example = "赵六")
    private String parkName;

    @Schema(description = "出入口唯一标识")
    private String entranceSyscode;

    @Schema(description = "出入口名称", example = "王五")
    private String entranceName;

    @Schema(description = "车道唯一标识")
    private String roadwaySyscode;

    @Schema(description = "车道名称", example = "李四")
    private String roadwayName;

    @Schema(description = "是否出场 0-进场，1-出场")
    private Integer vehicleOut;

    @Schema(description = "放行模式 0-禁止放行，1-固定车包期，2-临时车入场，3-预约车入场，10-离线出场，11-缴费出场，12-预付费出场，13-免费出场，30- 非法卡不放行，31-手动放行，32-特殊车辆放行，33-节假日放行，35-群组放行，36-遥控器开闸")
    private Integer releaseMode;

    @Schema(description = "放行结果 0-未放行 1-正常放行 2-离线放行")
    private Integer releaseResult;

    @Schema(description = "放行方式 10-未开闸 11-自动开闸 12-人工/人工开闸 13-遥控器开闸")
    private Integer releaseWay;

    @Schema(description = "放行原因，100-固定车自动放行 101-临时车自动放行 102-预约车自动放行 103-一户多车自动放行", example = "不好")
    private Integer releaseReason;

    @Schema(description = "车牌号码")
    private String plateNo;

    @Schema(description = "卡片号码")
    private String cardNo;

    @Schema(description = "车辆颜色 0：其他颜色；1：白色；2：银色；3：灰色；4：黑色；5：红色；6：深蓝色；7：蓝色；8：黄色；9：绿色；10：棕色；11：粉色；12：紫色")
    private Integer vehicleColor;

    @Schema(description = "车辆类型 0：其他车；1：小型车；2：大型车；3：摩托车", example = "1")
    private Integer vehicleType;

    @Schema(description = "车牌颜色 0:蓝色,1:黄色,2:白色,3:黑色,4:绿色,5:民航黑色, 255:其他颜色")
    private Integer plateColor;

    @Schema(description = "车牌类型 0:标准民用车,1:02式民用车,2:武警车,3:警车,4:民用车双行尾牌车,5:使馆车,6:农用车,7:摩托车,8:新能源车", example = "1")
    private Integer plateType;

    @Schema(description = "车辆分类")
    private String carCategory;

    @Schema(description = "车辆分类名称", example = "芋艿")
    private String carCategoryName;

    @Schema(description = "车辆图片uri")
    private String vehiclePicUri;

    @Schema(description = "车牌图片uri")
    private String plateNoPicUri;

    @Schema(description = "人脸图片uri")
    private String facePicUri;

    @Schema(description = "图片服务唯一标识")
    private String aswSyscode;

    @Schema(description = "通过时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] crossTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
