package com.sn.platform.module.event.service.centerorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.framework.test.core.util.RandomUtils;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderCreateReqVO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderExportReqVO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderPageReqVO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderUpdateReqVO;
import com.sn.platform.module.event.dal.dataobject.centerorder.CenterOrderDO;
import com.sn.platform.module.event.dal.mysql.centerorder.CenterOrderMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.event.enums.ErrorCodeConstants.CENTER_ORDER_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * {@link CenterOrderServiceImpl} 的单元测试类
 *
 * @author ZHH
 */
@Import(CenterOrderServiceImpl.class)
public class CenterOrderServiceImplTest extends BaseDbUnitTest {

    @Resource
    private CenterOrderServiceImpl centerOrderService;

    @Resource
    private CenterOrderMapper centerOrderMapper;

    @Test
    public void testCreateCenterOrder_success() {
        for (int i = 0; i < 1000; i++) {
            // 准备参数
            CenterOrderCreateReqVO reqVO = randomPojo(CenterOrderCreateReqVO.class);
            reqVO.setEventType(RandomUtils.randomIntegerRange(1,12));
            reqVO.setStatus(RandomUtils.randomIntegerRange(0,2));
            reqVO.setOriginDeptId(String.valueOf(RandomUtils.randomIntegerRange(1,12)));
            reqVO.setOriginId(String.valueOf(RandomUtils.randomIntegerRange(1,12)));
            reqVO.setStatus(RandomUtils.randomIntegerRange(0,2));
            // 调用
            String centerOrderId = centerOrderService.createCenterOrder(reqVO);
        }
//        // 断言
//        assertNotNull(centerOrderId);
//        // 校验记录的属性是否正确
//        CenterOrderDO centerOrder = centerOrderMapper.selectById(centerOrderId);
//        assertPojoEquals(reqVO, centerOrder);
    }

    @Test
    public void testUpdateCenterOrder_success() {
        // mock 数据
        CenterOrderDO dbCenterOrder = randomPojo(CenterOrderDO.class);
        centerOrderMapper.insert(dbCenterOrder);// @Sql: 先插入出一条存在的数据
        // 准备参数
        CenterOrderUpdateReqVO reqVO = randomPojo(CenterOrderUpdateReqVO.class, o -> {
            o.setId(dbCenterOrder.getId()); // 设置更新的 ID
        });

        // 调用
        centerOrderService.updateCenterOrder(reqVO);
        // 校验是否更新正确
        CenterOrderDO centerOrder = centerOrderMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, centerOrder);
    }

    @Test
    public void testUpdateCenterOrder_notExists() {
        // 准备参数
        CenterOrderUpdateReqVO reqVO = randomPojo(CenterOrderUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> centerOrderService.updateCenterOrder(reqVO), CENTER_ORDER_NOT_EXISTS);
    }

    @Test
    public void testDeleteCenterOrder_success() {
        // mock 数据
        CenterOrderDO dbCenterOrder = randomPojo(CenterOrderDO.class);
        centerOrderMapper.insert(dbCenterOrder);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbCenterOrder.getId();

        // 调用
        centerOrderService.deleteCenterOrder(id);
       // 校验数据不存在了
       assertNull(centerOrderMapper.selectById(id));
    }

//    @Test
//    public void testDeleteCenterOrder_notExists() {
//        // 准备参数
//        String id = randomStringId();
//
//        // 调用, 并断言异常
//        assertServiceException(() -> centerOrderService.deleteCenterOrder(id), CENTER_ORDER_NOT_EXISTS);
//    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCenterOrderPage() {
       // mock 数据
       CenterOrderDO dbCenterOrder = randomPojo(CenterOrderDO.class, o -> { // 等会查询到
           o.setEventTime(null);
           o.setEventType(null);
           o.setEventCode(null);
           o.setStatus(null);
           o.setOriginId(null);
           o.setCreateTime(null);
           o.setRemarks(null);
           o.setOriginDeptId(null);
       });
       centerOrderMapper.insert(dbCenterOrder);
       // 测试 eventTime 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setEventTime(null)));
       // 测试 eventType 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setEventType(null)));
       // 测试 eventCode 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setEventCode(null)));
       // 测试 status 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setStatus(null)));
       // 测试 originId 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setOriginId(null)));
       // 测试 createTime 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setRemarks(null)));
       // 测试 originDeptId 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setOriginDeptId(null)));
       // 准备参数
       CenterOrderPageReqVO reqVO = new CenterOrderPageReqVO();
       reqVO.setEventTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEventType(null);
       reqVO.setEventCode(null);
       reqVO.setStatus(null);
       reqVO.setOriginId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);
       reqVO.setOriginDeptId(null);

       // 调用
       PageResult<CenterOrderDO> pageResult = centerOrderService.getCenterOrderPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbCenterOrder, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCenterOrderList() {
       // mock 数据
       CenterOrderDO dbCenterOrder = randomPojo(CenterOrderDO.class, o -> { // 等会查询到
           o.setEventTime(null);
           o.setEventType(null);
           o.setEventCode(null);
           o.setStatus(null);
           o.setOriginId(null);
           o.setCreateTime(null);
           o.setRemarks(null);
           o.setOriginDeptId(null);
       });
       centerOrderMapper.insert(dbCenterOrder);
       // 测试 eventTime 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setEventTime(null)));
       // 测试 eventType 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setEventType(null)));
       // 测试 eventCode 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setEventCode(null)));
       // 测试 status 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setStatus(null)));
       // 测试 originId 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setOriginId(null)));
       // 测试 createTime 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setRemarks(null)));
       // 测试 originDeptId 不匹配
       centerOrderMapper.insert(cloneIgnoreId(dbCenterOrder, o -> o.setOriginDeptId(null)));
       // 准备参数
       CenterOrderExportReqVO reqVO = new CenterOrderExportReqVO();
       reqVO.setEventTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEventType(null);
       reqVO.setEventCode(null);
       reqVO.setStatus(null);
       reqVO.setOriginId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);
       reqVO.setOriginDeptId(null);

       // 调用
       List<CenterOrderDO> list = centerOrderService.getCenterOrderList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbCenterOrder, list.get(0));
    }

}
