package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson;

import lombok.Data;

import java.util.List;

/**
 * 重点人员事件data
 * @author ZHH
 * @date 2023/9/22
 */

@Data
public class KeyPersonData {

    /**
     * 源事件的唯一标识，即转自的人脸比对事件的唯一标识
     */
    private String srcEventId;

    /**
     * 识别到的目标信息
     */
    private FaceRecognitionResult faceRecognitionResult;

    /**
     * 触发重点人员识别事件的报警的抓拍点的信息
     */
    private List<ResInfo> resInfoList;
}
