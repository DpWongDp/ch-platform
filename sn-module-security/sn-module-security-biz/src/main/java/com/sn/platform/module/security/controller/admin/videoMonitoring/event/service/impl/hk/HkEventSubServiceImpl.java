package com.sn.platform.module.security.controller.admin.videoMonitoring.event.service.impl.hk;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.api.hk.HkBaseApi;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.factory.EventSubFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.service.EventSubscriptionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 事件订阅服务实现类
 *
 * @author ZHH
 * @date 2023/8/1
 */

@Slf4j
@Service
public class HkEventSubServiceImpl extends HkBaseApi implements EventSubscriptionService {

//    @Autowired
//    private SecurityFeign securityFeign;

    @Autowired
    private RestTemplate restTemplate;


    private final static String CODE = "HK";

    @PostConstruct
    private void init() {
        //注册类型
        EventSubFactory.register(CODE, this);
    }

    @Override
    public void eventSubByTypes(String eventType, String callbackUrl) throws Exception {
        try {
//            //通过事件类型编码查询参数表，入库处理
//            EventParam param = securityFeign.findParamByValue(eventType).getData();
//            EventSubscription eventSubscription = new EventSubscription();
//            //事件名称(参数的标签)
//            eventSubscription.setEventName(param.getLabel());
//            //事件类型(参数类型的名称)
//            eventSubscription.setEventType(param.getEventParamType());
//            //事件编码(事件类型编码)
//            eventSubscription.setEventCode(eventType);
//            //回调地址
//            eventSubscription.setCallbackUrl(callbackUrl);
//            CommonResult resultBean = securityFeign.insertEventSubscription(eventSubscription);
//            if (resultBean.getCode() != 200) {
//                throw exception(resultBean.getMessage());
//            }
            //调用海康接口进行事件订阅
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>();
            List<Integer> list = new ArrayList<>();
            list.add(Integer.parseInt(eventType));
            //事件类型
            hashMap.put("eventTypes", list);
            //回调地址
            hashMap.put("eventDest", callbackUrl);
            //调用
            String response = postJsonRequest("/api/eventService/v1/eventSubscriptionByEventTypes", hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用海康订阅接口失败");
            }
        } catch (Exception e) {
            log.error("订阅失败",e);
            throw exception("订阅接口失败");
        }
    }


    @Override
    public void cancelSubByEventTypes(String eventType) throws Exception {
        try {
//            securityFeign.cancelSub(eventType);
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>();
            List<Integer> list = new ArrayList<>();
            list.add(Integer.parseInt(eventType));
            //事件类型
            hashMap.put("eventTypes", list);
            //调用
            String response = postJsonRequest("/api/eventService/v1/eventUnSubscriptionByEventTypes", hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("取消订阅失败");
            }
        } catch (Exception e) {
            log.error("取消订阅失败",e);
            throw exception("取消订阅失败");
        }
    }


    @Override
    public CommonResult findEventSubInfo(String eventType) {
        String response = postJsonRequest("/api/eventService/v1/eventSubscriptionView", null);
        JSONObject jsonObject = JSONObject.parseObject(response);
        if (!"0".equals(jsonObject.get("code"))) {
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"查询订阅信息失败");
        }
        return CommonResult.success(jsonObject.get("data"));
    }
}
