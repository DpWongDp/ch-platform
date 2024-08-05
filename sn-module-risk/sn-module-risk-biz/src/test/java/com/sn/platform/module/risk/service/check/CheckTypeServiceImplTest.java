package com.sn.platform.module.risk.service.check;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypePageReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import com.sn.platform.module.risk.dal.mysql.check.CheckTypeMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.CHECK_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link CheckTypeServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(CheckTypeServiceImpl.class)
public class CheckTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private CheckTypeServiceImpl checkTypeService;

    @Resource
    private CheckTypeMapper checkTypeMapper;

    @Test
    public void testCreateCheckType_success() {
        // 准备参数
        CheckTypeCreateReqVO reqVO = randomPojo(CheckTypeCreateReqVO.class);

        // 调用
        Long checkTypeId = checkTypeService.createCheckType(reqVO);
        // 断言
        assertNotNull(checkTypeId);
        // 校验记录的属性是否正确
        CheckTypeDO checkType = checkTypeMapper.selectById(checkTypeId);
        assertPojoEquals(reqVO, checkType);
    }

    @Test
    public void testUpdateCheckType_success() {
        // mock 数据
        CheckTypeDO dbCheckType = randomPojo(CheckTypeDO.class);
        checkTypeMapper.insert(dbCheckType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        CheckTypeUpdateReqVO reqVO = randomPojo(CheckTypeUpdateReqVO.class, o -> {
            o.setId(dbCheckType.getId()); // 设置更新的 ID
        });

        // 调用
        checkTypeService.updateCheckType(reqVO);
        // 校验是否更新正确
        CheckTypeDO checkType = checkTypeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, checkType);
    }

    @Test
    public void testUpdateCheckType_notExists() {
        // 准备参数
        CheckTypeUpdateReqVO reqVO = randomPojo(CheckTypeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> checkTypeService.updateCheckType(reqVO), CHECK_TYPE_NOT_EXISTS);
    }

    @Test
    public void testDeleteCheckType_success() {
        // mock 数据
        CheckTypeDO dbCheckType = randomPojo(CheckTypeDO.class);
        checkTypeMapper.insert(dbCheckType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbCheckType.getId();

        // 调用
        checkTypeService.deleteCheckType(id);
       // 校验数据不存在了
       assertNull(checkTypeMapper.selectById(id));
    }

    @Test
    public void testDeleteCheckType_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> checkTypeService.deleteCheckType(id), CHECK_TYPE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCheckTypePage() {
       // mock 数据
       CheckTypeDO dbCheckType = randomPojo(CheckTypeDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setSign(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       checkTypeMapper.insert(dbCheckType);
       // 测试 code 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setCode(null)));
       // 测试 name 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setName(null)));
       // 测试 sign 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setSign(null)));
       // 测试 desc 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setCreateTime(null)));
       // 准备参数
       CheckTypePageReqVO reqVO = new CheckTypePageReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setSign(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<CheckTypeDO> pageResult = checkTypeService.getCheckTypePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbCheckType, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCheckTypeList() {
       // mock 数据
       CheckTypeDO dbCheckType = randomPojo(CheckTypeDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setSign(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       checkTypeMapper.insert(dbCheckType);
       // 测试 code 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setCode(null)));
       // 测试 name 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setName(null)));
       // 测试 sign 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setSign(null)));
       // 测试 desc 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       checkTypeMapper.insert(cloneIgnoreId(dbCheckType, o -> o.setCreateTime(null)));
       // 准备参数
       CheckTypeExportReqVO reqVO = new CheckTypeExportReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setSign(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<CheckTypeDO> list = checkTypeService.getCheckTypeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbCheckType, list.get(0));
    }

}
