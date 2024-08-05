package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.service;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PlaybackRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PointStatusRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PreviewRequestVo;

/**
 * @author ZHH
 * @date 2023/7/29
 */

public interface MonitoringPointService {


    /**
     * 获取监控点预览取流URL
     * @param requestVo 請求vo
     * @return
     */
    Object getPreviewUrl(PreviewRequestVo requestVo);



    /**
     * 获取监控点回放取流URL
     * @param requestVo
     * @return
     */
    CommonResult getPlaybackUrl(PlaybackRequestVo requestVo);


    /**
     * 获取录像信息
     * @param requestVo
     * @return
     * @throws  Exception
     */
    CommonResult getVideoData(PlaybackRequestVo requestVo) throws Exception;


    /**
     * 获取所有监控点在线状态
     *
     */
    void getPointStatus();

    /**
     * 获取监控点在线状态
     * @param requestVo
     */
    void getPointStatusByParam(PointStatusRequestVo requestVo);

    /**
     * 获取监控点预览取流URL
     * @return
     */
    Object getPreviewUrlConfig();

    /**
     * 获取监控点回放取流URL
     * @param requestVo
     * @return
     */
    CommonResult getPlaybackUrlParam(PlaybackRequestVo requestVo);
}
