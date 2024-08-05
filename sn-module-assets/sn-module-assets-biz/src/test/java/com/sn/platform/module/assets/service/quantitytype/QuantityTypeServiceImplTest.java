package com.sn.platform.module.assets.service.quantitytype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import com.sn.platform.module.assets.dal.mysql.quantitytype.QuantityTypeMapper;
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
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.QUANTITY_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link QuantityTypeServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(QuantityTypeServiceImpl.class)
public class QuantityTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private QuantityTypeServiceImpl quantityTypeService;

    @Resource
    private QuantityTypeMapper quantityTypeMapper;

    @Test
    public void testCreateQuantityType_success() {
        // 准备参数
        QuantityTypeCreateReqVO reqVO = randomPojo(QuantityTypeCreateReqVO.class);

        // 调用
        Long quantityTypeId = quantityTypeService.createQuantityType(reqVO);
        // 断言
        assertNotNull(quantityTypeId);
        // 校验记录的属性是否正确
        QuantityTypeDO quantityType = quantityTypeMapper.selectById(quantityTypeId);
        assertPojoEquals(reqVO, quantityType);
    }

    @Test
    public void testUpdateQuantityType_success() {
        // mock 数据
        QuantityTypeDO dbQuantityType = randomPojo(QuantityTypeDO.class);
        quantityTypeMapper.insert(dbQuantityType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        QuantityTypeUpdateReqVO reqVO = randomPojo(QuantityTypeUpdateReqVO.class, o -> {
            o.setId(dbQuantityType.getId()); // 设置更新的 ID
        });

        // 调用
        quantityTypeService.updateQuantityType(reqVO);
        // 校验是否更新正确
        QuantityTypeDO quantityType = quantityTypeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, quantityType);
    }

    @Test
    public void testUpdateQuantityType_notExists() {
        // 准备参数
        QuantityTypeUpdateReqVO reqVO = randomPojo(QuantityTypeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> quantityTypeService.updateQuantityType(reqVO), QUANTITY_TYPE_NOT_EXISTS);
    }

    @Test
    public void testDeleteQuantityType_success() {
        // mock 数据
        QuantityTypeDO dbQuantityType = randomPojo(QuantityTypeDO.class);
        quantityTypeMapper.insert(dbQuantityType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbQuantityType.getId();

        // 调用
        quantityTypeService.deleteQuantityType(id);
       // 校验数据不存在了
       assertNull(quantityTypeMapper.selectById(id));
    }

    @Test
    public void testDeleteQuantityType_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> quantityTypeService.deleteQuantityType(id), QUANTITY_TYPE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetQuantityTypePage() {
       // mock 数据
       QuantityTypeDO dbQuantityType = randomPojo(QuantityTypeDO.class, o -> { // 等会查询到
           o.setVolume(null);
           o.setVolumeUnit(null);
           o.setVolumeType(null);
           o.setCreateTime(null);
       });
       quantityTypeMapper.insert(dbQuantityType);
       // 测试 volume 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setVolume(null)));
       // 测试 volumeUnit 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setVolumeUnit(null)));
       // 测试 volumeType 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setVolumeType(null)));
       // 测试 createTime 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setCreateTime(null)));
       // 准备参数
       QuantityTypePageReqVO reqVO = new QuantityTypePageReqVO();
       reqVO.setVolume(null);
       reqVO.setVolumeUnit(null);
       reqVO.setVolumeType(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<QuantityTypeDO> pageResult = quantityTypeService.getQuantityTypePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbQuantityType, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetQuantityTypeList() {
       // mock 数据
       QuantityTypeDO dbQuantityType = randomPojo(QuantityTypeDO.class, o -> { // 等会查询到
           o.setVolume(null);
           o.setVolumeUnit(null);
           o.setVolumeType(null);
           o.setCreateTime(null);
       });
       quantityTypeMapper.insert(dbQuantityType);
       // 测试 volume 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setVolume(null)));
       // 测试 volumeUnit 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setVolumeUnit(null)));
       // 测试 volumeType 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setVolumeType(null)));
       // 测试 createTime 不匹配
       quantityTypeMapper.insert(cloneIgnoreId(dbQuantityType, o -> o.setCreateTime(null)));
       // 准备参数
       QuantityTypeExportReqVO reqVO = new QuantityTypeExportReqVO();
       reqVO.setVolume(null);
       reqVO.setVolumeUnit(null);
       reqVO.setVolumeType(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<QuantityTypeDO> list = quantityTypeService.getQuantityTypeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbQuantityType, list.get(0));
    }

}
