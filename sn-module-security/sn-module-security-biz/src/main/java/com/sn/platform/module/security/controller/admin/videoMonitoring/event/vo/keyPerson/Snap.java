package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson;

import lombok.Data;

/**
 * 抓拍信息
 * @author ZHH
 * @date 2023/9/22
 */

@Data
public class Snap {

    /**
     * 年龄段:
     * UNKNOWN	未知
     * CHILD	少年
     * YOUNG	青年
     * MIDDLE	中年
     * OLD	老年
     * INFANT	婴幼儿
     * KID	儿童
     * TEENAGER	青少年
     * PRIME	壮年
     * MIDDLEAGED	中老年
     */
    private String ageGroup;

    /**
     * 性别
     * 1 男性
     * 2 女性
     * UNKNOWN 未知
     */
    private String gender;

    /**
     * 是否戴眼镜
     * YES	是
     * NO	否
     * UNKNOWN	未知
     */
    private String glass;

    /**
     * 背景图片URL
     */
    private String bkgUrl;

    /**
     * 人脸图片URI
     */
    private String faceUrl;

    /**
     * 抓拍图片的时间
     */
    private String faceTime;
}
