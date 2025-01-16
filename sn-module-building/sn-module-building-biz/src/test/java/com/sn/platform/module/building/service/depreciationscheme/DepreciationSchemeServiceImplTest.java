package com.sn.platform.module.building.service.depreciationscheme;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemePageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemeSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.dal.mysql.depreciationscheme.DepreciationSchemeMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEPRECIATION_SCHEME_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DepreciationSchemeServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(DepreciationSchemeServiceImpl.class)
public class DepreciationSchemeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private DepreciationSchemeServiceImpl depreciationSchemeService;

    @Resource
    private DepreciationSchemeMapper depreciationSchemeMapper;

    @Test
    public void testCreateDepreciationScheme_success() {
        // 准备参数
        DepreciationSchemeSaveReqVO createReqVO = randomPojo(DepreciationSchemeSaveReqVO.class).setId(null);

        // 调用
        String depreciationSchemeId = depreciationSchemeService.createDepreciationScheme(createReqVO);
        // 断言
        assertNotNull(depreciationSchemeId);
        // 校验记录的属性是否正确
        DepreciationSchemeDO depreciationScheme = depreciationSchemeMapper.selectById(depreciationSchemeId);
        assertPojoEquals(createReqVO, depreciationScheme, "id");
    }

    @Test
    public void testUpdateDepreciationScheme_success() {
        // mock 数据
        DepreciationSchemeDO dbDepreciationScheme = randomPojo(DepreciationSchemeDO.class);
        depreciationSchemeMapper.insert(dbDepreciationScheme);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DepreciationSchemeSaveReqVO updateReqVO = randomPojo(DepreciationSchemeSaveReqVO.class, o -> {
            o.setId(dbDepreciationScheme.getId()); // 设置更新的 ID
        });

        // 调用
        depreciationSchemeService.updateDepreciationScheme(updateReqVO);
        // 校验是否更新正确
        DepreciationSchemeDO depreciationScheme = depreciationSchemeMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, depreciationScheme);
    }

    @Test
    public void testUpdateDepreciationScheme_notExists() {
        // 准备参数
        DepreciationSchemeSaveReqVO updateReqVO = randomPojo(DepreciationSchemeSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> depreciationSchemeService.updateDepreciationScheme(updateReqVO), DEPRECIATION_SCHEME_NOT_EXISTS);
    }

    @Test
    public void testDeleteDepreciationScheme_success() {
        // mock 数据
        DepreciationSchemeDO dbDepreciationScheme = randomPojo(DepreciationSchemeDO.class);
        depreciationSchemeMapper.insert(dbDepreciationScheme);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbDepreciationScheme.getId();

        // 调用
        depreciationSchemeService.deleteDepreciationScheme(id);
       // 校验数据不存在了
       assertNull(depreciationSchemeMapper.selectById(id));
    }

    @Test
    public void testDeleteDepreciationScheme_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> depreciationSchemeService.deleteDepreciationScheme(id), DEPRECIATION_SCHEME_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDepreciationSchemePage() {
       // mock 数据
       DepreciationSchemeDO dbDepreciationScheme = randomPojo(DepreciationSchemeDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setFirstTimeDepreciation(null);
           o.setRate(null);
           o.setCategoryCode(null);
           o.setCategoryName(null);
           o.setEnabled(null);
           o.setCreateTime(null);
       });
       depreciationSchemeMapper.insert(dbDepreciationScheme);
       // 测试 name 不匹配
       depreciationSchemeMapper.insert(cloneIgnoreId(dbDepreciationScheme, o -> o.setName(null)));
       // 测试 firstTimeDepreciation 不匹配
       depreciationSchemeMapper.insert(cloneIgnoreId(dbDepreciationScheme, o -> o.setFirstTimeDepreciation(null)));
       // 测试 rate 不匹配
       depreciationSchemeMapper.insert(cloneIgnoreId(dbDepreciationScheme, o -> o.setRate(null)));
       // 测试 category 不匹配
       depreciationSchemeMapper.insert(cloneIgnoreId(dbDepreciationScheme, o -> o.setCategoryCode(null)));
       // 测试 enabled 不匹配
       depreciationSchemeMapper.insert(cloneIgnoreId(dbDepreciationScheme, o -> o.setEnabled(null)));
       // 测试 createTime 不匹配
       depreciationSchemeMapper.insert(cloneIgnoreId(dbDepreciationScheme, o -> o.setCreateTime(null)));
       // 准备参数
       DepreciationSchemePageReqVO reqVO = new DepreciationSchemePageReqVO();
       reqVO.setName(null);
       reqVO.setFirstTimeDepreciation(null);
       reqVO.setRate(null);
       reqVO.setCategoryCode(null);
       reqVO.setEnabled(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<DepreciationSchemeDO> pageResult = depreciationSchemeService.getDepreciationSchemePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDepreciationScheme, pageResult.getList().get(0));
    }

}