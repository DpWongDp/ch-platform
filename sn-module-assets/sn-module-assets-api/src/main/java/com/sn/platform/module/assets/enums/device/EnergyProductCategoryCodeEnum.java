package com.sn.platform.module.assets.enums.device;

/**
 * 能源产品code 枚举类
 * @author LLD
 * @date 2024/11/21
 */
public enum EnergyProductCategoryCodeEnum {
    /**
     * 顶层编号
     */
    energySystem,
    /**
     * 电
     */
    electricityMeter,
    /**
     * 水
     */
    waterMeter,
    /**
     * 气
     */
    gasMeter
    ;

    /**
     * 判断产品编号是否存在
     * @param productCategoryCode 产品编号
     * @return 结果
     */
    public static Boolean exist(String productCategoryCode){
        EnergyProductCategoryCodeEnum[] values = EnergyProductCategoryCodeEnum.values();
        for(EnergyProductCategoryCodeEnum e : values){
            if(e.name().equals(productCategoryCode)){
                return true;
            }
        }
        return false;
    }
}
