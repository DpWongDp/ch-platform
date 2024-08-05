package com.sn.platform.module.assets.api.driver.hik.parking;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 停车收费记录
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarChargeRecord {
    /**
     * 缴费记录唯一标识
     */
    private String recordSyscode;
    /**
     * 停车库唯一标识
     */
    private String parkSyscode;
    /**
     * 停车库名称
     */
    private String parkName;
    /**
     * 车牌号码
     */
    private String plateNo;
    /**
     * cardNo
     */
    private String cardNo;
    /**
     * 收费规则唯一标识
     */
    private String chargeRuleSyscode;
    /**
     * 收费规则名称
     */
    private String chargeRuleName;
    /**
     * 账单总金额
     */
    private String totalCost;
    /**
     * 应收金额
     */
    private String supposeCost;
    /**
     * 减免金额
     */
    private String deduceCost;
    /**
     * 实收金额
     */
    private String cost;
    /**
     * 异常收费规则唯一标识
     */
    private String exceptionRuleSyscode;
    /**
     * 异常收费规则名称否
     */
    private String exceptionRuleName;
    /**
     * 优惠规则唯一标识
     */
    private String reductRuleSyscode;
    /**
     * 优惠规则名称
     */
    private String reductRuleName;
    /**
     * 优惠类型
     * 0：优惠金额
     * 1：折扣
     * 2：全免
     * 4：优惠时长
     */
    private String reductType;
    /**
     * 收费来源
     * 1：岗亭客户端
     * 2：人工客户端
     * 3：自助客户端
     * 4：收费宝
     * 5：第三方
     * 6：手机
     */
    private Integer chargeSource;
    /**
     * 收费方式
     * 1：现金
     * 2：储值账户
     * 3：第三方
     * 4：支付宝
     * 5：微信
     * 6：无感支付
     */
    private Integer chargeType;
    /**
     * 0：其他车
     * 1：小型车
     * 2：大型车
     * 3：摩托车
     */
    private Integer vehicleType;
    /**
     *车牌类型
     * 0:标准民用车,1:02式民用车,2:武警车,3:警车,4:民用车双行尾牌车,5:使馆车,6:农用车,7:摩托车,8:新能源车
     */
    private Integer plateType;
    /**
     *  车辆入场时间
     */
    private String inTime;
    /**
     * 缴费时间
     */
    private String payTime;
    /**
     * 车辆入场记录唯一标识
     */
    private String enRecordSyscode;
    /**
     * 车辆出场记录唯一标识
     */
    private String exRecordSyscode;
    /**
     * 收费员名称
     */
    private String operator;
    /**
     * 本次减免金额,单位：元
     */
    private String discountAmount;
    /**
     * 优惠券码
     */
    private String couponCode;
    /**
     * 停车时长,单位：分钟
     */
    private Integer parkTime;
    /**
     * 出入口唯一标识
     */
    private String entranceSyscode;
    /**
     * 出入口名称
     */
    private String entranceName;
}
