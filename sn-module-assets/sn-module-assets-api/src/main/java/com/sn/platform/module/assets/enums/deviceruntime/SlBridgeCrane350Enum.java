package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 350t双梁桥式起重机产品枚举类
 * 处理需要计算的物模型枚举
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum SlBridgeCrane350Enum {
    /**
     * running 状态
     */
    MAIN_RISE("I01", false, "true", "主升上升"),
    MAIN_DESCEND("I02", false, "true", "主升下降"),
    TROLLEY_ADVANCE("I06", false, "true", "小车前进"),
    TROLLEY_RECOIL("I07", false, "true", "小车后退"),
    CART_LEFT("I20", false, "true", "大车左行"),
    CART_RIGHT("I21", false, "true", "大车右行"),

    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    CONTACTOR("I40", false, "true", "总接触器"),
    ;

    SlBridgeCrane350Enum(String modelKey, Boolean action, String value, String remark) {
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
        for(SlBridgeCrane350Enum val: SlBridgeCrane350Enum.values()){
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
     *
     * @param enums 枚举值
     * @return 结果
     */
    @SuppressWarnings("ALL")
    public static Boolean getRunningState(SlBridgeCrane350Enum[] enums) {
        for (SlBridgeCrane350Enum en : enums) {
            if ((SlBridgeCrane350Enum.MAIN_RISE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.MAIN_DESCEND.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.TROLLEY_ADVANCE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.TROLLEY_RECOIL.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.CART_LEFT.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.CART_RIGHT.getModelKey().equals(en.getModelKey()) && en.getAction())) {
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
    public static Boolean getOnlineState(SlBridgeCrane350Enum[] enums){
        for (SlBridgeCrane350Enum en : enums) {
            if ((SlBridgeCrane350Enum.MAIN_RISE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.MAIN_DESCEND.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.TROLLEY_ADVANCE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.TROLLEY_RECOIL.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.CART_LEFT.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.CART_RIGHT.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.ONLINE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SlBridgeCrane350Enum.CONTACTOR.getModelKey().equals(en.getModelKey()) && en.getAction())) {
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
            for(SlBridgeCrane350Enum val: SlBridgeCrane350Enum.values()){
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
