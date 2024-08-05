package com.sn.platform.module.assets.controller.admin.device.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;

/**
 * excel导入 实体类
 * @author
 */
public class DeviceImportVO {
    @ExcelIgnore
    private String id;

    @ExcelProperty(value = "设备名称",index = 0)
    private String deviceName;

    @ExcelProperty(value = "设备编码",index = 1)
    private String deviceCode;

    @ExcelProperty(value = "第三方标识",index = 2)
    private String thirdId;

    @ExcelProperty(value = "产品名称",index = 3)
    private String productName;

    @ExcelProperty(value = "空间位置编码", index = 4)
    private String spaceCode;

    @ExcelProperty(value = "出厂日期", index = 5)
    private String productionDate;

    @ExcelProperty(value ="安装日期", index = 6)
    private String installationDate;

    @ExcelProperty(value =  "品牌", index = 7)
    private String brands;

    @ExcelProperty(value =  "型号", index = 8)
    private String model;

    @ExcelProperty(value =  "设备IP", index = 9)
    private String ip;

    @ExcelProperty(value =  "设备端口", index = 10)
    private String port;



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceCode() {
        return deviceCode;
    }

    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public String getThirdId() {
        return thirdId;
    }

    public void setThirdId(String thirdId) {
        this.thirdId = thirdId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getSpaceCode() {
        return spaceCode;
    }

    public void setSpaceCode(String spaceCode) {
        this.spaceCode = spaceCode;
    }

    public String getBrands() {
        return brands;
    }

    public void setBrands(String brands) {
        this.brands = brands;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(String productionDate) {
        this.productionDate = productionDate;
    }

    public String getInstallationDate() {
        return installationDate;
    }

    public void setInstallationDate(String installationDate) {
        this.installationDate = installationDate;
    }
}
