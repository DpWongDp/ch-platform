package com.sn.platform.module.security.mq.consumer.personnel.bo;

import cn.hutool.core.date.DateTime;
import lombok.Data;


/**
 * @author wangyusi
 * @version 1.0
 * @description: 子系统上报的人员通行标准格式BO类
 * @date 2024/11/7
 */
@Data
public class PersonnelAccessDataRecordBO {

    /**
     * 编号
     */
    private String id;

    /**
     * 人员姓名
     */
    private String personnelName;

    /**
     * 人员类型(0:园区普通人员;1:外部访客) -- 判断逻辑待确认
     */
    private Integer personnelType;

    /**
     * 所属部门名称
     */
    private String organizationName;

    /**
     * 门禁设备id(即业务平台设备的第三方id)
     */
    private String thirdId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 所属产品类型 -- 待确定是否可以用来区分不同产品(人行道闸、门禁等)
     * 目前暂定 0:进出园产品;1:普通门禁产品
     */
    private Integer productType;

    /**
     * 通行时间(即开门时间)
     */
    private DateTime accessTime;

    /**
     * 通行位置(即：设备的安装位置)
     */
    private String accessLocation;

    /**
     * 抓拍照片
     */
    private String pictureUrl;

    /**
     * 通行类型(0:出;1:进)
     */
    private Integer accessType;

    /**
     * 租户id
     */
    private String tenantId;

}
