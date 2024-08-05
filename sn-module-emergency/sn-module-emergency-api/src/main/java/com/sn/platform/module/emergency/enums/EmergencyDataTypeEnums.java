package com.sn.platform.module.emergency.enums;

public enum EmergencyDataTypeEnums {

    SWITCH_START("1","启动","SWITCH"),
    SWITCH_STOP("0","停止","SWITCH"),
    DRILL_START("1","已演练","DRILL"),
    DRILL_STOP("0","未演练","DRILL"),

    EMERGENCY_DRIL_FREQUENCY_DAY("2","临时","EMERGENCY_DRIL_FREQUENCY"),
    EMERGENCY_DRIL_FREQUENCY_MONTH("1","每月","EMERGENCY_DRIL_FREQUENCY"),
    EMERGENCY_DRIL_FREQUENCY_YEAR("0","每年","EMERGENCY_DRIL_FREQUENCY"),

    DATE_YEAR("year","年","DATE"),

    DATE_MONTH("month","月","DATE"),

    PROPOSAL_COMPOSITE("0","综合应急预案","PROPOSAL"),
    PROPOSAL_SPECIAL("1","专项应急预案","PROPOSAL"),
    PROPOSAL_SCENE("2","现场处置预案","PROPOSAL"),
    FILINGS_STATUS_NO("0","否","FILINGS_STATUS"),
    FILINGS_STATUS_YES("1","是","FILINGS_STATUS"),
    EMERGENCY_DRILL_TYPE_COMPANY("0","公司级","EMERGENCY_DRILL_TYPE"),
    EMERGENCY_DRILL_TYPE_DEPARTMENT("1","部门级","EMERGENCY_DRILL_TYPE"),
    EMERGENCY_DRILL_TYPE_WORKSHOP("2","车间级","EMERGENCY_DRILL_TYPE"),
//人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)
    PERSONNEL_TYPE_DEPUT_PEOPLE("0","副指挥长列表","PERSONNEL_TYPE"),
    PERSONNEL_TYPE_ORDER_PEOPLE("1","其他成员列表","PERSONNEL_TYPE"),
    PERSONNEL_TYPE_JOIN_UNIT("2","参与单位列表","PERSONNEL_TYPE"),
    PERSONNEL_TYPE_TEAM_PROPLE("3","应急物资列表","PERSONNEL_TYPE"),
    PERSONNEL_TYPE_MATERIALS_PROPLE("4","应急队伍列表","PERSONNEL_TYPE");
    /**
     * 中文值
     */
    private String describe;
    /**
     * 枚举值
     */
    private String value;
    /**
     * 区分类型
     */
    private String attr;

    public String getDescribe() {
        return describe;
    }

    public String getValue() {
        return value;
    }

    public String getAttr(){
        return attr;
    }
    EmergencyDataTypeEnums(String value, String describe,String attr){
        this.value=value;
        this.describe=describe;
        this.attr=attr;
    }
    /**
     * 根据Key得到枚举的Value
     * 普通for循环遍历，比较判断
     *
     * @param key
     * @return
     */
    public static String getEnumType(String key,String value) {
        EmergencyDataTypeEnums[] alarmGrades = EmergencyDataTypeEnums.values();
        for (int i = 0; i < alarmGrades.length; i++) {
            if (alarmGrades[i].getAttr().equals(key)&&alarmGrades[i].getValue().equals(value)) {
                return alarmGrades[i].getDescribe();
            }
        }
        return null;
    }
}
