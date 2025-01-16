package com.sn.platform.module.rule.service.sceneaction;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.rule.controller.admin.sceneaction.vo.*;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.mysql.sceneaction.SceneActionMapper;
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
 * {@link SceneActionServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(SceneActionServiceImpl.class)
public class SceneActionServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SceneActionServiceImpl sceneActionService;

    @Resource
    private SceneActionMapper sceneActionMapper;

    @Test
    public void testCreateSceneAction_success() {
        // 准备参数
        SceneActionSaveReqVO createReqVO = randomPojo(SceneActionSaveReqVO.class).setId(null);

        // 调用
        String sceneActionId = sceneActionService.createSceneAction(createReqVO);
        // 断言
        assertNotNull(sceneActionId);
        // 校验记录的属性是否正确
        SceneActionDO sceneAction = sceneActionMapper.selectById(sceneActionId);
        assertPojoEquals(createReqVO, sceneAction, "id");
    }

    @Test
    public void testUpdateSceneAction_success() {
        // mock 数据
        SceneActionDO dbSceneAction = randomPojo(SceneActionDO.class);
        sceneActionMapper.insert(dbSceneAction);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SceneActionSaveReqVO updateReqVO = randomPojo(SceneActionSaveReqVO.class, o -> {
            o.setId(dbSceneAction.getId()); // 设置更新的 ID
        });

        // 调用
        sceneActionService.updateSceneAction(updateReqVO);
        // 校验是否更新正确
        SceneActionDO sceneAction = sceneActionMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, sceneAction);
    }

    @Test
    public void testUpdateSceneAction_notExists() {
        // 准备参数
        SceneActionSaveReqVO updateReqVO = randomPojo(SceneActionSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> sceneActionService.updateSceneAction(updateReqVO), SCENE_ACTION_NOT_EXISTS);
    }

    @Test
    public void testDeleteSceneAction_success() {
        // mock 数据
        SceneActionDO dbSceneAction = randomPojo(SceneActionDO.class);
        sceneActionMapper.insert(dbSceneAction);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbSceneAction.getId();

        // 调用
        sceneActionService.deleteSceneAction(id);
       // 校验数据不存在了
       assertNull(sceneActionMapper.selectById(id));
    }

    @Test
    public void testDeleteSceneAction_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> sceneActionService.deleteSceneAction(id), SCENE_ACTION_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSceneActionPage() {
       // mock 数据
       SceneActionDO dbSceneAction = randomPojo(SceneActionDO.class, o -> { // 等会查询到
           o.setSceneId(null);
           o.setTriggerId(null);
           o.setParallel(null);
           o.setExecutor(null);
           o.setAlarm(null);
           o.setNotify(null);
           o.setDevice(null);
           o.setOptions(null);
           o.setRemarks(null);
           o.setCreateTime(null);
       });
       sceneActionMapper.insert(dbSceneAction);
       // 测试 sceneId 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setSceneId(null)));
       // 测试 triggerId 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setTriggerId(null)));
       // 测试 parallel 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setParallel(null)));
       // 测试 executor 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setExecutor(null)));
       // 测试 alarm 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setAlarm(null)));
       // 测试 notify 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setNotify(null)));
       // 测试 device 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setDevice(null)));
       // 测试 options 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setOptions(null)));
       // 测试 remarks 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       sceneActionMapper.insert(cloneIgnoreId(dbSceneAction, o -> o.setCreateTime(null)));
       // 准备参数
       SceneActionPageReqVO reqVO = new SceneActionPageReqVO();
       reqVO.setSceneId(null);
       reqVO.setTriggerId(null);
       reqVO.setParallel(null);
       reqVO.setExecutor(null);
       reqVO.setAlarm(null);
       reqVO.setNotify(null);
       reqVO.setDevice(null);
       reqVO.setOptions(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<SceneActionDO> pageResult = sceneActionService.getSceneActionPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbSceneAction, pageResult.getList().get(0));
    }

}