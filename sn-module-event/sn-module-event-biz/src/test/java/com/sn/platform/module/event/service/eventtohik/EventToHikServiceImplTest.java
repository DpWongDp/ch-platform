package com.sn.platform.module.event.service.eventtohik;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikCreateReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikExportReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikPageReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikUpdateReqVO;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import com.sn.platform.module.event.dal.mysql.eventtohik.EventToHikMapper;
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
import static com.sn.platform.module.event.enums.ErrorCodeConstants.TO_HIK_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link EventToHikServiceImpl} 的单元测试类
 *
 * @author ZHH
 */
@Import(EventToHikServiceImpl.class)
public class EventToHikServiceImplTest extends BaseDbUnitTest {

    @Resource
    private EventToHikServiceImpl toHikService;

    @Resource
    private EventToHikMapper toHikMapper;

    @Test
    public void testCreateToHik_success() {
        // 准备参数
        EventToHikCreateReqVO reqVO = randomPojo(EventToHikCreateReqVO.class);

        // 调用
        String toHikId = toHikService.createToHik(reqVO);
        // 断言
        assertNotNull(toHikId);
        // 校验记录的属性是否正确
        EventToHikDO toHik = toHikMapper.selectById(toHikId);
        assertPojoEquals(reqVO, toHik);
    }

    @Test
    public void testUpdateToHik_success() {
        // mock 数据
        EventToHikDO dbToHik = randomPojo(EventToHikDO.class);
        toHikMapper.insert(dbToHik);// @Sql: 先插入出一条存在的数据
        // 准备参数
        EventToHikUpdateReqVO reqVO = randomPojo(EventToHikUpdateReqVO.class, o -> {
            o.setId(dbToHik.getId()); // 设置更新的 ID
        });

        // 调用
        toHikService.updateToHik(reqVO);
        // 校验是否更新正确
        EventToHikDO toHik = toHikMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, toHik);
    }

    @Test
    public void testUpdateToHik_notExists() {
        // 准备参数
        EventToHikUpdateReqVO reqVO = randomPojo(EventToHikUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> toHikService.updateToHik(reqVO), TO_HIK_NOT_EXISTS);
    }

    @Test
    public void testDeleteToHik_success() {
        // mock 数据
        EventToHikDO dbToHik = randomPojo(EventToHikDO.class);
        toHikMapper.insert(dbToHik);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbToHik.getId();

        // 调用
        toHikService.deleteToHik(id);
       // 校验数据不存在了
       assertNull(toHikMapper.selectById(id));
    }
//
//    @Test
//    public void testDeleteToHik_notExists() {
//        // 准备参数
//        String id = randomStringId();
//
//        // 调用, 并断言异常
//        assertServiceException(() -> toHikService.deleteToHik(id), TO_HIK_NOT_EXISTS);
//    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetToHikPage() {
       // mock 数据
       EventToHikDO dbToHik = randomPojo(EventToHikDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setHikCode(null);
           o.setDescription(null);
           o.setChangeType(null);
           o.setAlarmType(null);
           o.setOrderType(null);
           o.setStatus(null);
           o.setCreateTime(null);
           o.setRemarks(null);
       });
       toHikMapper.insert(dbToHik);
       // 测试 code 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setCode(null)));
       // 测试 hikCode 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setHikCode(null)));
       // 测试 description 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setDescription(null)));
       // 测试 changeType 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setChangeType(null)));
       // 测试 alarmType 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setAlarmType(null)));
       // 测试 orderType 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setOrderType(null)));
       // 测试 status 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setStatus(null)));
       // 测试 createTime 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setRemarks(null)));
       // 准备参数
       EventToHikPageReqVO reqVO = new EventToHikPageReqVO();
       reqVO.setCode(null);
       reqVO.setHikCode(null);
       reqVO.setDescription(null);
       reqVO.setChangeType(null);
       reqVO.setAlarmType(null);
       reqVO.setOrderType(null);
       reqVO.setStatus(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);

       // 调用
       PageResult<EventToHikDO> pageResult = toHikService.getToHikPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbToHik, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetToHikList() {
       // mock 数据
       EventToHikDO dbToHik = randomPojo(EventToHikDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setHikCode(null);
           o.setDescription(null);
           o.setChangeType(null);
           o.setAlarmType(null);
           o.setOrderType(null);
           o.setStatus(null);
           o.setCreateTime(null);
           o.setRemarks(null);
       });
       toHikMapper.insert(dbToHik);
       // 测试 code 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setCode(null)));
       // 测试 hikCode 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setHikCode(null)));
       // 测试 description 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setDescription(null)));
       // 测试 changeType 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setChangeType(null)));
       // 测试 alarmType 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setAlarmType(null)));
       // 测试 orderType 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setOrderType(null)));
       // 测试 status 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setStatus(null)));
       // 测试 createTime 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       toHikMapper.insert(cloneIgnoreId(dbToHik, o -> o.setRemarks(null)));
       // 准备参数
       EventToHikExportReqVO reqVO = new EventToHikExportReqVO();
       reqVO.setCode(null);
       reqVO.setHikCode(null);
       reqVO.setDescription(null);
       reqVO.setChangeType(null);
       reqVO.setAlarmType(null);
       reqVO.setOrderType(null);
       reqVO.setStatus(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);

       // 调用
       List<EventToHikDO> list = toHikService.getToHikList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbToHik, list.get(0));
    }

}
