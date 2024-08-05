package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 数控切割机产品枚举类
 * 处理需要计算的物模型枚举
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum SkCuttingMachineEnum {
    /**
     * running 状态
     */
    INUSE("INUSE", false, "true", "加工状态"),
    X_APC("XAPC", false, "", "X轴零件坐标"),
    Y_APC("YAPC", false, "", "Y轴零件坐标"),
    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    IN_FREE("INFREE", false, "true", "空闲状态"),
    IN_MAIN("INMAIN", false, "true", "保养状态"),
    /**
     * fault 状态
     */
    IN_FAULT("INFAULT", false, "true", "故障状态"),
    ;


    SkCuttingMachineEnum(String modelKey, Boolean action, String value, String remark) {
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
        for(SkCuttingMachineEnum val: SkCuttingMachineEnum.values()){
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
    public static Boolean getRunningState(SkCuttingMachineEnum[] enums) {
        for (SkCuttingMachineEnum en : enums) {
            if ((SkCuttingMachineEnum.INUSE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.X_APC.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.Y_APC.getModelKey().equals(en.getModelKey()) && en.getAction())) {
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
    public static Boolean getOnlineState(SkCuttingMachineEnum[] enums){
        for (SkCuttingMachineEnum en : enums) {
            if ((SkCuttingMachineEnum.INUSE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.X_APC.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.Y_APC.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.ONLINE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.IN_FREE.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (SkCuttingMachineEnum.IN_MAIN.getModelKey().equals(en.getModelKey()) && en.getAction())) {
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
    public static Boolean getFaultState(SkCuttingMachineEnum[] enums){
        for (SkCuttingMachineEnum en : enums) {
            if ((SkCuttingMachineEnum.IN_FAULT.getModelKey().equals(en.getModelKey()) && en.getAction())) {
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
            for(SkCuttingMachineEnum val: SkCuttingMachineEnum.values()){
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
