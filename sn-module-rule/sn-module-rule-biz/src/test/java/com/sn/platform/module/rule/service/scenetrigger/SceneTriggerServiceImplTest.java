package com.sn.platform.module.rule.service.scenetrigger;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.*;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.dal.mysql.scenetrigger.SceneTriggerMapper;
import com.sn.platform.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.*;
import static com.sn.platform.framework.test.core.util.AssertUtils.*;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.*;
import static com.sn.platform.framework.common.util.object.ObjectUtils.*;
import static com.sn.platform.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link SceneTriggerServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(SceneTriggerServiceImpl.class)
public class SceneTriggerServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SceneTriggerServiceImpl sceneTriggerService;

    @Resource
    private SceneTriggerMapper sceneTriggerMapper;

    @Test
    public void testCreateSceneTrigger_success() {
        // 准备参数
        SceneTriggerSaveReqVO createReqVO = randomPojo(SceneTriggerSaveReqVO.class).setId(null);

        // 调用
        String sceneTriggerId = sceneTriggerService.createSceneTrigger(createReqVO);
        // 断言
        assertNotNull(sceneTriggerId);
        // 校验记录的属性是否正确
        SceneTriggerDO sceneTrigger = sceneTriggerMapper.selectById(sceneTriggerId);
        assertPojoEquals(createReqVO, sceneTrigger, "id");
    }

    @Test
    public void testUpdateSceneTrigger_success() {
        // mock 数据
        SceneTriggerDO dbSceneTrigger = randomPojo(SceneTriggerDO.class);
        sceneTriggerMapper.insert(dbSceneTrigger);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SceneTriggerSaveReqVO updateReqVO = randomPojo(SceneTriggerSaveReqVO.class, o -> {
            o.setId(dbSceneTrigger.getId()); // 设置更新的 ID
        });

        // 调用
        sceneTriggerService.updateSceneTrigger(updateReqVO);
        // 校验是否更新正确
        SceneTriggerDO sceneTrigger = sceneTriggerMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, sceneTrigger);
    }

    @Test
    public void testUpdateSceneTrigger_notExists() {
        // 准备参数
        SceneTriggerSaveReqVO updateReqVO = randomPojo(SceneTriggerSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> sceneTriggerService.updateSceneTrigger(updateReqVO), SCENE_TRIGGER_NOT_EXISTS);
    }

    @Test
    public void testDeleteSceneTrigger_success() {
        // mock 数据
        SceneTriggerDO dbSceneTrigger = randomPojo(SceneTriggerDO.class);
        sceneTriggerMapper.insert(dbSceneTrigger);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbSceneTrigger.getId();

        // 调用
        sceneTriggerService.deleteSceneTrigger(id);
       // 校验数据不存在了
       assertNull(sceneTriggerMapper.selectById(id));
    }

    @Test
    public void testDeleteSceneTrigger_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> sceneTriggerService.deleteSceneTrigger(id), SCENE_TRIGGER_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSceneTriggerPage() {
       // mock 数据
       SceneTriggerDO dbSceneTrigger = randomPojo(SceneTriggerDO.class, o -> { // 等会查询到
           o.setSceneId(null);
           o.setName(null);
           o.setDevice(null);
           o.setTimer(null);
           o.setRemarks(null);
           o.setCreateTime(null);
           o.setType(null);
           o.setProductId(null);
           o.setManual(null);
           o.setShakeLimit(null);
       });
       sceneTriggerMapper.insert(dbSceneTrigger);
       // 测试 sceneId 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setSceneId(null)));
       // 测试 name 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setName(null)));
       // 测试 device 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setDevice(null)));
       // 测试 timer 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setTimer(null)));
       // 测试 remarks 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setCreateTime(null)));
       // 测试 type 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setType(null)));
       // 测试 productId 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setProductId(null)));
       // 测试 manual 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setManual(null)));
       // 测试 shakeLimit 不匹配
       sceneTriggerMapper.insert(cloneIgnoreId(dbSceneTrigger, o -> o.setShakeLimit(null)));
       // 准备参数
       SceneTriggerPageReqVO reqVO = new SceneTriggerPageReqVO();
       reqVO.setSceneId(null);
       reqVO.setName(null);
       reqVO.setDevice(null);
       reqVO.setTimer(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setType(null);
       reqVO.setProductId(null);
       reqVO.setManual(null);
       reqVO.setShakeLimit(null);

       // 调用
       PageResult<SceneTriggerDO> pageResult = sceneTriggerService.getSceneTriggerPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbSceneTrigger, pageResult.getList().get(0));
    }

}