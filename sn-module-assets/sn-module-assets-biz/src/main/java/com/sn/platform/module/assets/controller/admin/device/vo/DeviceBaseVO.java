package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 设备信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceBaseVO {

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "设备名称不能为空")
    private String deviceName;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "设备编码不能为空")
    private String deviceCode;

    @Schema(description = "第三方标识", example = "10542")
    private String thirdId;

    @Schema(description = "设备类型(device:直连设备,gateway:网关设备,childrenDevice:网关子设备)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String deviceType;

    @Schema(description = "派生(独立)物模型（rules告警规则 event事件 service服务 property属性）", example = "{\"event\": [{\"itsOwn\": \"是否自有属性(默认0,1是自有可修改删除)\", \"remark\": \"备注\", \"eventName\": \"事件名称\", \"eventLevel\": \"事件级别\", \"configParam\": \"配置参数\", \"outputParam\": \"输出参数\", \"eventIdentify\": \"事件标识\"}], \"service\": [{\"itsOwn\": \"是否自有属性(默认0,1是自有可修改删除)\", \"remark\": \"备注\", \"isAsync\": \"是否异步\", \"inputParam\": \"输入参数\", \"outputParam\": \"输出参数\", \"serviceCode\": \"服务编码\", \"serviceName\": \"服务名称\", \"dataDescribe\": \"数据描述\"}], \"property\": [{\"unit\": \"单位\", \"itsOwn\": \"是否自有属性(默认0,1是自有可修改删除)\", \"remark\": \"备注\", \"dataType\": \"数据类型\", \"moduleValue\": \"数据模型参数值\", \"defaultValue\": \"默认值\", \"moduleRemark\": \"数据模型参数描述\", \"propertyCode\": \"属性标识符\", \"propertyName\": \"属性名称\"}, {\"sort\": \"1\", \"unit\": \"1\", \"remark\": \"1\", \"dataType\": \"1\", \"moduleValue\": \"1\", \"defaultValue\": \"1\", \"moduleRemark\": \"1\", \"propertyCode\": \"online\", \"propertyName\": \"online\"}, {\"sort\": \"0\", \"unit\": \"0\", \"remark\": \"0\", \"dataType\": \"0\", \"moduleValue\": \"0\", \"defaultValue\": \"0\", \"moduleRemark\": \"0\", \"propertyCode\": \"url\", \"propertyName\": \"视频流地址\"}]}")
    private String deriveMetadata;

    @Schema(description = "产品id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22473")
    @NotNull(message = "产品id不能为空")
    private String productId;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotNull(message = "产品名称不能为空")
    private String productName;

    @Schema(description = "父级设备ID", example = "21426")
    private String parentId;

    @Schema(description = "空间位置ID", example = "21426")
    private String spaceId;

    @Schema(description = "状态(notActive:禁用,online:在线,offline:离线,fault:故障)")
    private String state;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "二维码地址", example = "https://www.iocoder.cn")
    private String qrcodeUrl;

    @Schema(description = "品牌")
    private String brands;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "地理位置")
    private String geoPoint;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "空间名称", example = "123")
    private String spaceName;

    @Schema(description = "设备IP")
    private String ip;

    @Schema(description = "设备端口")
    private String port;

    @Schema(description = "MAC地址")
    private String mac;

    @Schema(description = "出厂日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime productionDate;

    @Schema(description = "安装日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime installationDate;

    @Schema(description = "使用状态(use:使用中,scrap:报废)")
    private String useState;
    
    @Schema(description = "拓展字段(json)", example = """
            如三相表：
            {
                "meterType": "unit/public",
                "meterCategory": "电表: [common/sharp_peaks_flat_valley], 水表(暂无): [cold/hot]",
                "meterProperty": "common/intellect",
                "meterRange": "【具体数值，两位小数】",
                "meterMultiplyingPower": "【倍率数值，整数】",
                "meterAttritionRate": "【损耗率数值，百分数,1位小数】"
            }
            """)
    private String extended;
}
