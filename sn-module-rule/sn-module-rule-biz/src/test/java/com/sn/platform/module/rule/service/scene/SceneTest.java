package com.sn.platform.module.rule.service.scene;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.dal.domain.scene.action.DeviceAction;
import com.sn.platform.module.rule.dal.domain.scene.trigger.DeviceTrigger;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
import com.sn.platform.module.rule.service.scenetrigger.SceneTriggerService;
import com.yomahub.liteflow.util.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * <h1>场景联动测试类</h1>
 * try to red green test.
 *
 * @author laona
 * @since 2025/1/16
 */
@Slf4j
@SpringBootTest
public class SceneTest {

    @Autowired
    private SceneService sceneService;
    @Autowired
    private SceneTriggerService triggerService;
    @Autowired
    private SceneActionService actionService;

    @BeforeEach
    public void init() {
        final Long testerId = 1873561899075334146L;
        final Long testerTenantId = 1873561897519247362L;
        TenantContextHolder.setTenantId(testerTenantId);
        LoginUser loginUser = new LoginUser();
        loginUser.setTenantId(testerTenantId);
        loginUser.setId(testerId);
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
    }

    @Test
    void test_deviceActionFormat() {
        String actionJson = """
                {
                    "actionId": "test-action-id",
                    "productId": "test-product-id",
                    "message": {
                        "functionId": "test-function-id",
                        "thingId": "test-third-id",
                        "payload": [
                            {
                                "key": "streamType",
                                "value": 1
                            },
                            {
                                "key": "protocol",
                                "value": "rtsp"
                            }
                        ]
                    }
                }
                """;

        DeviceAction deviceAction = JSONUtil.toBean(actionJson, DeviceAction.class);
        log.info("deviceAction: {}", JSONUtil.toJsonStr(deviceAction));
    }

    @Test
    void test_convertToOptions() {
        String options;

        // 初始化
        {
            options = """
                        {
                            "selector": "fixed",
                            "selectorValues": [
                                {
                                    "type": "and",
                                    "deviceId": "test-device-id",
                                    "termType": "eq",
                                    "key": "test-model-code-1",
                                    "name": "test-model-name-1",
                                    "value": "100"
                                },
                                {
                                    "type": "and",
                                    "deviceId": "test-device-id2",
                                    "termType": "eq",
                                    "key": "test-model-code-1",
                                    "name": "test-model-name-2",
                                    "value": "20"
                                }
                            ],
                            "productId": "test-product-id",
                            "options": {
                                "properties": [
                                    {
                                        "key": "test-device-id.test-model-code-1",
                                        "value": "test-model-name-1"
                                    },
                                    {
                                        "key": "test-device-id2.test-model-code-1",
                                        "value": "test-model-name-2"
                                    }
                                ]
                            }
                        }
                    """;
        }

        DeviceTrigger deviceTrigger = JSONUtil.toBean(options, DeviceTrigger.class);
        log.info("deviceTrigger: {}", JsonUtil.toJsonString(deviceTrigger));
    }

    @Test
    void test_createSceneDO() {
        SceneSaveReqVO createReqVO = new SceneSaveReqVO();
        createReqVO.setName("test-scene");
        createReqVO.setType("device");
        createReqVO.setProductId("test-product-id");
        createReqVO.setTypeName("设备触发");
        createReqVO.setEnabled(1);
        createReqVO.setRemarks("for test");
        String scene = sceneService.createScene(createReqVO);
        assertNotNull(scene);

        SceneDO getByDb = sceneService.getScene(scene);
        assertNotNull(getByDb);

        sceneService.deleteScene(scene);
    }


    @Test
    void test_createSceneDO_withDetail() {
        SceneSaveReqVO createReqVO = new SceneSaveReqVO();
        createReqVO.setName("test-scene-name");
        createReqVO.setType("device");
        createReqVO.setProductId("test-product-id");
        createReqVO.setTypeName("设备触发");
        createReqVO.setEnabled(1);
        createReqVO.setRemarks("for test");
        String id = sceneService.createScene(createReqVO);
        assertNotNull(id);

        // trigger
        SceneTriggerSaveReqVO triggerSaveReqVO = new SceneTriggerSaveReqVO();
        triggerSaveReqVO.setSceneId(id);
        triggerSaveReqVO.setType("device");
        triggerSaveReqVO.setName("设备触发");
        String deviceTrigger;

        {
            deviceTrigger = """
                    {
                        "selector": "fixed",
                        "selectorValues": [
                            {
                                "type": "and",
                                "deviceId": "test-device-id",
                                "termType": "eq",
                                "key": "test-model-code-1",
                                "name": "test-model-name-1",
                                "value": "100"
                            },
                            {
                                "type": "and",
                                "deviceId": "test-device-id2",
                                "termType": "eq",
                                "key": "test-model-code-1",
                                "name": "test-model-name-2",
                                "value": "20"
                            }
                        ],
                        "productId": "test-product-id",
                        "options": {
                            "properties": [
                                {
                                    "key": "test-device-id.test-model-code-1",
                                    "value": "test-model-name-1"
                                },
                                {
                                    "key": "test-device-id2.test-model-code-1",
                                    "value": "test-model-name-2"
                                }
                            ]
                        }
                    }
                    """;
        }

        triggerSaveReqVO.setDevice(deviceTrigger);
        triggerSaveReqVO.setRemarks("for test");
        String triggerId = triggerService.createSceneTrigger(triggerSaveReqVO);
        assertNotNull(triggerId);

        // action
        SceneActionSaveReqVO actionSaveReqVO = new SceneActionSaveReqVO();
        actionSaveReqVO.setSceneId(id);
        actionSaveReqVO.setTriggerId(triggerId);
        actionSaveReqVO.setParallel(0);
        actionSaveReqVO.setExecutor("device");
        String deviceAction;

        {
            deviceAction = """
                    {
                        "actionId": "test-action-id",
                        "productId": "test-product-id",
                        "message": {
                            "functionId": "test-function-id",
                            "thingId": "test-third-id",
                            "payload": [
                                {
                                    "key": "streamType",
                                    "value": 1
                                },
                                {
                                    "key": "protocol",
                                    "value": "rtsp"
                                }
                            ]
                        }
                    }
                    """;
        }

        actionSaveReqVO.setDevice(deviceAction);
        actionSaveReqVO.setRemarks("for test");
        String actionId = actionService.createSceneAction(actionSaveReqVO);
        assertNotNull(actionId);

        SceneDO sceneDO = sceneService.getScene(id);
        assertNotNull(sceneDO);

        String sceneId = sceneDO.getId();
        SceneTriggerDO triggerDO = triggerService.getSceneTriggerBySceneId(sceneId);
        assertNotNull(triggerDO, () -> {
            sceneService.deleteScene(sceneId);
            return "trigger 不存在，已删除记录";
        });

        SceneActionDO actionDO = actionService.getSceneActionBySceneId(sceneId);
        assertNotNull(actionDO, () -> {
            sceneService.deleteScene(sceneId);
            triggerService.deleteSceneTrigger(triggerId);
            return "action 不存在，已删除记录";
        });

        // 清空测试数据
        // sceneService.deleteScene(sceneId);
        // triggerService.deleteSceneTrigger(triggerId);
        // actionService.deleteSceneAction(actionId);
    }

}
