package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk;

import lombok.Data;

/**
 *
 * 海康人脸图片对象
 * @author ZHH
 * @date 2023/7/26
 */

@Data
public class HkFacePic {

    /**
     * 人脸图片的URL
     */
    private String faceUrl;

    /**
     * 人脸图片的二进制数据经过Base64编码后的字符串，和faceUrl不能同时为空
     */
    private String faceBinaryData;

}
