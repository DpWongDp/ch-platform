package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.controller;


import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.factory.MonitoringPointFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PlaybackRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PointStatusRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PreviewRequestVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.security.PermitAll;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;


/**
 * 监控点管理
 * @author ZHH
 * @date 2023/7/28
 */

@Tag(name = "/海康视频监控/监控点管理")
@Slf4j
@RequestMapping(value = "/security/videoMonitoring/monitoringPoint")
@RestController
public class MonitoringPointController {

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;


    /**
     * 获取监控点预览取流URL
     * @param requestVo 请求vo
     */
    @Operation(summary ="获取监控点预览取流URL")
    @PostMapping("/getPreviewUrl")
    @PermitAll
    public Object getPreviewUrl(@RequestBody PreviewRequestVo requestVo) {
        try {
            return MonitoringPointFactory.create(factoryCode).getPreviewUrl(requestVo);
        } catch (Exception e) {
            log.error(e.getMessage());
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取监控点预览取流URL失败");
        }
    }


    /**
     * 获取监控点回放取流URL
     * @param requestVo
     */
    @Operation(summary = "获取监控点回放取流URL")
    @PostMapping("/getPlaybackUrl")
    public CommonResult<Boolean> getPlaybackUrl(@RequestBody PlaybackRequestVo requestVo) {
        return MonitoringPointFactory.create(factoryCode).getPlaybackUrl(requestVo);
    }



    /**
     * 查询录像信息
     * @param requestVo
     */
     @Operation(summary ="查询录像信息")
    @PostMapping("/getVideoData")
    public CommonResult<Boolean> getVideoData(@RequestBody PlaybackRequestVo requestVo) {
        try {
            return MonitoringPointFactory.create(factoryCode).getVideoData(requestVo);
        } catch (Exception e) {
            log.error(e.getMessage());
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"查询录像信息失败");
        }
    }



    /**
     * 获取所有监控点在线状态
     */
     @Operation(summary ="获取所有监控点在线状态")
    @PostMapping("/getAllMonitoringPointStatus")
    public CommonResult<Boolean> getAllMonitoringPointStatus() {
        try {
            MonitoringPointFactory.create(factoryCode).getPointStatus();
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error(e.getMessage());
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取所有监控点在线状态失败");
        }
    }


    /**
     * 获取监控点在线状态-带参
     */
     @Operation(summary ="获取监控点在线状态")
    @PostMapping("/getPointStatusByParam")
    public CommonResult<Boolean> getPointStatusByParam(PointStatusRequestVo requestVo) {
        try {
            MonitoringPointFactory.create(factoryCode).getPointStatusByParam(requestVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error(e.getMessage());
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取所有监控点在线状态失败");
        }
    }

    /**
     * 获取监控点预览取流URL
     */
    @Operation(summary ="获取监控点预览取流URL")
    @PostMapping("/getPreviewUrlConfig")
    @PermitAll
    public Object getPreviewUrlConfig() {
        try {
            return MonitoringPointFactory.create(factoryCode).getPreviewUrlConfig();
        } catch (Exception e) {
            log.error(e.getMessage());
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取监控点预览取流URL失败");
        }
    }

    /**
     * 获取监控点回放取流URL（参数）
     * @param requestVo
     */
    @Operation(summary = "获取监控点回放取流URL（参数）")
    @PostMapping("/getPlaybackUrlParam")
    public CommonResult<Boolean> getPlaybackUrlParam(@RequestBody PlaybackRequestVo requestVo) {
        return MonitoringPointFactory.create(factoryCode).getPlaybackUrlParam(requestVo);
    }
}
