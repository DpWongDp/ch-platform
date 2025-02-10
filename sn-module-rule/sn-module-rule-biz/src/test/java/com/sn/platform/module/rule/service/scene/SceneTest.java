package com.sn.platform.module.rule.service.scene;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.rule.controller.admin.scene.bo.SceneBO;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.bo.ActionBO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionPageReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.TriggerBO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerPageReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.dal.domain.scene.action.DeviceAction;
import com.sn.platform.module.rule.dal.domain.scene.trigger.DeviceTrigger;
import com.sn.platform.module.rule.mq.consumer.RealtimeMessageOnSceneConsumer;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
import com.sn.platform.module.rule.service.scenetrigger.SceneTriggerService;
import com.yomahub.liteflow.util.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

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

    @Autowired
    private RealtimeMessageOnSceneConsumer realtimeMessageOnSceneConsumer;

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
    public void test_realScene() {
        String messageBody = """
                    {
                                "messageId": "122223",
                                "thingId": "FJ_13D_1F_ZNZM_KGK58_ZM_6",
                                "messageType": "rule_engine",
                                "payload": {
                                    "LD": "true"
                                },
                                "timestamp": 1737008544696,
                                "tenantId": 1873561897519247362
                            }
                    """;
        List<SceneDO> list = sceneService.list();

    }

    @Test
    void test_selectList() {
        List<SceneDO> sceneDOList = sceneService.getBaseMapper().selectList(Wrappers.emptyWrapper());
        assertNotNull(sceneDOList);
        log.info("allSceneList: {}", JSONUtil.toJsonStr(sceneDOList));
        sceneDOList.forEach(sceneDO -> {
            SceneTriggerPageReqVO pageReqVO = new SceneTriggerPageReqVO();
            pageReqVO.setSceneId(sceneDO.getId());
            List<SceneTriggerDO> allSceneTriggerList = triggerService.getAllSceneTriggerList(pageReqVO);
            log.info("allSceneTriggerList: {}", JSONUtil.toJsonStr(allSceneTriggerList));

            SceneActionPageReqVO pageReqVO1 = new SceneActionPageReqVO();
            pageReqVO1.setSceneId(sceneDO.getId());
            List<SceneActionDO> allSceneActionList = actionService.getAllSceneActionList(pageReqVO1);
            log.info("allSceneActionList: {}", JSONUtil.toJsonStr(allSceneActionList));
        });
    }

    @Test
    void test_format() {
        String json;

        {
            json = """
                    {
                        "id": "1879858315142090753",
                        "name": "test-scene-name",
                        "type": "device",
                        "typeName": "设备触发",
                        "remarks": "for test",
                        "enabled": 1,
                        "createTime": 1737028123000,
                        "trigger": {
                            "sceneId": "1879858315142090753",
                            "type": "device",
                            "name": "设备触发",
                            "productId": "test-product-id",
                            "shakeLimit": "100",
                            "device": {
                                "productId": "test-product-id",
                                "selector": "任意设备:fixed, 当前产品: all(options.devices无须传值)",
                                "selectorValues": [
                                    {
                                        "type": "and",
                                        "termType": "nbtw",
                                        "key": "test-model-key-1",
                                        "name": "test-温度",
                                        "value": "20,30"
                                    },
                                    {
                                        "type": "and",
                                        "termType": "eq",
                                        "key": "test-model-key-2",
                                        "name": "test-状态",
                                        "value": "2"
                                    }
                                ],
                                "options": {
                                    "properties": [
                                        {
                                            "code": "test-model-code-1",
                                            "name": "test-model-code-1",
                                            "type": "test-数据类型-1"
                                        },
                                        {
                                            "code": "test-model-code-2",
                                            "name": "test-model-code-2",
                                            "type": "test-数据类型-2"
                                        }
                                    ],
                                    "devices": [
                                        {
                                            "deviceId": "test-device-id-1",
                                            "thingId": "test-third-id-1",
                                            "deviceName": "test-名称-1"
                                        },
                                        {
                                            "deviceId": "test-device-id-2",
                                            "thingId": "test-third-id-2",
                                            "deviceName": "test-名称-2"
                                        }
                                    ]
                                }
                            }
                        },
                        "action": {
                            "id": "1879858315641212930",
                            "sceneId": "1879858315142090753",
                            "triggerId": "1879858315565715458",
                            "parallel": 0,
                            "executors": [
                                {
                                    "executor": "device",
                                    "productId": "test-product-id",
                                    "message": {
                                        "functionId": "test-function-id",
                                        "payload": [
                                            {
                                                "key": "status",
                                                "value": "2"
                                            }
                                        ],
                                        "thingId": "test-third-id"
                                    }
                                },
                                {
                                    "executor": "device",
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
                            ]
                        }
                    }
                    """;
        }

        SceneBO sceneBO = JSONUtil.toBean(json, SceneBO.class);
        log.info(JSONUtil.toJsonStr(sceneBO));
        SceneDO sceneDO = BeanUtil.copyProperties(sceneBO, SceneDO.class);
        sceneService.getBaseMapper().insert(sceneDO);
        assertNotNull(sceneDO.getId());

        TriggerBO triggerBO = sceneBO.getTrigger();
        SceneTriggerDO triggerDO = BeanUtil.copyProperties(triggerBO, SceneTriggerDO.class);
        triggerDO.setSceneId(sceneDO.getId());
        triggerDO.setDevice(JSONUtil.toJsonStr(triggerBO.getDevice()));
        triggerService.getBaseMapper().insert(triggerDO);
        assertNotNull(triggerDO.getId());

        ActionBO actionBO = sceneBO.getAction();
        SceneActionDO actionDO = BeanUtil.copyProperties(actionBO, SceneActionDO.class);
        actionDO.setSceneId(sceneDO.getId());
        actionDO.setTriggerId(triggerDO.getId());
        actionDO.setExecutors(JSONUtil.toJsonStr(actionBO.getExecutors()));
        actionDO.setOptions(JSONUtil.toJsonStr(actionBO.getOptions()));
        actionService.getBaseMapper().insert(actionDO);
        assertNotNull(actionDO.getId());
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
        // createReqVO.setProductId("test-product-id");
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
        // createReqVO.setProductId("test-product-id");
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
                            "devices": [
                                {
                                    "id": "test-device-id",
                                    "name": "test-model-name-1"
                                },
                                {
                                    "id": "test-device-id2",
                                    "name": "test-model-name-2"
                                }
                            ],
                            "properties": [
                                {
                                    "key": "test-model-code-1",
                                    "value": "test-model-name-1"
                                },
                                {
                                    "key": "test-model-code-2",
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
        // actionSaveReqVO.setExecutor("device");
        String deviceAction;

        {
            deviceAction = """
                    [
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
                    ]
                    """;
        }

        // actionSaveReqVO.setDevice(deviceAction);
        actionSaveReqVO.setRemarks("for test");
        String actionId = actionService.createSceneAction(actionSaveReqVO);
        assertNotNull(actionId);

        SceneDO sceneDO = sceneService.getScene(id);
        assertNotNull(sceneDO);

        String sceneId = sceneDO.getId();
        // SceneTriggerDO triggerDO = triggerService.getSceneTriggerBySceneId(sceneId);
        // assertNotNull(triggerDO, () -> {
        //     sceneService.deleteScene(sceneId);
        //     return "trigger 不存在，已删除记录";
        // });

        // SceneActionDO actionDO = actionService.getSceneActionBySceneId(sceneId);
        // assertNotNull(actionDO, () -> {
        //     sceneService.deleteScene(sceneId);
        //     triggerService.deleteSceneTrigger(triggerId);
        //     return "action 不存在，已删除记录";
        // });

        // 清空测试数据
        // sceneService.deleteScene(sceneId);
        // triggerService.deleteSceneTrigger(triggerId);
        // actionService.deleteSceneAction(actionId);
    }

    // @Test
    // void test_selectSceneDOBySceneId() {
    //     String sceneId = "1880143791409205250";
    //     SceneDO scene = sceneService.getScene(sceneId);
    //     SceneRespVO sceneRespVO = BeanUtils.toBean(scene, SceneRespVO.class);
    //
    //     SceneTriggerDO sceneTriggerDO = triggerService.getSceneTriggerBySceneId(sceneId);
    //     SceneTriggerRespVO triggerRespVO = BeanUtils.toBean(sceneTriggerDO, SceneTriggerRespVO.class);
    //
    //     SceneActionDO sceneActionDO = actionService.getSceneActionBySceneId(sceneId);
    //     SceneActionRespVO actionRespVO = BeanUtils.toBean(sceneActionDO, SceneActionRespVO.class);
    //
    //     sceneRespVO.setActionRespVO(actionRespVO);
    //     sceneRespVO.setTriggerRespVO(triggerRespVO);
    //
    //     log.info("sceneRespVO:{}", JSONUtil.toJsonStr(sceneRespVO));
    // }
}
