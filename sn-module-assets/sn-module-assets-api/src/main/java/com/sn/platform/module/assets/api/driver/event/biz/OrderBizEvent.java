package com.sn.platform.module.assets.api.driver.event.biz;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 订单
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderBizEvent {
    private String orderNo;
    private String mealID;
    private String mealName;
    private Integer payPrice;
    private Integer refundPrice;
    private String payPlatformID;
    private String payPlatformName;
    private String memberID;
    private String memberName;
    private String phoneNumber;
    private Integer status;
    private Integer mealCardPay;
    private String cashPay;
    private String wechatPay;
    private String alipayPay;
    private Integer otherPay;
    private String otherPayID;
    private String otherPayMethodName;
    private String updateTime;
}
