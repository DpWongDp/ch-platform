package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson;

import lombok.Data;

/**
 * @author ZHH
 * @date 2023/9/22
 */

@Data
public class FaceMatch {

    /**
     * 目标所属的人脸分组的唯一标识
     */
    private String faceGroupCode;

    /**
     * 目标所属的人脸分组的名称
     */
    private String faceGroupName;

    /**
     * 目标对应的人脸的唯一标识
     */
    private String faceInfoCode;

    /**
     * 目标对应的人脸的名称
     */
    private String faceInfoName;

    /**
     * 目标对应的人脸的性别
     */
    private String faceInfoSex;

    /**
     * 目标对应的人脸的证件号码
     */
    private String certificate;

    /**
     * 目标对应的人脸的证件类型
     * 111：身份证
     * officerID：军官证
     * 其余为其它证件
     */
    private String certificateType;

    /**
     * 目标人脸和抓拍人脸的相似度
     */
    private Double similarity;

    /**
     * 目标人脸的图片
     */
    private String facePicUrl;
}
