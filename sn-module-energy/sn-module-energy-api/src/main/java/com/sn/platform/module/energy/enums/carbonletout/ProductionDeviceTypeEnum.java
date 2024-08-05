package com.sn.platform.module.energy.enums.carbonletout;

/**
 * 碳排放-生产设备类型
 * @author LLD
 * @date 2024/5/24
 */
public enum ProductionDeviceTypeEnum {

    DEVICE_TYPE_1(1, "滚轮架", "roller_Rack"),
    DEVICE_TYPE_2(2, "喷涂设备", "painting_equipment"),
    DEVICE_TYPE_3(3, "打砂设备", "sand_blasting_equipment"),
    DEVICE_TYPE_4(4, "焊机设备", "welding_equipment"),
    DEVICE_TYPE_5(5, "卷板设备", "plate_rolling_equipment"),
    DEVICE_TYPE_6(6, "切割设备", "cutting_equipment"),
    DEVICE_TYPE_7(7, "起重设备", "Lifting_equipment"),
    ;

    private Integer value;

    private String name;

    private String productCategoryCode;

    ProductionDeviceTypeEnum(Integer value, String name, String productCategoryCode) {
        this.value = value;
        this.name = name;
        this.productCategoryCode = productCategoryCode;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProductCategoryCode() {
        return productCategoryCode;
    }

    public void setProductCategoryCode(String productCategoryCode) {
        this.productCategoryCode = productCategoryCode;
    }
}
