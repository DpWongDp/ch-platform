package com.sn.platform.module.security.dal.dataobject.gtpspatrolling;

public enum GtpsPatrollingStatusDO {
    BEGIN("开始",1),
    FINISH("结束",0),
    NOTBEGIN("未开始",2);

    private String name;
    private Integer code;

    GtpsPatrollingStatusDO(String name, Integer code){
        this.name=name;
        this.code=code;
    }
    public static String getName(Integer code){
        for (GtpsPatrollingStatusDO value : GtpsPatrollingStatusDO.values()) {
            if (value.code == code){
                return value.name;
            }
        }
        return null;
    }
}
