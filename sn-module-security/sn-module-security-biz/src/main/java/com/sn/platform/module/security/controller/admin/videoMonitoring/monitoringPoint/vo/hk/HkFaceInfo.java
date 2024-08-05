package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk;

import lombok.Data;

/**
 * 海康的人脸信息对象
 * @author ZHH
 * @date 2023/7/26
 */

@Data
public class HkFaceInfo {

    /**
     * 人脸的名称
     */
    private String name;

    /**
     * 人脸的性别信息，
     * 1-男性，2-女性，UNKNOWN-未知
     */
    private String sex;

    /**
     * 人脸的证件类别，111-身份证，OTHER-其它证件
     */
    private String certificateType;

    /**
     * 人脸的证件号码
     */
    private String certificateNum;
}
