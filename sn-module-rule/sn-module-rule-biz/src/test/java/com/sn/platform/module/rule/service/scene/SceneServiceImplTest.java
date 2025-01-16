package com.sn.platform.module.rule.service.scene;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.rule.controller.admin.scene.vo.*;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.mysql.scene.SceneMapper;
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
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetScenePage() {
       // mock 数据
       SceneDO dbScene = randomPojo(SceneDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setType(null);
           o.setTypeName(null);
           o.setProductId(null);
           o.setRemarks(null);
           o.setEnabled(null);
           o.setCreateTime(null);
       });
       sceneMapper.insert(dbScene);
       // 测试 name 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setName(null)));
       // 测试 type 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setType(null)));
       // 测试 typeName 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setTypeName(null)));
       // 测试 productId 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setProductId(null)));
       // 测试 remarks 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setRemarks(null)));
       // 测试 enabled 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setEnabled(null)));
       // 测试 createTime 不匹配
       sceneMapper.insert(cloneIgnoreId(dbScene, o -> o.setCreateTime(null)));
       // 准备参数
       ScenePageReqVO reqVO = new ScenePageReqVO();
       reqVO.setName(null);
       reqVO.setType(null);
       reqVO.setTypeName(null);
       reqVO.setProductId(null);
       reqVO.setRemarks(null);
       reqVO.setEnabled(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<SceneDO> pageResult = sceneService.getScenePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbScene, pageResult.getList().get(0));
    }

}