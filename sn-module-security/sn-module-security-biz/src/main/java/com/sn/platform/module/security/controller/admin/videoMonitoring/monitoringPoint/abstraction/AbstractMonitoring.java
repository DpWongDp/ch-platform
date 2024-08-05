package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.abstraction;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.service.MonitoringPointService;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PlaybackRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PointStatusRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PreviewRequestVo;

/**
 * 视频抽象方法
 * @author ZHH
 * @date 2023/8/25
 */
public abstract class AbstractMonitoring implements MonitoringPointService {

    @Override
    public Object getPreviewUrl(PreviewRequestVo requestVo) {
        return null;
    }

    @Override
    public CommonResult getPlaybackUrl(PlaybackRequestVo requestVo) {
        return null;
    }

    @Override
    public CommonResult getVideoData(PlaybackRequestVo requestVo) throws Exception {
        return null;
    }

    @Override
    public void getPointStatus() {
    }

    @Override
    public void getPointStatusByParam(PointStatusRequestVo requestVo) {

    }

    @Override
    public CommonResult getPlaybackUrlParam(PlaybackRequestVo requestVo) {
        return null;
    }
}
