package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.Data;

/**
 * 海康 以图搜图请求vo
 * @author ZHH
 * @date 2023/9/19
 */
@Data
public class CaptureSearchRequestVo {

    private Integer pageNo;
    private Integer pageSize;

    /**
     * 用于搜图的图片的二进制数据经过Base64编码后的字符串，
     * 该参数与facePicUrl至少有一个存在，都存在时优先使用facePicBinaryData
     */
    private String facePicBinaryData;

    /**
     * 用于搜图的图片的URL，要求URL可以通过GET方式直接下载
     */
    private String facePicUrl;

    /**
     * 抓拍到人脸的抓拍机的唯一标识，若为空，则搜索全部的抓拍机
     */
    private String[] cameraIndexCodes;

    /**
     * 指定单个识别资源最大搜索张数，最大值为100，为空时，等价于100
     */
    private Integer searchNum;

    /**
     * 指定搜图的开始时间
     */
    private String startTime;

    /**
     * 指定搜图的结束时间
     */
    private String endTime;

    /**
     * 指定搜图的最小相似度，最小为1，最大为100
     */
    private Integer minSimilarity;

    /**
     * 指定搜图的最大相似度，最小为1，最大为100
     */
    private Integer maxSimilarity;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 指定查询的年龄段，
     * UNKNOWN-未知，
     * INFANT-婴幼儿，
     * KID-儿童，
     * CHILD-少年，
     * TEENAGER-青少年，
     * YOUNG-青年，
     * PRIME-壮年，
     * MIDDLE-中年，
     * MIDDLEAGED-中老年，
     * OLD-老年
     */
    private String ageGroup;

    /**
     * 性别 male-男性，female-女性，UNKNOWN-未知
     */
    private String sex;

    /**
     * 是否戴眼镜，YES-是，
     * NO-否，UNKNOWN-未知
     */
    private String withGlass;

    /**
     * 是否微笑，YES-是，
     * NO-否，UNKNOWN-未知
     */
    private String smile;

    /**
     * 是否是少数民族，YES-是，
     * NO-否，UNKNOWN-未知
     */
    private String isEthnic;
}
