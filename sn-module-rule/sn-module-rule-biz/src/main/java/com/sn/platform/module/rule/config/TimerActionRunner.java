package com.sn.platform.module.rule.config;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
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

import java.util.Collections;
import java.util.LinkedList;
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
                        futures[i] = CompletableFuture.runAsync(() -> {
                            DeviceControlReqMessageDTO controlMessage = convertToControlMessage(messageId, thirdId, functionId, params);
                            deviceApi.deviceControlSync(thirdId, controlMessage);
                        }, executor);
                    }
                    // 等待所有任务完成
                    CompletableFuture.allOf(futures).join();
                    log.info("[TaskInitializer] 规则匹配成功，已经进行设备反控");
                } else {
                    deviceActionBOList.forEach(deviceActionBO -> {
                        Map<String, Object> params = deviceActionBO.getMessage();
                        String thirdId = (String) params.get("thingId");
                        String functionId = (String) params.get("functionId");
                        DeviceControlReqMessageDTO controlMessage = convertToControlMessage(messageId, thirdId, functionId, params);
                        deviceApi.deviceControlSync(thirdId, controlMessage);
                    });
                    log.info("[TaskInitializer] 规则匹配成功，已经进行设备反控");
                }
            });
        }, cornExpr);
    }


    private DeviceControlReqMessageDTO convertToControlMessage(
            String messageId, String thirdId, String functionId, Map<String, Object> params) {
        DeviceControlReqMessageDTO controlMessage = DeviceControlReqMessageDTO.of();
        controlMessage.setMessageId(messageId);
        controlMessage.setThingId(thirdId);
        controlMessage.setFunctionId(functionId);
        controlMessage.setTimestamp(System.currentTimeMillis());
        List<InputDTO<String, Object>> inputDTOS = new LinkedList<>();
        params.forEach((key, value) -> {
            InputDTO<String, Object> inputDTO = new InputDTO<>();
            inputDTO.setName(key);
            inputDTO.setValue(value);
            inputDTOS.add(inputDTO);
        });
        controlMessage.setPayload(inputDTOS);
        return controlMessage;
    }

    private void processAction(String messageId, SceneActionDO action) {
        List<Map<String, Object>> deviceActions = parseActions(action.getExecutors());
        boolean isParallel = BooleanUtil.toBoolean(String.valueOf(action.getParallel()));

        if (isParallel) {
            CompletableFuture<?>[] futures = deviceActions.stream()
                    .map(params -> CompletableFuture.runAsync(
                            () -> executeSingleAction(messageId, params), executor)
                    ).toArray(CompletableFuture[]::new);
            CompletableFuture.allOf(futures).join();
        } else {
            deviceActions.forEach(params -> executeSingleAction(messageId, params));
        }
    }

    private List<Map<String, Object>> parseActions(String executors) {
        // 防御性检查
        if (StrUtil.isBlank(executors) || !JSONUtil.isTypeJSONArray(executors)) {
            return Collections.emptyList();
        }

        try {
            return JSONUtil.toBean(
                    executors,
                    new TypeReference<List<Map<String, Object>>>() {
                    },
                    true
            );
        } catch (Exception e) {
            log.error("解析Action参数失败: {}", executors, e);
            return Collections.emptyList();
        }
    }

    private void executeSingleAction(String messageId, Map<String, Object> params) {
        try {
            String thirdId = (String) params.get("thingId");
            String functionId = (String) params.get("functionId");
            DeviceControlReqMessageDTO message = buildControlMessage(
                    messageId, thirdId, functionId, params);

            deviceApi.deviceControlSync(thirdId, message);
            log.debug("设备控制完成: {}", thirdId);
        } catch (Exception e) {
            log.error("设备控制异常", e);
            throw new RuntimeException(e);
        }
    }

    private DeviceControlReqMessageDTO buildControlMessage(
            String msgId, String deviceId, String funcId, Map<String, Object> params) {
        return DeviceControlReqMessageDTO.of()
                .setMessageId(msgId)
                .setThingId(deviceId)
                .setFunctionId(funcId)
                .setTimestamp(System.currentTimeMillis())
                .setPayload(convertToInputs(params));
    }

    // 可进一步抽取到DTO转换工具类
    private List<InputDTO<String, Object>> convertToInputs(Map<String, Object> params) {
        return params.entrySet().stream()
                .map(e -> new InputDTO<String, Object>()
                        .setName(e.getKey())
                        .setValue(e.getValue())
                )
                .toList();
    }
}
