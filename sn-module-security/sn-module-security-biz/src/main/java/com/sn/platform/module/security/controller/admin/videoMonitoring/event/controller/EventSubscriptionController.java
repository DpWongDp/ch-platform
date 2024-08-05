package com.sn.platform.module.security.controller.admin.videoMonitoring.event.controller;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.factory.EventSubFactory;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

/**
 * 事件订阅controller
 *
 * @author ZHH
 * @date 2023/7/28
 */

@Tag(name ="/视频监控/事件订阅管理")
@Slf4j
@RequestMapping(value = "/security/videoMonitoring/security/eventSub")
@RestController
public class EventSubscriptionController {

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;

    /**
     * 按事件类型订阅事件
     * @param eventType 事件类型
     */
    @Operation(summary ="按事件类型订阅事件")
    @PostMapping("/eventSubscriptionByEventTypes")
    public CommonResult eventSubscriptionByEventTypes(@RequestParam("eventType") String eventType,
                                                      @RequestParam("callbackUrl") String callbackUrl) {
        try {
            //调用实现类里的方法
            EventSubFactory.create(factoryCode).eventSubByTypes(eventType, callbackUrl);
            return CommonResult.success("订阅成功");
        } catch (Exception e) {
            log.error("订阅失败",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }



    /**
     * 按事件类型取消订阅
     * @param eventType 事件类型
     */
    @Operation(summary ="按事件类型取消订阅")
    @PostMapping("/eventUnSubscriptionByEventTypes")
    public CommonResult eventUnSubscriptionByEventTypes(@RequestParam("eventType") String eventType) {
        try {
            //初始化工厂
            EventSubFactory.create(factoryCode).cancelSubByEventTypes(eventType);
            return CommonResult.success("取消订阅成功");
        } catch (Exception e) {
            log.error("取消订阅失败",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"取消订阅失败");
        }
    }



    /**
     * 查询事件订阅信息
     * @param eventType 事件类型
     */
    @Operation(summary ="查询事件订阅信息")
    @PostMapping("/findEventInfo")
    public CommonResult findEventInfo(String eventType) {
        try {
            return EventSubFactory.create(factoryCode).findEventSubInfo(eventType);
        } catch (Exception e) {
            log.error("查询事件订阅信息异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"查询事件订阅信息异常");
        }
    }



}
