package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 人员轨迹
 * @author ZHH
 * @date 2023/10/18
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrackVo {

    /**
     * type为室外时为 设备编码
     * type为室内时为 楼栋编码
     */
    private String code;

    /**
     * 事件时间
     */
    private String eventTime;

    /**
     * 通行位置
     */
    private String location;

    /**
     * 类型：室内 室外
     */
    private String type;

    /**
     * 抓拍的人脸图片
     */
    private String photoUrl;

    /**
     * 轨迹记录
     */
    private List<CaptureSearchData> result;
}
