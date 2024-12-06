package com.sn.platform.module.cockpit.controller.admin.bim.vo;


import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

public class SceneMeetingRoom {

  private static final long serialVersionUID = -8390551429586783077L;

  private String roomId; //会议室编号(非id)
  private String name;  //会议室名称
  private String position;  //位置
  private Integer number;   //可容纳人数
  private String equipment; //会议室设备
  private Integer status;   //状态(0:停用,1:启用)
  private String subscriber;  //预定人
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime startTime;  //开始时间
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime endTime;  //结束时间
  private Integer hisCount; //历史使用次数
  private Double hisHours;  //历史使用小时
  private Boolean using;  //使用true,空闲false 状态
  private Date searchTime;  //查询时间

  public String getRoomId() {
    return roomId;
  }

  public void setRoomId(String roomId) {
    this.roomId = roomId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getPosition() {
    return position;
  }

  public void setPosition(String position) {
    this.position = position;
  }

  public Integer getNumber() {
    return number;
  }

  public void setNumber(Integer number) {
    this.number = number;
  }

  public String getEquipment() {
    return equipment;
  }

  public void setEquipment(String equipment) {
    this.equipment = equipment;
  }

  public Integer getStatus() {
    return status;
  }

  public void setStatus(Integer status) {
    this.status = status;
  }

  public String getSubscriber() {
    return subscriber;
  }

  public void setSubscriber(String subscriber) {
    this.subscriber = subscriber;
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

  public Integer getHisCount() {
    return hisCount;
  }

  public void setHisCount(Integer hisCount) {
    this.hisCount = hisCount;
  }

  public Double getHisHours() {
    return hisHours;
  }

  public void setHisHours(Double hisHours) {
    this.hisHours = hisHours;
  }

  public Boolean getUsing() {
    return using;
  }

  public void setUsing(Boolean using) {
    this.using = using;
  }

  public Date getSearchTime() {
    return searchTime;
  }

  public void setSearchTime(Date searchTime) {
    this.searchTime = searchTime;
  }
}
