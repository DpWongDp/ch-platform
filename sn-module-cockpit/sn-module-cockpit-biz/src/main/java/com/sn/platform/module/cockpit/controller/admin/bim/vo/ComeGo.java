package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆出入记录
 */
@Data
public class ComeGo {

    private static final long serialVersionUID = -1258450325125275552L;
    private String carNum;  //车牌
    private Long carOwnerId;    //车主id
    private Integer carStatus;  //车辆停车状态(0-进入，1-离开，2-只有出车)
    private Integer carType;  //车辆类型(0:内部人员,1:访客)
    private String cardNumber;  //卡号
    private String comeGate;  //入场道闸
    private String goGate;   //出场道闸
    private String comeVideoDev;  //进场的相机
    private String goVideoDev;  //出场的相机
    private Integer enterMode;  //入场方式:0-刷卡,1-自动识别（需核对）
    private String parkingTime;  //停车时长
    private String enterWayCode;    //入场车道编号
    private String exitWayCode;     //出场车道编号
    private LocalDateTime comeTime;   //入场时间
    private LocalDateTime goTime;     //出场时间
    private String originalPicPathEnter;    //进场抓拍图片url
    private String originalPicPathExit; //出场抓拍图片url
    private String ownerType;   //车主用户类型 0-临时用户；1-储值用户；2-月卡用户；3-长期用户
    private String parkingLot;  //场区名称
    private String parkingLotCode;  //场区编码
    private String payedMoney;  //已支付金额
    private String realCapturePicPathEnter; //入场抓拍图片 小图
    private String realCapturePicPathExit;  //出场抓拍图片 小图

}
