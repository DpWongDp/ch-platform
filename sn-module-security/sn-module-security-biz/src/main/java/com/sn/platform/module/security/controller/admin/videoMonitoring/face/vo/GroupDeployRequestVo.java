package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 *
 * 人脸组布控请求vo
 * @author ZHH
 * @date 2023/9/26
 */


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupDeployRequestVo {


    /**
     * 识别计划名称,1~32个字符
     */
    private String name;

    /**
     * 人脸分组唯一标识的集合，非空
     */
    private String[] faceGroupIndexCodes;

    /**
     * 抓拍点通道唯一标识的集合，非空
     */
    private String[] cameraIndexCodes;

    /**
     * 识别资源唯一标识的集合
     */
    private String recognitionResourceIndexCodes;

    /**
     * 识别资源类型，SUPER_BRAIN 超脑，FACE_RECOGNITION_SERVER 脸谱，COMPARISON 深眸
     */
    private String recognitionResourceType;

    /**
     * 识别计划描述
     */
    private String description;

    /**
     * 识别计划的阈值，重点人员是指相似度超过该值时报警，范围[1, 100)
     */
    private Integer threshold;

    /**
     * 时间计划模板，不填默认全天候
     */
    private List<GroupDeployTimeBlock> timeBlockList;


}
