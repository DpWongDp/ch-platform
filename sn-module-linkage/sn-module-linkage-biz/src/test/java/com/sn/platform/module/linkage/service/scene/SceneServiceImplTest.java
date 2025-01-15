package com.sn.platform.module.linkage.service.scene;

import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.linkage.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.linkage.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.linkage.dal.mysql.scene.SceneMapper;
import com.sn.platform.module.linkage.enums.scene.SceneTriggerTypeEnum;
import com.sn.platform.module.linkage.enums.scene.TriggerEnum;
import com.sn.platform.module.linkage.service.scene.triggers.*;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.linkage.enums.ErrorCodeConstants.SCENE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link SceneServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(SceneServiceImpl.class)
public class SceneServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SceneServiceImpl sceneService;

    @Resource
    private SceneMapper sceneMapper;

    @Test
    void test_Trigger() {
        Trigger trigger1 = new Trigger();
        trigger1.setType(TimerTriggerProvider.PROVIDER);
        TimerTrigger timerTrigger = new TimerTrigger();
        timerTrigger.setTrigger(TriggerEnum.cron);
        timerTrigger.setCron("0 * * * * ?");
        trigger1.setTimer(timerTrigger);

        Trigger trigger2 = new Trigger();
        trigger2.setType(DeviceTriggerProvider.PROVIDER);
        DeviceTrigger deviceTrigger = new DeviceTrigger();
        deviceTrigger.setProductId("test-product-id");
        deviceTrigger.setSelector("fixed");
        trigger2.setDevice(deviceTrigger);

    }

    SceneSaveReqVO createSceneReqVO() {
        // Trigger trigger = new Trigger();
        // trigger.setType(TimerTriggerProvider.PROVIDER);
        // TimerTrigger timerTrigger=new TimerTrigger();
        // timerTrigger.setCron("0 * * * * ?");
        // // timerTrigger.setTrigger(TimerSpec.Trigger.cron);
        // trigger.setTimer(timerTrigger);

        SceneSaveReqVO reqVO = new SceneSaveReqVO();
        reqVO.setName("test");
        reqVO.setId(IdUtil.fastSimpleUUID());
        reqVO.setTriggerType(SceneTriggerTypeEnum.device.getText());
        reqVO.setTrigger(
                // 触发器
                """
                                {
                                    "type": "device",
                                    "device": {
                                        "source": "fixed",
                                        "selector": "all",
                                        "selectorValues": [],
                                        "productId": "产品ID",
                                        "operation": {
                                            "operator": "reportProperty"
                                        }
                                    },
                                    "typeName": "设备触发"
                                }
                        """
        );
        return reqVO;
    }

    @Test
    public void testCreateScene_success() {
        // 准备参数
        SceneSaveReqVO createReqVO = randomPojo(SceneSaveReqVO.class).setId(null);

        // 调用
        String sceneId = sceneService.createScene(createReqVO);
        // 断言
        assertNotNull(sceneId);
        // 校验记录的属性是否正确
        SceneDO scene = sceneMapper.selectById(sceneId);
        assertPojoEquals(createReqVO, scene, "id");
    }

    @Test
    public void testUpdateScene_success() {
        // mock 数据
        SceneDO dbScene = randomPojo(SceneDO.class);
        sceneMapper.insert(dbScene);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SceneSaveReqVO updateReqVO = randomPojo(SceneSaveReqVO.class, o -> {
            o.setId(dbScene.getId()); // 设置更新的 ID
        });

        // 调用
        sceneService.updateScene(updateReqVO);
        // 校验是否更新正确
        SceneDO scene = sceneMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, scene);
    }

    @Test
    public void testUpdateScene_notExists() {
        // 准备参数
        SceneSaveReqVO updateReqVO = randomPojo(SceneSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> sceneService.updateScene(updateReqVO), SCENE_NOT_EXISTS);
    }

    @Test
    public void testDeleteScene_success() {
        // mock 数据
        SceneDO dbScene = randomPojo(SceneDO.class);
        sceneMapper.insert(dbScene);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbScene.getId();

        // 调用
        sceneService.deleteScene(id);
        // 校验数据不存在了
        assertNull(sceneMapper.selectById(id));
    }

    @Test
    public void testDeleteScene_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> sceneService.deleteScene(id), SCENE_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled
    public void testGetScenePage() {
        // mock 数据
        SceneDO dbScene = randomPojo(SceneDO.class, o -> { // 等会查询到
            o.setName(null);
            o.setTriggerType(null);
            o.setTrigger(null);
            o.setTerms(null);
            o.setParallel(null);
            o.setActions(null);
            o.setBranches(null);
            o.setState(null);
            o.setOptions(null);
            o.setRemarks(null);
            o.setStartTime(null);
            o.setCreateTime(null);
        });
        sceneMapper.insert(dbScene);
        // 测试 name 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setName(null)));
        // 测试 triggerType 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setTriggerType(null)));
        // 测试 trigger 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setTrigger(null)));
        // 测试 terms 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setTerms(null)));
        // 测试 parallel 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setParallel(null)));
        // 测试 actions 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setActions(null)));
        // 测试 branches 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setBranches(null)));
        // 测试 state 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setState(null)));
        // 测试 options 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setOptions(null)));
        // 测试 remarks 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setRemarks(null)));
        // 测试 startTime 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setStartTime(null)));
        // 测试 createTime 不匹配
        sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setCreateTime(null)));
        // 准备参数
        ScenePageReqVO reqVO = new ScenePageReqVO();
        reqVO.setName(null);
        reqVO.setTriggerType(null);
        reqVO.setTrigger(null);
        reqVO.setTerms(null);
        reqVO.setParallel(null);
        reqVO.setActions(null);
        reqVO.setBranches(null);
        reqVO.setState(null);
        reqVO.setOptions(null);
        reqVO.setRemarks(null);
        reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<SceneDO> pageResult = sceneService.getScenePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbScene, pageResult.getList().get(0));
    }

}