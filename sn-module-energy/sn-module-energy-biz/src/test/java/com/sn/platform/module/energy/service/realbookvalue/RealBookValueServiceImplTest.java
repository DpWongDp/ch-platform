package com.sn.platform.module.energy.service.realbookvalue;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueCreateReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueExportReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValuePageReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.realbookvalue.RealBookValueDO;
import com.sn.platform.module.energy.dal.mysql.realbookvalue.RealBookValueMapper;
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
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.REAL_BOOK_VALUE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link RealBookValueServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(RealBookValueServiceImpl.class)
public class RealBookValueServiceImplTest extends BaseDbUnitTest {

    @Resource
    private RealBookValueServiceImpl realBookValueService;

    @Resource
    private RealBookValueMapper realBookValueMapper;

    @Test
    public void testCreateRealBookValue_success() {
        // 准备参数
        RealBookValueCreateReqVO reqVO = randomPojo(RealBookValueCreateReqVO.class);

        // 调用
        Long realBookValueId = realBookValueService.createRealBookValue(reqVO);
        // 断言
        assertNotNull(realBookValueId);
        // 校验记录的属性是否正确
        RealBookValueDO realBookValue = realBookValueMapper.selectById(realBookValueId);
        assertPojoEquals(reqVO, realBookValue);
    }

    @Test
    public void testUpdateRealBookValue_success() {
        // mock 数据
        RealBookValueDO dbRealBookValue = randomPojo(RealBookValueDO.class);
        realBookValueMapper.insert(dbRealBookValue);// @Sql: 先插入出一条存在的数据
        // 准备参数
        RealBookValueUpdateReqVO reqVO = randomPojo(RealBookValueUpdateReqVO.class, o -> {
            o.setId(dbRealBookValue.getId()); // 设置更新的 ID
        });

        // 调用
        realBookValueService.updateRealBookValue(reqVO);
        // 校验是否更新正确
        RealBookValueDO realBookValue = realBookValueMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, realBookValue);
    }

    @Test
    public void testUpdateRealBookValue_notExists() {
        // 准备参数
        RealBookValueUpdateReqVO reqVO = randomPojo(RealBookValueUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> realBookValueService.updateRealBookValue(reqVO), REAL_BOOK_VALUE_NOT_EXISTS);
    }

    @Test
    public void testDeleteRealBookValue_success() {
        // mock 数据
        RealBookValueDO dbRealBookValue = randomPojo(RealBookValueDO.class);
        realBookValueMapper.insert(dbRealBookValue);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbRealBookValue.getId();

        // 调用
        realBookValueService.deleteRealBookValue(id);
       // 校验数据不存在了
       assertNull(realBookValueMapper.selectById(id));
    }

    @Test
    public void testDeleteRealBookValue_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> realBookValueService.deleteRealBookValue(id), REAL_BOOK_VALUE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRealBookValuePage() {
       // mock 数据
       RealBookValueDO dbRealBookValue = randomPojo(RealBookValueDO.class, o -> { // 等会查询到
           o.setBookValue(null);
           o.setStatisticDate(null);
           o.setRemark(null);
           o.setLocationId(null);
           o.setLocationName(null);
       });
       realBookValueMapper.insert(dbRealBookValue);
       // 测试 bookValue 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setBookValue(null)));
       // 测试 statisticDate 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setStatisticDate(null)));
       // 测试 remark 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setRemark(null)));
       // 测试 locationId 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setLocationId(null)));
       // 测试 locationName 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setLocationName(null)));
       // 准备参数
       RealBookValuePageReqVO reqVO = new RealBookValuePageReqVO();
       reqVO.setBookValue(null);
       reqVO.setStatisticDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemark(null);
       reqVO.setLocationId(null);
       reqVO.setLocationName(null);

       // 调用
       PageResult<RealBookValueDO> pageResult = realBookValueService.getRealBookValuePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbRealBookValue, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRealBookValueList() {
       // mock 数据
       RealBookValueDO dbRealBookValue = randomPojo(RealBookValueDO.class, o -> { // 等会查询到
           o.setBookValue(null);
           o.setStatisticDate(null);
           o.setRemark(null);
           o.setLocationId(null);
           o.setLocationName(null);
       });
       realBookValueMapper.insert(dbRealBookValue);
       // 测试 bookValue 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setBookValue(null)));
       // 测试 statisticDate 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setStatisticDate(null)));
       // 测试 remark 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setRemark(null)));
       // 测试 locationId 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setLocationId(null)));
       // 测试 locationName 不匹配
       realBookValueMapper.insert(cloneIgnoreId(dbRealBookValue, o -> o.setLocationName(null)));
       // 准备参数
       RealBookValueExportReqVO reqVO = new RealBookValueExportReqVO();
       reqVO.setBookValue(null);
       reqVO.setStatisticDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemark(null);
       reqVO.setLocationId(null);
       reqVO.setLocationName(null);

       // 调用
       List<RealBookValueDO> list = realBookValueService.getRealBookValueList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbRealBookValue, list.get(0));
    }

}
