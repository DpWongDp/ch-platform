package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import java.io.Serializable;

/**
 * @author KahoChan
 * @date 2023/2/8
 * 人员识别记录查询
 */
public class PersonRecordModel implements Serializable {

    private static final long serialVersionUID = -6432722781278613103L;

    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认10
    private Integer pageSize;
    //人员类型 1:员工 2:访客 3:重点人员 4:全局陌生人 5:通道陌生人 必须
    private Integer personTag;
    //人员姓名最长40位 非必须
    private String personName;
    //设备UUID集合 非必须
    private String[] deviceUuids;
    //开始时间/毫秒 必须
    private Long startTime;
    //结束时间/毫秒 必须
    private Long endTime;

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPersonTag() {
        return personTag;
    }

    public void setPersonTag(Integer personTag) {
        this.personTag = personTag;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String[] getDeviceUuids() {
        return deviceUuids;
    }

    public void setDeviceUuids(String[] deviceUuids) {
        this.deviceUuids = deviceUuids;
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }
}
