package com.sn.platform.module.emergency.enums;

public interface DataTypeConstants {
    String  DEPUT_PEOPLE_EXCEL_LIST = "副指挥长"; // 副指挥长

    String  ORDER_PEOPLE_EXCEL_LIST = "其他队员"; // 其他队员

    String  JOIN_UNIT_EXCEL_LIST = "参加单位"; // 参加单位

    String  TEAM_PROPLE_EXCEL_LIST = "队伍成员"; // 队伍成员
    String  MATERIALS_PROPLE_EXCEL_LIST = "物资列表"; // 物资列表

    String  EMERGENCYJOB = "emergencyJob"; // emergencyMonthJob

    String  PROPOSAL = "PROPOSAL"; // 预案Enums类型

    String  EMERGENCY_DRILL_TYPE = "EMERGENCY_DRILL_TYPE"; // 演练级别Enums类型

    String  PROPOSAL_COMPOSITE = "0"; // 综合应急预案

    String  PROPOSAL_SPECIAL = "1"; // 专项应急预案

    String  PROPOSAL_SCENE = "2"; // 现场处置预案

    int BEFORE_ONE_YEAR_BY_MONTH= 12;//一年

    String KEY_START_TIME = "startTime";//开始时间 key

    String KEY_END_TIME = "endTime";//结束时间 key
    String  PERSONNEL_DEPUT_PEOPLE_TYPE="0";//副指挥长列表
    String PERSONNEL_ORDER_PEOPLE_TYPE="1";//其他成员列表
    String PERSONNEL_JOIN_UNIT_TYPE="2";//参与单位列表
    String PERSONNEL_TEAM_PROPLE_TYPE="3";//应急物资列表
    String PERSONNEL_MATERIALS_PROPLE_TYPE="4";//应急队伍列表
}
