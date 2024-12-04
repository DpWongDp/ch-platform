package com.sn.platform.module.cockpit.controller.admin.bim.vo;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.format.DateTimeFormatter;

/**
 * 访客现场登记记录实体类
 * @author KahoChan
 */
@Data
public class EstateVisitorRegisterRecord implements Serializable {

  @Serial
  private static final long serialVersionUID = 3094583582475747500L;

  private String id; //id
  private String name;  //姓名
  private String phone;  //手机号码
  private String identifyNum;  //身份证号码
  private Integer visitType; //状态(0:待审核,1:审核通过，2:审核未通过)
  private String captureTime; //来访人数
  private String visitName; //受访者姓名
  private String visitPhone; //受访者手机号码
  private Integer isBook; //是否预约1:预约 0:未预约
  private Integer passStatus; //审核状态(1 未审核, 2审核通过 3审核失败)
  private String location;  //登记门岗
  private Integer year; //年
  private Integer month; //月
  private Integer day; //天
  private Integer hour; //时
  private Integer minute; //分钟
  private String startTime; //开始时间
  private String endTime; //结束时间


  @Override
  public String toString() {
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String visitType = "";
    String isBook = "";
    String passStatus = "";
    if (this.visitType != null){
      if (this.visitType.equals(1)){
        visitType = "访客";
      }
      if (this.visitType.equals(2)){
        visitType = "办事";
      }
    }
    if (this.isBook != null){
      if (this.isBook.equals(1)){
        isBook = "预约";
      }
      if (this.isBook.equals(0)){
        isBook = "未预约";
      }
    }
    if (this.passStatus != null){
      if (this.passStatus.equals(1)){
        passStatus = "未审核";
      }
      if (this.passStatus.equals(2)){
        passStatus = "审核通过";
      }
      if (this.passStatus.equals(3)){
        passStatus = "审核失败";
      }
    }
    return "EstateVisitorRegisterRecord{" +
            "name='" + name + 
            ", phone='" + phone + 
            ", identifyNum='" + identifyNum +
            ", visitType=" + visitType +
            ", captureTime='" + captureTime + 
            ", visitName='" + visitName + 
            ", visitPhone='" + visitPhone + 
            ", isBook=" + isBook +
            ", passStatus=" + passStatus +
            ", location='" + location +
            '}';
  }
}
