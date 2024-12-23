package com.sn.platform.module.assets.dal.dataobject.device;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 设备信息 DO
 *
 * @author lidongming
 */
@TableName("assets_device")
@KeySequence("assets_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private String id;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 第三方标识
     */
    private String thirdId;
    /**
     * 设备类型(0:直连设备,1:网关设备,2:网关子设备)
     */
    private String deviceType;

    /**
     *  派生(独立)物模型（rules告警规则 event事件 service服务 property属性）", example = "{"event": [{"itsOwn": "是否自有属性(默认0,1是自有可修改删除)", "remark": "备注", "eventName": "事件名称", "eventLevel": "事件级别", "configParam": "配置参数", "outputParam": "输出参数", "eventIdentify": "事件标识"}], "service": [{"itsOwn": "是否自有属性(默认0,1是自有可修改删除)", "remark": "备注", "isAsync": "是否异步", "inputParam": "输入参数", "outputParam": "输出参数", "serviceCode": "服务编码", "serviceName": "服务名称", "dataDescribe": "数据描述"}], "property": [{"unit": "单位", "itsOwn": "是否自有属性(默认0,1是自有可修改删除)", "remark": "备注", "dataType": "数据类型", "moduleValue": "数据模型参数值", "defaultValue": "默认值", "moduleRemark": "数据模型参数描述", "propertyCode": "属性标识符", "propertyName": "属性名称"}, {"sort": "1", "unit": "1", "remark": "1", "dataType": "1", "moduleValue": "1", "defaultValue": "1", "moduleRemark": "1", "propertyCode": "online", "propertyName": "online"}, {"sort": "0", "unit": "0", "remark": "0", "dataType": "0", "moduleValue": "0", "defaultValue": "0", "moduleRemark": "0", "propertyCode": "url", "propertyName": "视频流地址"}]}")
     */
    private String deriveMetadata;
    /**
     * 产品id
     */
    private String productId;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 产品名称
     */
    @TableField(exist = false)
    private String categoryName;
    /**
     * 父级设备ID
     */
    private String parentId;
    /**
     * 状态(notActive:禁用,online:在线,offline:离线,fault:故障)
     */
    private String state;
    /**
     * 空间位置ID
     */
    private String spaceId;
    /**
     * 空间位置
     */
    private String spaceName;
    /**
     * 图片地址
     */
    private String photoUrl;
    /**
     * 二维码地址
     */
    private String qrcodeUrl;
    /**
     * 品牌
     */
    private String brands;
    /**
     * 型号
     */
    private String model;
    /**
     * 地理位置
     */
    private String geoPoint;
    /**
     * 规格
     */
    private String spec;
    /**
     * 描述
     */
    private String description;
    /**
     * 设备IP
     */
    private String ip;
    /**
     * 设备端口
     */
    private String port;
    /**
     * MAC地址
     */
    private String mac;
    /**
     * 出厂日期
     */
    private LocalDateTime productionDate;
    /**
     * 安装日期
     */
    private LocalDateTime installationDate;
    /**
     * 使用状态(use:使用中,scrap:报废)
     */
    private String useState;
    /**
     * 拓展字段(json)
     */
    private String extended;
}
