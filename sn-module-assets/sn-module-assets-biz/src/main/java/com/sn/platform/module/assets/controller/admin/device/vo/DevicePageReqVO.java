package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DevicePageReqVO extends PageParam {

    @Schema(description = "设备名称", example = "王五")
    private String deviceName;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "第三方标识", example = "10542")
    private String thirdId;

    @Schema(description = "设备类型(0:直连设备,1:网关设备,2:网关子设备)", example = "1")
    private String deviceType;

    @Schema(description = "派生(独立)物模型（rules告警规则 event事件 service服务 property属性）", example = "{\"event\": [{\"itsOwn\": \"是否自有属性(默认0,1是自有可修改删除)\", \"remark\": \"备注\", \"eventName\": \"事件名称\", \"eventLevel\": \"事件级别\", \"configParam\": \"配置参数\", \"outputParam\": \"输出参数\", \"eventIdentify\": \"事件标识\"}], \"service\": [{\"itsOwn\": \"是否自有属性(默认0,1是自有可修改删除)\", \"remark\": \"备注\", \"isAsync\": \"是否异步\", \"inputParam\": \"输入参数\", \"outputParam\": \"输出参数\", \"serviceCode\": \"服务编码\", \"serviceName\": \"服务名称\", \"dataDescribe\": \"数据描述\"}], \"property\": [{\"unit\": \"单位\", \"itsOwn\": \"是否自有属性(默认0,1是自有可修改删除)\", \"remark\": \"备注\", \"dataType\": \"数据类型\", \"moduleValue\": \"数据模型参数值\", \"defaultValue\": \"默认值\", \"moduleRemark\": \"数据模型参数描述\", \"propertyCode\": \"属性标识符\", \"propertyName\": \"属性名称\"}, {\"sort\": \"1\", \"unit\": \"1\", \"remark\": \"1\", \"dataType\": \"1\", \"moduleValue\": \"1\", \"defaultValue\": \"1\", \"moduleRemark\": \"1\", \"propertyCode\": \"online\", \"propertyName\": \"online\"}, {\"sort\": \"0\", \"unit\": \"0\", \"remark\": \"0\", \"dataType\": \"0\", \"moduleValue\": \"0\", \"defaultValue\": \"0\", \"moduleRemark\": \"0\", \"propertyCode\": \"url\", \"propertyName\": \"视频流地址\"}]}")

    private String deriveMetadata;

    @Schema(description = "产品id", example = "22473")
    private String productId;

    @Schema(description = "产品名称", example = "李四")
    private String productName;

    @Schema(description = "父级设备ID", example = "21426")
    private String parentId;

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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "空间位置ID")
    private String spaceId;

    @Schema(description = "空间位置")
    private String spaceName;

    @Schema(description = "可能有多个品类编码(逗号分割)",example = "SMOKE_SENSOR,CAMERA")
    private String categoryCode;

    @Schema(description = "设备IP")
    private String ip;

    @Schema(description = "设备端口")
    private String port;

    @Schema(description = "MAC地址")
    private String mac;

    @Schema(description = "出厂日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] productionDate;

    @Schema(description = "安装日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] installationDate;

    @Schema(description = "多个产品编号（逗号分割）", example = "22905")
    private String productCodes;

    @Schema(description = "使用状态(use:使用中,scrap:报废)")
    private String useState;

    @Schema(description = "设备id集合")
    private List<String> deviceIdList;

    @Schema(description = "租户id")
    private Long tenantId;
}
