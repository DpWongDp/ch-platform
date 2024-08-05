package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.Data;

/**
 * @author ZHH
 * @date 2023/10/10
 */

@Data
public class CaptureSearchData {


    /**
     * 平台设备编码
     */
    private String deviceCode;

    /**
     * 平台设备位置
     */
    private String location;

    /**
     * 抓拍到人脸的通道的唯一标识
     */
    private String cameraIndexCode;
    /**
     * 抓拍到人脸的绝对时标，遵守ISO8601标准
     */
    private String captureTime;
    /**
     * 抓拍到的人脸的性别
     * 1-男性，2-女性，UNKNOWN-未知
     */
    private String sex;
    /**
     * 抓拍到的人脸年龄段
     */
    private String ageGroup;
    /**
     * 抓拍到的人脸是否戴眼镜
     */
    private String withGlass;
    /**
     * 抓拍到的人脸和上传人脸的相似度
     */
    private String similarity;
    /**
     * 抓拍到的人脸的背景图片
     */
    private String bkgPicUrl;
    /**
     * 抓拍到的人脸的人脸图片，注：若是超脑抓拍图，facePicUrl与bkgPicUrl相同，都是背景图片，需要使用rect坐标字段进行人脸抠图
     */
    private String facePicUrl;
    /**
     * 超脑抓拍图的坐标，rect里面四个数字，依次是height，width，x，y。可用于人脸抠图。
     */
    private String rect;



}
