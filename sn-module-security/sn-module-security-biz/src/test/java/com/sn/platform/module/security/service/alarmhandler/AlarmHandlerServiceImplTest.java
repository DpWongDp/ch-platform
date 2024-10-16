package com.sn.platform.module.security.service.alarmhandler;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.security.controller.admin.alarmhandler.vo.*;
import com.sn.platform.module.security.dal.dataobject.alarmhandler.AlarmHandlerDO;
import com.sn.platform.module.security.dal.mysql.alarmhandler.AlarmHandlerMapper;
import com.sn.platform.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.*;
import static com.sn.platform.framework.test.core.util.AssertUtils.*;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.*;
import static com.sn.platform.framework.common.util.object.ObjectUtils.*;
import static com.sn.platform.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link AlarmHandlerServiceImpl} 的单元测试类
 *
 * @author 系统管理员
 */
@Import(AlarmHandlerServiceImpl.class)
public class AlarmHandlerServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AlarmHandlerServiceImpl alarmHandlerService;

    @Resource
    private AlarmHandlerMapper alarmHandlerMapper;

    @Test
    public void testCreateAlarmHandler_success() {
        // 准备参数
        AlarmHandlerSaveReqVO createReqVO = randomPojo(AlarmHandlerSaveReqVO.class).setId(null);

        // 调用
        String alarmHandlerId = alarmHandlerService.createAlarmHandler(createReqVO);
        // 断言
        assertNotNull(alarmHandlerId);
        // 校验记录的属性是否正确
        AlarmHandlerDO alarmHandler = alarmHandlerMapper.selectById(alarmHandlerId);
        assertPojoEquals(createReqVO, alarmHandler, "id");
    }

    @Test
    public void testUpdateAlarmHandler_success() {
        // mock 数据
        AlarmHandlerDO dbAlarmHandler = randomPojo(AlarmHandlerDO.class);
        alarmHandlerMapper.insert(dbAlarmHandler);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AlarmHandlerSaveReqVO updateReqVO = randomPojo(AlarmHandlerSaveReqVO.class, o -> {
            o.setId(dbAlarmHandler.getId()); // 设置更新的 ID
        });

        // 调用
        alarmHandlerService.updateAlarmHandler(updateReqVO);
        // 校验是否更新正确
        AlarmHandlerDO alarmHandler = alarmHandlerMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, alarmHandler);
    }

    @Test
    public void testUpdateAlarmHandler_notExists() {
        // 准备参数
        AlarmHandlerSaveReqVO updateReqVO = randomPojo(AlarmHandlerSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> alarmHandlerService.updateAlarmHandler(updateReqVO), ALARM_HANDLER_NOT_EXISTS);
    }

    @Test
    public void testDeleteAlarmHandler_success() {
        // mock 数据
        AlarmHandlerDO dbAlarmHandler = randomPojo(AlarmHandlerDO.class);
        alarmHandlerMapper.insert(dbAlarmHandler);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAlarmHandler.getId();

        // 调用
        alarmHandlerService.deleteAlarmHandler(id);
       // 校验数据不存在了
       assertNull(alarmHandlerMapper.selectById(id));
    }

    @Test
    public void testDeleteAlarmHandler_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> alarmHandlerService.deleteAlarmHandler(id), ALARM_HANDLER_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmHandlerPage() {
       // mock 数据
       AlarmHandlerDO dbAlarmHandler = randomPojo(AlarmHandlerDO.class, o -> { // 等会查询到
           o.setUserId(null);
           o.setNickname(null);
           o.setDeptId(null);
           o.setDeptName(null);
           o.setMobile(null);
           o.setRemarks(null);
           o.setCreateTime(null);
       });
       alarmHandlerMapper.insert(dbAlarmHandler);
       // 测试 userId 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setUserId(null)));
       // 测试 nickname 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setNickname(null)));
       // 测试 deptId 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setDeptId(null)));
       // 测试 deptName 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setDeptName(null)));
       // 测试 mobile 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setMobile(null)));
       // 测试 remarks 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       alarmHandlerMapper.insert(cloneIgnoreId(dbAlarmHandler, o -> o.setCreateTime(null)));
       // 准备参数
       AlarmHandlerPageReqVO reqVO = new AlarmHandlerPageReqVO();
       reqVO.setUserId(null);
       reqVO.setNickname(null);
       reqVO.setDeptId(null);
       reqVO.setDeptName(null);
       reqVO.setMobile(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<AlarmHandlerDO> pageResult = alarmHandlerService.getAlarmHandlerPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAlarmHandler, pageResult.getList().get(0));
    }

}