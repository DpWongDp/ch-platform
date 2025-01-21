package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import java.io.Serializable;

/**
 * @author KahoChan
 * @date 2023/2/8
 * 人员轨迹传参
 */
public class PersonTrackModel implements Serializable {

    private static final long serialVersionUID = -5491742658216347728L;

    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认10
    private Integer pageSize;
    //人员UUID (不能和profileUuid同时出现) 非必须
    private String personUuid;
    //档案ID (不能和personUuid同时出现) 非必须
    private String profileUuid;
    //身份证号码 非必须
    private String number;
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

    public String getPersonUuid() {
        return personUuid;
    }

    public void setPersonUuid(String personUuid) {
        this.personUuid = personUuid;
    }

    public String getProfileUuid() {
        return profileUuid;
    }

    public void setProfileUuid(String profileUuid) {
        this.profileUuid = profileUuid;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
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
