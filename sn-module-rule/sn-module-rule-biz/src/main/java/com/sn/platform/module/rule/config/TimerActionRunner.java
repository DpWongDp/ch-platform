package com.sn.platform.module.rule.config;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceControlRespMessageDTO;
import com.sn.platform.module.assets.api.device.dto.InputDTO;
import com.sn.platform.module.rule.controller.admin.sceneaction.bo.DeviceActionBO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.TimerTriggerBO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.TriggerBO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.job.DynamicTaskManager;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * <h1>动作执行器</h1>
 *
 * @author laona
 * @since 2025/2/12
 */
@Slf4j
public class TimerActionRunner implements Runnable {

    private final SceneDO sceneDO;
    private final SceneTriggerDO triggerDO;
    private final SceneActionService actionService;
    private final DeviceApi deviceApi;
    private final ExecutorService executor;
    private final DynamicTaskManager dynamicTaskManager;
    private final String cornExpr;

    public TimerActionRunner(SceneDO sceneDO,
                             SceneTriggerDO triggerDO,
                             SceneActionService actionService,
                             DeviceApi deviceApi,
                             DynamicTaskManager dynamicTaskManager,
                             String cornExpr) {
        this.sceneDO = sceneDO;
        this.triggerDO = triggerDO;
        this.actionService = actionService;
        this.deviceApi = deviceApi;
        this.dynamicTaskManager = dynamicTaskManager;
        this.cornExpr = cornExpr;
        this.executor = Executors.newFixedThreadPool(4);
    }

    @Override
    public void run() {
        TenantContextHolder.setIgnore(true);
        TriggerBO timerBO = BeanUtil.copyProperties(triggerDO, TriggerBO.class, "timer");
        JSONObject timerJsonObj = JSONUtil.parseObj(triggerDO.getTimer());
        TimerTriggerBO timerTriggerBO = BeanUtil.toBean(timerJsonObj, TimerTriggerBO.class);
        timerBO.setTimer(timerTriggerBO);
        // 触发器获取 cron
        dynamicTaskManager.addTask(sceneDO.getId(), () -> {
            // 消息 id 用作溯源
            String messageId = IdUtil.simpleUUID();
            // 处理 timerBO
            List<SceneActionDO> actionDOList = actionService.list(
                    Wrappers.<SceneActionDO>lambdaQuery()
                            .eq(SceneActionDO::getSceneId, sceneDO.getId())
                            .eq(SceneActionDO::getDeleted, 0)
            );
            actionDOList.forEach(actionDO -> {
                List<DeviceActionBO> deviceActionBOList = JSONUtil.toList(actionDO.getExecutors(), DeviceActionBO.class);
                // 是否并发
                Boolean isParallel = BooleanUtil.toBooleanObject(actionDO.getParallel().toString());
                if (isParallel) {
                    CompletableFuture<?>[] futures = new CompletableFuture[deviceActionBOList.size()];
                    for (int i = 0; i < deviceActionBOList.size(); i++) {
                        DeviceActionBO deviceActionBO = deviceActionBOList.get(i);
                        Map<String, Object> params = deviceActionBO.getMessage();
                        String thirdId = (String) params.get("thingId");
                        String functionId = (String) params.get("functionId");
                        JSONArray payload = (JSONArray) params.get("payload");
                        log.info("[TimerActionRunner] deviceActionBO:{}", payload);
                        // 参数不正确就没必要继续了
                        if (StrUtil.isBlank(thirdId) || StrUtil.isBlank(functionId)) {
                            log.error("[TimerActionRunner] parallel action({}) thirdId or functionId is null or empty, executors: [{}]",
                                    actionDO.getId(), actionDO.getExecutors());
                            return;
                        }
                        futures[i] = CompletableFuture.runAsync(() -> {
                            DeviceControlReqMessageDTO controlMessage =
                                    buildControlMessage(messageId, thirdId, functionId, payload);
                            CommonResult<DeviceControlRespMessageDTO> responseResult = deviceApi.deviceControlSync(thirdId, controlMessage);
                            if (responseResult.isSuccess()) {
                                log.info("[TimerActionRunner] 设备({})反控指令消息({})已经并行下发成功！！！functionId: [{}], params: [{}]",
                                        thirdId, messageId, functionId, JSONUtil.toJsonStr(params));
                            } else {
                                log.warn("[TimerActionRunner] 设备({})反控指令消息({})并行下发失败: [{}], params: [{}]",
                                        thirdId, messageId, responseResult.getMsg(), JSONUtil.toJsonStr(params));
                            }
                        }, executor);
                    }
                    // 等待所有任务完成
                    CompletableFuture.allOf(futures).join();
                } else {
                    deviceActionBOList.forEach(deviceActionBO -> {
                        Map<String, Object> params = deviceActionBO.getMessage();
                        String thirdId = (String) params.get("thingId");
                        String functionId = (String) params.get("functionId");
                        JSONArray payload = (JSONArray) params.get("payload");
                        log.info("[TimerActionRunner] deviceActionBO:{}", payload);
                        // 参数不正确就没必要继续了
                        if (StrUtil.isBlank(thirdId) || StrUtil.isBlank(functionId)) {
                            log.error("[TimerActionRunner] sync action({}) thirdId or functionId is null or empty, executors: [{}]",
                                    actionDO.getId(), actionDO.getExecutors());
                            return;
                        }
                        DeviceControlReqMessageDTO controlMessage = buildControlMessage(messageId, thirdId, functionId, payload);
                        CommonResult<DeviceControlRespMessageDTO> responseResult = deviceApi.deviceControlSync(thirdId, controlMessage);
                        if (responseResult.isSuccess()) {
                            log.info("[TimerActionRunner] 设备({})反控指令消息({})已经同步行下发成功！！！functionId: [{}], params: [{}]",
                                    thirdId, messageId, functionId, JSONUtil.toJsonStr(params));
                        } else {
                            log.warn("[TimerActionRunner] 设备({})反控指令消息({})同步下发失败: [{}], params: [{}]",
                                    thirdId, messageId, responseResult.getMsg(), JSONUtil.toJsonStr(params));
                        }
                    });
                }
            });
        }, cornExpr);
        TenantContextHolder.setIgnore(false);
    }

    private DeviceControlReqMessageDTO buildControlMessage(
            String msgId, String deviceId, String funcId, JSONArray jsonArray) {
        return DeviceControlReqMessageDTO.of()
                .setMessageId(msgId)
                .setThingId(deviceId)
                .setFunctionId(funcId)
                .setTimestamp(System.currentTimeMillis())
                .setPayload(convertToInputs(jsonArray));
    }

    // 可进一步抽取到DTO转换工具类
    private List<InputDTO<String, Object>> convertToInputs(JSONArray jsonArray) {
        return jsonArray.stream()
                .filter(json -> json instanceof JSONObject)
                .map(json -> {
                    InputDTO<String, Object> inputDTO = new InputDTO<>();
                    inputDTO.setName(((JSONObject) json).getStr("key"));
                    inputDTO.setValue(((JSONObject) json).get("value"));
                    return inputDTO;
                })
                .toList();
    }
}
