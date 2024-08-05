package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 打砂设备产品枚举类
 * 处理需要计算的物模型枚举
 *
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum SandingDeviceEnum {
    /**
     * running 状态
     */
    POWER("Q06", false, "true", "电源控制"),
    CLOSED("I02", false, "true", "自动收砂运行指示"),
    SPRAY("I04", false, "true", "自动喷砂运行指示"),
    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    /**
     * fault 状态
     */
    FAULT("Q00", false, "true", "故障指示"),
    ;


    SandingDeviceEnum(String modelKey, Boolean action, String value, String remark) {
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
        for(SandingDeviceEnum val: SandingDeviceEnum.values()){
            if(val.getModelKey().equals(key) && val.getValue().equals(value)){
                val.setAction(true);
                return;
            }else {
                val.setAction(false);
            }
        }
    }

    /**
     * 校验所有物模型key
     *
     * @param key 待校验值
     * @return 结果
     */
    public static Boolean checkAllKey(String key) {
        if (StrUtil.isNotEmpty(key)) {
            for (SandingDeviceEnum val : SandingDeviceEnum.values()) {
                if (val.getModelKey().equals(key)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 获取当前是否为运行状态
     *
     * @param enums 枚举值
     * @return 结果
     */
    @SuppressWarnings("ALL")
    public static Boolean getRunningState(SandingDeviceEnum[] enums) {
        for (SandingDeviceEnum en : enums) {
            if ((SandingDeviceEnum.POWER.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SandingDeviceEnum.CLOSED.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SandingDeviceEnum.SPRAY.getModelKey().equals(en.getModelKey()) && en.getAction())) {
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
    public static Boolean getOnlineState(SandingDeviceEnum[] enums){
        for (SandingDeviceEnum en : enums) {
            if ((SandingDeviceEnum.POWER.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SandingDeviceEnum.CLOSED.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SandingDeviceEnum.SPRAY.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SandingDeviceEnum.ONLINE.getModelKey().equals(en.getModelKey()) && en.getAction())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取当前是否为故障状态
     * @param enums 枚举值
     * @return true 故障
     */
    @SuppressWarnings("ALL")
    public static Boolean getFaultState(SandingDeviceEnum[] enums){
        for (SandingDeviceEnum en : enums) {
            if ((SandingDeviceEnum.FAULT.getModelKey().equals(en.getModelKey()) && en.getAction())) {
                return true;
            }
        }
        return false;
    }

    public void setAction(Boolean action) {
        this.action = action;
    }
}
