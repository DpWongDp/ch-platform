package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import java.io.Serializable;

/**
 * @author KahoChan
 * @date 2023/2/8
 * 人员列表查询传参
 */
public class PersonQueryModel implements Serializable {

    private static final long serialVersionUID = -4757504860047840779L;

    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认20
    private Integer pageSize;
    //用户类别,1员工 2访客 3重点人员 非必须
    private Integer type;
    //用户姓名 非必须
    private String name;
    //身份证号 非必须
    private String identifyNum;
    //邮箱 非必须
    private String email;
    //员工编号 非必须
    private String code;
    //卡号 非必须
    private String cardNum;
    //唯一标识 非必须
    private String uniqueIdentify;
    //员工入职日期最小值(时间戳,毫秒) 非必须
    private Long staffEntryMinStamp;
    //员工入职日期最大值(时间戳,毫秒) 非必须
    private Long staffEntryMaxStamp;
    //访客创建日期最小值(时间戳,毫秒) 非必须
    private Long visitorCreateMinStamp;
    //访客创建日期最大值(时间戳,毫秒) 非必须
    private Long visitorCreateMaxStamp;
    //筛选访客状态类型,0不筛选,1有效,2无效 非必须
    private Integer filterVisitedType;
    //是否仅返回简单信息(id+name),默认false 非必须
    private Boolean simpleInfo;
    //是否按拼音排序,默认true 非必须
    private Boolean isPinyinOrder;
    //访客类型(1普通访客,2VIP访客) 非必须
    private Integer visitType;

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

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdentifyNum() {
        return identifyNum;
    }

    public void setIdentifyNum(String identifyNum) {
        this.identifyNum = identifyNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCardNum() {
        return cardNum;
    }

    public void setCardNum(String cardNum) {
        this.cardNum = cardNum;
    }

    public String getUniqueIdentify() {
        return uniqueIdentify;
    }

    public void setUniqueIdentify(String uniqueIdentify) {
        this.uniqueIdentify = uniqueIdentify;
    }

    public Long getStaffEntryMinStamp() {
        return staffEntryMinStamp;
    }

    public void setStaffEntryMinStamp(Long staffEntryMinStamp) {
        this.staffEntryMinStamp = staffEntryMinStamp;
    }

    public Long getStaffEntryMaxStamp() {
        return staffEntryMaxStamp;
    }

    public void setStaffEntryMaxStamp(Long staffEntryMaxStamp) {
        this.staffEntryMaxStamp = staffEntryMaxStamp;
    }

    public Long getVisitorCreateMinStamp() {
        return visitorCreateMinStamp;
    }

    public void setVisitorCreateMinStamp(Long visitorCreateMinStamp) {
        this.visitorCreateMinStamp = visitorCreateMinStamp;
    }

    public Long getVisitorCreateMaxStamp() {
        return visitorCreateMaxStamp;
    }

    public void setVisitorCreateMaxStamp(Long visitorCreateMaxStamp) {
        this.visitorCreateMaxStamp = visitorCreateMaxStamp;
    }

    public Integer getFilterVisitedType() {
        return filterVisitedType;
    }

    public void setFilterVisitedType(Integer filterVisitedType) {
        this.filterVisitedType = filterVisitedType;
    }

    public Boolean getSimpleInfo() {
        return simpleInfo;
    }

    public void setSimpleInfo(Boolean simpleInfo) {
        this.simpleInfo = simpleInfo;
    }

    public Boolean getPinyinOrder() {
        return isPinyinOrder;
    }

    public void setPinyinOrder(Boolean pinyinOrder) {
        isPinyinOrder = pinyinOrder;
    }

    public Integer getVisitType() {
        return visitType;
    }

    public void setVisitType(Integer visitType) {
        this.visitType = visitType;
    }
}
