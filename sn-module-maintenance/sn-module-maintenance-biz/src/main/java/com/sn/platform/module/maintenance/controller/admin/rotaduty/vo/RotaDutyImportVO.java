package com.sn.platform.module.maintenance.controller.admin.rotaduty.vo;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 值班信息导入 实体类
 * @author
 */
public class RotaDutyImportVO {

    @ExcelProperty(value =  "值班人员", index = 0)
    private String dutyUser;

    @ExcelProperty(value =  "值班班次", index = 1)
    private String typeId;

    @ExcelProperty(value =  "排班时间（yyyy-mm-dd）", index = 2)
    private String dutyTime;

    public String getDutyUser() {
        return dutyUser;
    }

    public void setDutyUser(String dutyUser) {
        this.dutyUser = dutyUser;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public String getDutyTime() {
        return dutyTime;
    }

    public void setDutyTime(String dutyTime) {
        this.dutyTime = dutyTime;
    }
}
