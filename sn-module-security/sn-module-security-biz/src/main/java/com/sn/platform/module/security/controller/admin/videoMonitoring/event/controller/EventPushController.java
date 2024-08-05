package com.sn.platform.module.security.controller.admin.videoMonitoring.event.controller;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.factory.EventPushFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.EventVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

/**
 * 事件推送
 * @author ZHH
 * @date 2023/7/28
 */


@Tag(name ="/视频监控/事件推送接口")
@Slf4j
@RequestMapping(value = "/security/openApi/security")
@RestController
public class EventPushController {

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;


    /**
     * 接收区域入侵告警事件
     *
     * @return
     */
    @Operation(summary ="接收区域入侵告警事件")
    @PostMapping("/intrusionEvent")
    public CommonResult intrusionEvent(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).intrusionEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收区域入侵告警事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }




    /**
     * 接收重点人员事件
     *
     * @return
     */
    /* @Operation(summary ="接收重点人员事件")
    @PostMapping("/keyPerson")
    public CommonResult keyPerson(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).keyPersonEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收重点人员事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }*/


     @Operation(summary ="接收重点人员事件")
    @RequestMapping("/keyPerson")
    public CommonResult keyPerson(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).keyPersonEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收重点人员事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }


    /**
     * 接收监控点离线告警事件
     *
     * @return
     */
     @Operation(summary ="接收监控点离线告警事件")
    @PostMapping("/monitoringPointOffline")
    public CommonResult monitoringPointOffline(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).monitoringPointOfflineEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收监控点离线告警事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }

    }


    /**
     * 接收监控点离线告警事件
     *
     * @return
     */
    @Operation(summary ="接收门禁事件")
    @PostMapping("/door")
    public CommonResult door(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).doorEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收监控点离线告警事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }

    }
    /**
     * 接收访客事件事件
     *
     * @return
     */
     @Operation(summary ="接收访客事件")
    @PostMapping("/visitor")
    public CommonResult visitor(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).visitorEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收访客事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }

    }
    /**
     * 接收停车场事件
     *
     * @return
     */
     @Operation(summary ="接收停车场事件")
    @PostMapping("/parking")
    public CommonResult parking(@RequestBody EventVO eventVo) {
        try {
            EventPushFactory.create(factoryCode).parkingEvent(eventVo);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("接收停车场事件异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }

    }

}
