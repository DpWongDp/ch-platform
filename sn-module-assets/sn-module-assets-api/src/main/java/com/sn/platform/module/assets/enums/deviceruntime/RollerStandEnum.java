package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 滚轮架产品枚举类
 * 处理需要计算的物模型枚举
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum RollerStandEnum {
    /**
     * running 状态
     */
    ST("ST", false, "true", "运行"),
    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    STANDBY("STANDBY", false, "true", "待机"),
    ;


    RollerStandEnum(String modelKey, Boolean action, String value, String remark) {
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
        for(RollerStandEnum val: RollerStandEnum.values()){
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
     * @param key 待校验值
     * @return 结果
     */
    public static Boolean checkAllKey(String key){
        if(StrUtil.isNotEmpty(key)){
            for(RollerStandEnum val: RollerStandEnum.values()){
                if(val.getModelKey().equals(key)){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 获取当前是否为运行状态
     * @param enums 枚举值
     * @return 结果
     */
    @SuppressWarnings("ALL")
    public static Boolean getRunningState(RollerStandEnum[] enums){
        for(RollerStandEnum en : enums){
            if((RollerStandEnum.ST.getModelKey().equals(en.getModelKey()) && en.getAction())){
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
    public static Boolean getOnlineState(RollerStandEnum[] enums){
        for(RollerStandEnum en : enums){
            if((RollerStandEnum.ST.getModelKey().equals(en.getModelKey()) && en.getAction())
            || (RollerStandEnum.ONLINE.getModelKey().equals(en.getModelKey()) && en.getAction())
            || (RollerStandEnum.STANDBY.getModelKey().equals(en.getModelKey()) && en.getAction())){
                return true;
            }
        }
        return false;
    }

    public void setAction(Boolean action) {
        this.action = action;
    }

}
