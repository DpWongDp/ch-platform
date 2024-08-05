package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.door;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 门禁事件data
 * @author ZHH
 * @date 2023/9/22
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoorEventData {

    /**
     * 人员身份证信息
     */
    private ExtEventIdentityCardInfo extEventIdentityCardInfo;

    /**
     * 人员通道号
     */
    private Integer ExtAccessChannel;

    /**
     * 报警输入/防区通道
     */
    private Integer ExtEventAlarmInID;

    /**
     * 报警输出通道
     */
    private Integer ExtEventAlarmOutID;

    /**
     * 卡号
     */
    private String ExtEventCardNo;

    /**
     * 事件输入通道
     */
    private Integer ExtEventCaseID;

    /**
     * 事件类型代码
     */
    private Integer ExtEventCode;

    /**
     * 通道事件信息
     */
    private ExtEventCustomerNumInfo extEventCustomerNumInfo;

    /**
     * 门编号
     */
    private Integer ExtEventDoorID;

    /**
     * 身份证图片URL
     */
    private String ExtEventIDCardPictureURL;

    /**
     * 进出方向
     * 进出类型
     * 1：进
     * 0：出
     * -1:未知
     */
    private Integer ExtEventInOut;

    /**
     * 就地控制器id
     */
    private Integer ExtEventLocalControllerID;

    /**
     * 主设备拨码
     */
    private Integer ExtEventMainDevID;

    /**
     * 人员编号
     */
    private String ExtEventPersonNo;

    /**
     * 图片的url
     */
    private String ExtEventPictureURL;

    /**
     * 读卡器id
     */
    private Integer ExtEventReaderID;

    /**
     * 读卡器类别
     */
    private Integer ExtEventReaderKind;

    /**
     * 报告上传通道
     */
    private Integer ExtEventReportChannel;

    /**
     * 群组编号
     */
    private Integer ExtEventRoleID;

    /**
     * 分控制器硬件ID
     */
    private Integer ExtEventSubDevID;

    /**
     * 刷卡次数
     */
    private Integer ExtEventSwipNum;

    /**
     * 事件类型
     * 如普通门禁事件为0,身份证信息事件为1，客流量统计为2
     */
    private Integer ExtEventType;

    /**
     * 多重认证序号
     */
    private Integer ExtEventVerifyID;

    /**
     * 白名单单号
     */
    private Integer ExtEventWhiteListNo;

    /**
     * 事件上报驱动的时间
     * 用于统计事件上报延时，Unix时间戳，精确到微秒，例： "1558576265810000"代表 2019/5/23 9:51:5.000
     */
    private String ExtReceiveTime;

    /**
     * 事件流水号
     */
    private Integer Seq;

    /**
     * 用户类型
     * 人员类型：0 未知，1 普通，2 来宾，3 黑名单，4 管理员
     */
    private Integer UserType;

    /**
     * 图片服务器唯一编码
     */
    private String svrIndexCode;

}
