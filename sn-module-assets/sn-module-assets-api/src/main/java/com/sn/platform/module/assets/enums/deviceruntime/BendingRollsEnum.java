package com.sn.platform.module.assets.enums.deviceruntime;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 三辊卷板机产品枚举类
 * 处理需要计算的物模型枚举
 * @author LLD
 * @date 2024/3/19
 */
@Getter
public enum BendingRollsEnum {
    /**
     * running 状态
     */
    RUNNING00("Q00", false, "true", "辊道电机运行状态1"),
    RUNNING01("Q01", false, "true", "辊道电机运行状态2"),
    RUNNING02("Q02", false, "true", "辊道电机运行状态3"),
    RUNNING03("Q03", false, "true", "辊道电机运行状态4"),
    RUNNING04("Q04", false, "true", "辊道电机运行状态5"),
    RUNNING05("Q05", false, "true", "辊道电机运行状态6"),
    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE", false, "1", "在线状态"),
    ;


    BendingRollsEnum(String modelKey, Boolean action, String value, String remark) {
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
        for(BendingRollsEnum val: BendingRollsEnum.values()){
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
    public static Boolean getRunningState(BendingRollsEnum[] enums){
        for(BendingRollsEnum en : enums){
            if((BendingRollsEnum.RUNNING00.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING01.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING02.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING03.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING04.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING05.getModelKey().equals(en.getModelKey()) && en.getAction())){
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
    public static Boolean getOnlineState(BendingRollsEnum[] enums){
        for(BendingRollsEnum en : enums){
            if((BendingRollsEnum.RUNNING00.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING01.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING02.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING03.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING04.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.RUNNING05.getModelKey().equals(en.getModelKey()) && en.getAction())
                    || (BendingRollsEnum.ONLINE.getModelKey().equals(en.getModelKey()) && en.getAction())){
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
            for(BendingRollsEnum val: BendingRollsEnum.values()){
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
