package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 100t双梁桥式起重机产品枚举类
 * 处理需要计算的物模型枚举
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum SlBridgeCrane100Enum {
    /**
     * running 状态
     */
    MAIN_BRAKE("I06", false, "true", "主升制动"),
    TROLLEY_BRAKE("I26", false, "true", "小车制动"),
    CART_BRAKE("I36", false, "true", "大车制动"),
    VICE_BRAKE("I66", false, "true", "副升制动"),

    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    CONTACTOR("I55", false, "true", "总接触器"),
    ;


    SlBridgeCrane100Enum(String modelKey, Boolean action, String value, String remark) {
        this.modelKey = modelKey;
        this.action = action;
        this.value = value;
        this.remark = remark;
    }

    /**
     * 物模型Key
     */
    private String modelKey;
    /**
     * 是否活动
     */
    private Boolean action;
    /**
     * 触发值，与该值一直则为活动的
     */
    private String value;
    /**
     * 备注
     */
    private String remark;

    /**
     * 根据上报的物模型进行设置运行状态
     * @param key key
     * @param value 值
     */
    public void setModelAction(String key, String value){
        for(SlBridgeCrane100Enum val: SlBridgeCrane100Enum.values()){
            if(val.getModelKey().equals(key) && val.getValue().equals(value)){
                val.setAction(true);
                return;
            }else {
                val.setAction(false);
            }
        }
    }

    /**
     * 获取当前是否为运行状态
     * @param enums 枚举值
     * @return 结果
     */
    @SuppressWarnings("ALL")
    public static Boolean getRunningState(SlBridgeCrane100Enum[] enums){
        for(SlBridgeCrane100Enum en : enums){
            if((SlBridgeCrane100Enum.MAIN_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.TROLLEY_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.CART_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.VICE_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())){
                return true;
            }
        }
        return false;
    }

    /**
     * 获取当前是否为在线状态
     * @param enums 枚举值
     * @return true在线 false离线
     */
    @SuppressWarnings("ALL")
    public static Boolean getOnlineState(SlBridgeCrane100Enum[] enums){
        for(SlBridgeCrane100Enum en : enums){
            if((SlBridgeCrane100Enum.MAIN_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.TROLLEY_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.CART_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.VICE_BRAKE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.ONLINE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane100Enum.CONTACTOR.getModelKey().equals(en.getModelKey()) && en.getAction())){
                return true;
            }
        }
        return false;
    }

    /**
     * 校验所有物模型key
     * @param key 待校验值
     * @return 结果
     */
    public static Boolean checkAllKey(String key){
        if(StrUtil.isNotEmpty(key)){
            for(SlBridgeCrane100Enum val: SlBridgeCrane100Enum.values()){
                if(val.getModelKey().equals(key)){
                    return true;
                }
            }
        }
        return false;
    }


    public void setAction(Boolean action) {
        this.action = action;
    }

}
