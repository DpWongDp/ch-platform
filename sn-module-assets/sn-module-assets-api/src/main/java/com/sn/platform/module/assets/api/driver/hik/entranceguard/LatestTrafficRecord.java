package com.sn.platform.module.assets.api.driver.hik.entranceguard;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import lombok.experimental.Tolerate;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;


/**
 * @Author kaho
 * @Date 2022/1/10 10:38
 * 之前模块涉及太多模块代码,没时间验证,故直接新增
 */

@Schema(description = "人员通行记录")
@SuperBuilder
@Data
public class LatestTrafficRecord implements Serializable {

    @Tolerate
    public LatestTrafficRecord(){}

    /**
     * 事件ID，唯一标识这个事件(驱动中为eventId)
     */
    private String id;

    /**
     * 事件名称
     */
    private String eventName;

    /**
     * 事件产生时间(以该字段为起始结束时间配对查询)
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime eventTime;

    /**
     * 卡号
     */
    private String cardNo;

    /**
     * 人员唯一编码
     */
    private String personId;

    /**
     * 人员名称
     */
    private String personName;

    /**
     * 人员所属组织编码
     */
    private String orgIndexCode;

    /**
     * 人员所属组织名称
     */
    private String orgName;

    /**
     * 门禁点编码
     */
    private String doorIndexCode;

    /**
     * 门禁点名称
     */
    private String doorName;

    /**
     * 门禁点所在区域编码
     */
    private String doorRegionIndexCode;

    /**
     * 抓拍图片地址，通过接口获取门禁事件的图片接口获取门禁事件的图片数据
     */
    private String picUri;

    /**
     * 图片存储服务的唯一标识
     */
    private String svrIndexCode;

    /**
     * 事件类型，参考附录D2.1 门禁事件
     */
    private Integer eventType;

    /**
     * 进出类型(1：进 0：出 -1:未知)
     */
    private Integer inAndOutType;

    /**
     * 读卡器IndexCode
     */
    private String readerDevIndexCode;

    /**
     * 读卡器名称
     */
    private String readerDevName;

    /**
     * 控制器设备IndexCode-该字段与门禁第三方标识符对应
     */
    private String devIndexCode;

    /**
     * 控制器名称
     */
    private String devName;

    /**
     * 身份证图片uri，它是一个相对地址，可以通过获取门禁事件的图片接口，获取到图片的数据
     */
    private String identityCardUri;

    /**
     * 事件入库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime receiveTime;

    /**
     * 工号
     */
    private String jobNo;

    /**
     * 学号
     */
    private String studentId;

    /**
     * 证件号码
     */
    private String certNo;

    /**
     * 人员类型：0 未知，1 普通，2 来宾，3 黑名单，4 管理员
     */
    private Integer userType;
}

