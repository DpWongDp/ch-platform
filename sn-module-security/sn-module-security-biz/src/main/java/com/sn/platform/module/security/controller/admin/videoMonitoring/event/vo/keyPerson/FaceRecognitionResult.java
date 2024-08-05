package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson;

import lombok.Data;

import java.util.List;

/**
 * 识别到的目标信息
 * @author ZHH
 * @date 2023/9/22
 */

@Data
public class FaceRecognitionResult {

    /**
     * 抓拍信息
     */
    private Snap snap;

    /**
     * 识别到的目标信息
     */
    private List<FaceMatch> faceMatchList;
}
