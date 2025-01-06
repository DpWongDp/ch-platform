package com.sn.platform.module.assets.service.space;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceExportReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SPACE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link SpaceServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(SpaceServiceImpl.class)
public class SpaceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SpaceServiceImpl spaceService;

    @Resource
    private SpaceMapper spaceMapper;

    @Test
    public void testCreateSpace_success() {
        // 准备参数
        SpaceCreateReqVO reqVO = randomPojo(SpaceCreateReqVO.class);

        // 调用
        String spaceId = spaceService.createSpace(reqVO);
        // 断言
        assertNotNull(spaceId);
        // 校验记录的属性是否正确
        SpaceDO space = spaceMapper.selectById(spaceId);
        assertPojoEquals(reqVO, space);
    }

    @Test
    public void testUpdateSpace_success() {
        // mock 数据
        SpaceDO dbSpace = randomPojo(SpaceDO.class);
        spaceMapper.insert(dbSpace);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SpaceUpdateReqVO reqVO = randomPojo(SpaceUpdateReqVO.class, o -> {
            o.setId(dbSpace.getId()); // 设置更新的 ID
        });

        // 调用
        spaceService.updateSpace(reqVO);
        // 校验是否更新正确
        SpaceDO space = spaceMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, space);
    }

    @Test
    public void testUpdateSpace_notExists() {
        // 准备参数
        SpaceUpdateReqVO reqVO = randomPojo(SpaceUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> spaceService.updateSpace(reqVO), SPACE_NOT_EXISTS);
    }

    @Test
    public void testDeleteSpace_success() {
        // mock 数据
        SpaceDO dbSpace = randomPojo(SpaceDO.class);
        spaceMapper.insert(dbSpace);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbSpace.getId();

        // 调用
        spaceService.deleteSpace(id);
       // 校验数据不存在了
       assertNull(spaceMapper.selectById(id));
    }

    @Test
    public void testDeleteSpace_notExists() {
        // 准备参数
        String id = String.valueOf(randomLongId());

        // 调用, 并断言异常
        assertServiceException(() -> spaceService.deleteSpace(id), SPACE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSpacePage() {
       // mock 数据
       SpaceDO dbSpace = randomPojo(SpaceDO.class, o -> { // 等会查询到
           o.setSpaceName(null);
           o.setSpaceCode(null);
           o.setParentId(null);
           o.setAreaSize(null);
           o.setHeight(null);
           o.setTitle(null);
           o.setDescription(null);
           o.setPhotoUrl(null);
           o.setSort(null);
           o.setCreateTime(null);
       });
       spaceMapper.insert(dbSpace);
       // 测试 spaceName 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setSpaceName(null)));
       // 测试 spaceCode 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setSpaceCode(null)));
       // 测试 parentId 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setParentId(null)));
       // 测试 areaSize 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setAreaSize(null)));
       // 测试 height 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setHeight(null)));
       // 测试 title 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setTitle(null)));
       // 测试 description 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setDescription(null)));
       // 测试 photoUrl 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setPhotoUrl(null)));
       // 测试 sort 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setSort(null)));
       // 测试 createTime 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setCreateTime(null)));
       // 准备参数
       SpacePageReqVO reqVO = new SpacePageReqVO();
       reqVO.setSpaceName(null);
       reqVO.setSpaceCode(null);
       reqVO.setParentId(null);
       reqVO.setAreaSize(null);
       reqVO.setHeight(null);
       reqVO.setTitle(null);
       reqVO.setDescription(null);
       reqVO.setPhotoUrl(null);
       reqVO.setSort(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<SpaceDO> pageResult = spaceService.getSpacePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbSpace, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSpaceList() {
       // mock 数据
       SpaceDO dbSpace = randomPojo(SpaceDO.class, o -> { // 等会查询到
           o.setSpaceName(null);
           o.setSpaceCode(null);
           o.setParentId(null);
           o.setAreaSize(null);
           o.setHeight(null);
           o.setTitle(null);
           o.setDescription(null);
           o.setPhotoUrl(null);
           o.setSort(null);
           o.setCreateTime(null);
       });
       spaceMapper.insert(dbSpace);
       // 测试 spaceName 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setSpaceName(null)));
       // 测试 spaceCode 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setSpaceCode(null)));
       // 测试 parentId 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setParentId(null)));
       // 测试 areaSize 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setAreaSize(null)));
       // 测试 height 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setHeight(null)));
       // 测试 title 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setTitle(null)));
       // 测试 description 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setDescription(null)));
       // 测试 photoUrl 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setPhotoUrl(null)));
       // 测试 sort 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setSort(null)));
       // 测试 createTime 不匹配
       spaceMapper.insert(cloneIgnoreId(dbSpace, o -> o.setCreateTime(null)));
       // 准备参数
       SpaceExportReqVO reqVO = new SpaceExportReqVO();
       reqVO.setSpaceName(null);
       reqVO.setSpaceCode(null);
       reqVO.setParentId(null);
       reqVO.setAreaSize(null);
       reqVO.setHeight(null);
       reqVO.setTitle(null);
       reqVO.setDescription(null);
       reqVO.setPhotoUrl(null);
       reqVO.setSort(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<SpaceDO> list = spaceService.getSpaceList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbSpace, list.get(0));
    }

}
