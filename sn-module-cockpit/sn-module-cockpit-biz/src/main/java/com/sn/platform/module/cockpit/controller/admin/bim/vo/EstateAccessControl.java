package com.sn.platform.module.cockpit.controller.admin.bim.vo;


import com.alibaba.fastjson.annotation.JSONField;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class EstateAccessControl{

  @JSONField(name = "personName")
  private String name;  //人员姓名
  @JSONField(name = "personType")
  private Integer identityType; //身份类型(1:内部员工,2:访客,3:重点人员)
  @JSONField(name = "verificationMode")
  private Integer entryType; //通行方式(0:人脸,1:人脸或刷卡,2:人脸及刷卡,3:人脸及密码,4:远程开门,5:二维码,100:刷卡,101:刷卡及密码,102:密码)

  private Integer passType;  //通行类型(0:未通行,1:通行,2:复合认证未通过,3:未通行(非活物攻击),4:未通行(高温),5:未通行(未佩戴口罩),6:未通行(健康码检测未通过))

  private String arrivalFloor;  //到达楼层 暂无对应字段 或 从设备归属区域取
  private Double temperature; //体温数据
  @JSONField(name = "temperatureType")
  private Integer status;  //状态(0:未检测,1:正常,2:高温)
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime passTime; //通行时间
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime startTime;  //开始时间
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime endTime;  //结束时间

  @JSONField(name = "deviceLocation")
  private String coordinateCode;  //门禁位置
  private String accessDoorLocation;  //门禁点位置
  private Integer maskType; //口罩状态，0：未检测，1：已佩戴，2：未佩戴
  private Integer healthyState; //健康码状态
  private Integer healthkitPasstype;  //健康码通行状态
  /**
   * 人员底库图片url
   */
  private String personImageUrl;
  /**
   * 抓拍图url
   */
  private String snapshotUrl;
  /**
   * 组织全路径
   */
  private String orgParentFullName;
  /**
   * 人体高温状态，0：未检测，1：正常，2：高温
   */
  private Integer temperatureType;
  /**
   * 活体结果。0 - 非活体; 1 - 活体;2 - 未知
   */
  private Integer livenessType;
  /**
   * 抓拍设备在抓拍时的状态。0 -未激活; 1 - 在线未绑定; 2 - 离线未绑定; 3 - 在线; 4 - 离线; 5 - 解绑中
   */
  private Integer deviceStatus;
  /**
   * 人员uuid
   */
  private String personUuid;
  /**
   * 员工编码
   */
  private String personCode;
  /**
   * 访客类型。1 - 普通访客, 2 - VIP访客
   */
  private Integer visitType;
  /**
   * 访问人员的uuid
   */
  private String visitPeronUuid;
  /**
   * 访问人员的类型。1 - 员工⼯; 2 -访客; 3 - 重点人员
   */
  private Integer visitPersonType;
  /**
   * 访问人员的员工编码
   */
  private String visitPersonCode;
  /**
   * 访问人员的姓名
   */
  private String visitPersonName;
  /**
   * 来访原因
   */
  private String visitReason;
  /**
   * 访客单位
   */
  private String visitFirm;
  /**
   * 访客车牌
   */
  private String visitNumPlate;
  private Integer recognitionType;  //识别人员类型1 - 员工; 2 - 访客; 3 - 重点人员（黑名单） ; 4 -通道陌生人; 5 - 未识别 ; 6 - VIP访客
  private String orgNickName; //组织别名
  private String orgFullName; //组织名称

  /**
   * 进or出 0进，1出
   */
  private Integer throughType;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Integer getIdentityType() {
    return identityType;
  }

  public void setIdentityType(Integer identityType) {
    this.identityType = identityType;
  }

  public Integer getEntryType() {
    return entryType;
  }

  public void setEntryType(Integer entryType) {
    this.entryType = entryType;
  }

  public Integer getPassType() {
    return passType;
  }

  public void setPassType(Integer passType) {
    this.passType = passType;
  }

  public String getArrivalFloor() {
    return arrivalFloor;
  }

  public void setArrivalFloor(String arrivalFloor) {
    this.arrivalFloor = arrivalFloor;
  }

  public Double getTemperature() {
    return temperature;
  }

  public void setTemperature(Double temperature) {
    this.temperature = temperature;
  }

  public Integer getStatus() {
    return status;
  }

  public void setStatus(Integer status) {
    this.status = status;
  }

  public LocalDateTime getPassTime() {
    return passTime;
  }

  public void setPassTime(LocalDateTime passTime) {
    this.passTime = passTime;
  }

  public LocalDateTime getStartTime() {
    return startTime;
  }

  public void setStartTime(LocalDateTime startTime) {
    this.startTime = startTime;
  }

  public LocalDateTime getEndTime() {
    return endTime;
  }

  public void setEndTime(LocalDateTime endTime) {
    this.endTime = endTime;
  }

  public String getCoordinateCode() {
    return coordinateCode;
  }

  public void setCoordinateCode(String coordinateCode) {
    this.coordinateCode = coordinateCode;
  }

  public String getAccessDoorLocation() {
    return accessDoorLocation;
  }

  public void setAccessDoorLocation(String accessDoorLocation) {
    this.accessDoorLocation = accessDoorLocation;
  }

  public Integer getMaskType() {
    return maskType;
  }

  public void setMaskType(Integer maskType) {
    this.maskType = maskType;
  }

  public Integer getHealthyState() {
    return healthyState;
  }

  public void setHealthyState(Integer healthyState) {
    this.healthyState = healthyState;
  }

  public Integer getHealthkitPasstype() {
    return healthkitPasstype;
  }

  public void setHealthkitPasstype(Integer healthkitPasstype) {
    this.healthkitPasstype = healthkitPasstype;
  }

  public String getPersonImageUrl() {
    return personImageUrl;
  }

  public void setPersonImageUrl(String personImageUrl) {
    this.personImageUrl = personImageUrl;
  }

  public String getSnapshotUrl() {
    return snapshotUrl;
  }

  public void setSnapshotUrl(String snapshotUrl) {
    this.snapshotUrl = snapshotUrl;
  }

  public String getOrgParentFullName() {
    return orgParentFullName;
  }

  public void setOrgParentFullName(String orgParentFullName) {
    this.orgParentFullName = orgParentFullName;
  }

  public Integer getTemperatureType() {
    return temperatureType;
  }

  public void setTemperatureType(Integer temperatureType) {
    this.temperatureType = temperatureType;
  }

  public Integer getLivenessType() {
    return livenessType;
  }

  public void setLivenessType(Integer livenessType) {
    this.livenessType = livenessType;
  }

  public Integer getDeviceStatus() {
    return deviceStatus;
  }

  public void setDeviceStatus(Integer deviceStatus) {
    this.deviceStatus = deviceStatus;
  }

  public String getPersonUuid() {
    return personUuid;
  }

  public void setPersonUuid(String personUuid) {
    this.personUuid = personUuid;
  }

  public String getPersonCode() {
    return personCode;
  }

  public void setPersonCode(String personCode) {
    this.personCode = personCode;
  }

  public Integer getVisitType() {
    return visitType;
  }

  public void setVisitType(Integer visitType) {
    this.visitType = visitType;
  }

  public String getVisitPeronUuid() {
    return visitPeronUuid;
  }

  public void setVisitPeronUuid(String visitPeronUuid) {
    this.visitPeronUuid = visitPeronUuid;
  }

  public Integer getVisitPersonType() {
    return visitPersonType;
  }

  public void setVisitPersonType(Integer visitPersonType) {
    this.visitPersonType = visitPersonType;
  }

  public String getVisitPersonCode() {
    return visitPersonCode;
  }

  public void setVisitPersonCode(String visitPersonCode) {
    this.visitPersonCode = visitPersonCode;
  }

  public String getVisitPersonName() {
    return visitPersonName;
  }

  public void setVisitPersonName(String visitPersonName) {
    this.visitPersonName = visitPersonName;
  }

  public String getVisitReason() {
    return visitReason;
  }

  public void setVisitReason(String visitReason) {
    this.visitReason = visitReason;
  }

  public String getVisitFirm() {
    return visitFirm;
  }

  public void setVisitFirm(String visitFirm) {
    this.visitFirm = visitFirm;
  }

  public String getVisitNumPlate() {
    return visitNumPlate;
  }

  public void setVisitNumPlate(String visitNumPlate) {
    this.visitNumPlate = visitNumPlate;
  }

  public Integer getRecognitionType() {
    return recognitionType;
  }

  public void setRecognitionType(Integer recognitionType) {
    this.recognitionType = recognitionType;
  }

  public String getOrgNickName() {
    return orgNickName;
  }

  public void setOrgNickName(String orgNickName) {
    this.orgNickName = orgNickName;
  }

  public String getOrgFullName() {
    return orgFullName;
  }

  public void setOrgFullName(String orgFullName) {
    this.orgFullName = orgFullName;
  }

  public Integer getThroughType() {
    return throughType;
  }

  public void setThroughType(Integer throughType) {
    this.throughType = throughType;
  }
}
