package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 焊接设备产品枚举类
 * 处理需要计算的物模型枚举
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum WeldingEquipmentEnum {
    /**
     * running 状态
     * fault 状态 DS 1运行 2 待机 >2 都是故障
     */
    I("I", false, "", "实际电流"),
    DS("DS", false, "", "设备状态"),
    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    ;


    WeldingEquipmentEnum(String modelKey, Boolean action, String value, String remark) {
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
        if(WeldingEquipmentEnum.DS.getModelKey().equals(key)){
            this.setValue(value);
            return;
        }
        for(WeldingEquipmentEnum val: WeldingEquipmentEnum.values()){
            if(val.getModelKey().equals(key) && StrUtil.isNotEmpty(value) && Integer.parseInt(value) > 0){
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
    public static Boolean getRunningState(WeldingEquipmentEnum[] enums) {
        for (WeldingEquipmentEnum en : enums) {
            if (WeldingEquipmentEnum.I.getModelKey().equals(en.getModelKey()) && en.getAction()) {
                return true;
            }
            if(WeldingEquipmentEnum.DS.getModelKey().equals(en.getModelKey()) && StrUtil.isNotEmpty(en.getValue())
                && 1 == Integer.parseInt(en.getValue())){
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
    public static Boolean getOnlineState(WeldingEquipmentEnum[] enums){
        for (WeldingEquipmentEnum en : enums) {
            if (WeldingEquipmentEnum.I.getModelKey().equals(en.getModelKey()) && en.getAction()) {
                return true;
            }
            if(WeldingEquipmentEnum.DS.getModelKey().equals(en.getModelKey()) && StrUtil.isNotEmpty(en.getValue())
                    && (1 == Integer.parseInt(en.getValue()) || 2 == Integer.parseInt(en.getValue()))){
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
    public static Boolean getFaultState(WeldingEquipmentEnum[] enums){
        for (WeldingEquipmentEnum en : enums) {
            if (WeldingEquipmentEnum.I.getModelKey().equals(en.getModelKey()) && en.getAction()) {
                return true;
            }
            if(WeldingEquipmentEnum.DS.getModelKey().equals(en.getModelKey()) && StrUtil.isNotEmpty(en.getValue())
                    && Integer.parseInt(en.getValue()) > 2){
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
            for(WeldingEquipmentEnum val: WeldingEquipmentEnum.values()){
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

    public void setValue(String value) {
        this.value = value;
    }
}
