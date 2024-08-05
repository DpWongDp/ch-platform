package com.sn.platform.module.energy.service.subitemlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelCreateReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelExportReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.dal.mysql.subitemlevel.SubitemLevelMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.SUBITEM_LEVEL_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link SubitemLevelServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(SubitemLevelServiceImpl.class)
public class SubitemLevelServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SubitemLevelServiceImpl subitemLevelService;

    @Resource
    private SubitemLevelMapper subitemLevelMapper;

    @Test
    public void testCreateSubitemLevel_success() {
        // 准备参数
        SubitemLevelCreateReqVO reqVO = randomPojo(SubitemLevelCreateReqVO.class);

        // 调用
        Long subitemLevelId = subitemLevelService.createSubitemLevel(reqVO);
        // 断言
        assertNotNull(subitemLevelId);
        // 校验记录的属性是否正确
        SubitemLevelDO subitemLevel = subitemLevelMapper.selectById(subitemLevelId);
        assertPojoEquals(reqVO, subitemLevel);
    }

    @Test
    public void testUpdateSubitemLevel_success() {
        // mock 数据
        SubitemLevelDO dbSubitemLevel = randomPojo(SubitemLevelDO.class);
        subitemLevelMapper.insert(dbSubitemLevel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SubitemLevelUpdateReqVO reqVO = randomPojo(SubitemLevelUpdateReqVO.class, o -> {
            o.setId(dbSubitemLevel.getId()); // 设置更新的 ID
        });

        // 调用
        subitemLevelService.updateSubitemLevel(reqVO);
        // 校验是否更新正确
        SubitemLevelDO subitemLevel = subitemLevelMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, subitemLevel);
    }

    @Test
    public void testUpdateSubitemLevel_notExists() {
        // 准备参数
        SubitemLevelUpdateReqVO reqVO = randomPojo(SubitemLevelUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> subitemLevelService.updateSubitemLevel(reqVO), SUBITEM_LEVEL_NOT_EXISTS);
    }

    @Test
    public void testDeleteSubitemLevel_success() {
        // mock 数据
        SubitemLevelDO dbSubitemLevel = randomPojo(SubitemLevelDO.class);
        subitemLevelMapper.insert(dbSubitemLevel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbSubitemLevel.getId();

        // 调用
        subitemLevelService.deleteSubitemLevel(id);
       // 校验数据不存在了
       assertNull(subitemLevelMapper.selectById(id));
    }

    @Test
    public void testDeleteSubitemLevel_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> subitemLevelService.deleteSubitemLevel(id), SUBITEM_LEVEL_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSubitemLevelPage() {
       // mock 数据
       SubitemLevelDO dbSubitemLevel = randomPojo(SubitemLevelDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setCode(null);
           o.setParentName(null);
           o.setParentCode(null);
           o.setRemarks(null);
       });
       subitemLevelMapper.insert(dbSubitemLevel);
       // 测试 name 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setName(null)));
       // 测试 code 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setCode(null)));
       // 测试 parentName 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setParentName(null)));
       // 测试 parentCode 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setParentCode(null)));
       // 测试 remarks 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setRemarks(null)));
       // 准备参数
       SubitemLevelPageReqVO reqVO = new SubitemLevelPageReqVO();
       reqVO.setName(null);
       reqVO.setCode(null);
       reqVO.setParentName(null);
       reqVO.setParentCode(null);
       reqVO.setRemarks(null);

       // 调用
       PageResult<SubitemLevelDO> pageResult = subitemLevelService.getSubitemLevelPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbSubitemLevel, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSubitemLevelList() {
       // mock 数据
       SubitemLevelDO dbSubitemLevel = randomPojo(SubitemLevelDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setCode(null);
           o.setParentName(null);
           o.setParentCode(null);
           o.setRemarks(null);
       });
       subitemLevelMapper.insert(dbSubitemLevel);
       // 测试 name 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setName(null)));
       // 测试 code 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setCode(null)));
       // 测试 parentName 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setParentName(null)));
       // 测试 parentCode 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setParentCode(null)));
       // 测试 remarks 不匹配
       subitemLevelMapper.insert(cloneIgnoreId(dbSubitemLevel, o -> o.setRemarks(null)));
       // 准备参数
       SubitemLevelExportReqVO reqVO = new SubitemLevelExportReqVO();
       reqVO.setName(null);
       reqVO.setCode(null);
       reqVO.setParentName(null);
       reqVO.setParentCode(null);
       reqVO.setRemarks(null);

       // 调用
       List<SubitemLevelDO> list = subitemLevelService.getSubitemLevelList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbSubitemLevel, list.get(0));
    }

}
