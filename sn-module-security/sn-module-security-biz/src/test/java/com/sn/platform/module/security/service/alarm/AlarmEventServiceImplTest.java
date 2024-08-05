package com.sn.platform.module.security.service.alarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventExportReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventPageReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.dal.mysql.alarm.AlarmEventMapper;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import groovy.util.logging.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.*;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_EVENT_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AlarmEventServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Slf4j
@lombok.extern.slf4j.Slf4j
@Import({FileApi.class,NotifyMessageSendApi.class})
@SpringBootTest
public class AlarmEventServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AlarmEventServiceImpl alarmEventService;

    @Resource
    private AlarmEventMapper alarmEventMapper;

    @Resource
    private FileApi fileApi;
    // 0. 注入 NotifyMessageSendApi Bean
    @Resource
    private NotifyMessageSendApi notifySendApi;
    @Test
    public void testMe() {

            // 1. 准备参数
            Long userId = 1L; // 示例中写死，你可以改成你业务中的 userId 噢
            String templateCode = "34"; // 站内信模版，记得在【站内信管理】中配置噢
            Map<String, Object> templateParams = new HashMap<>();
            templateParams.put("key1", "奥特曼");
            templateParams.put("key2", "变身");

            // 2. 发送站内信
            notifySendApi.sendSingleMessageToAdmin(new NotifySendSingleToUserReqDTO()
                    .setUserId(userId).setTemplateCode(templateCode).setTemplateParams(templateParams));
    }
    @Test
    public void testCreateAlarmEvent_success() {
        for (int i = 0; i < 100000; i++) {
            // 准备参数
            AlarmEventCreateReqVO reqVO = randomPojo(AlarmEventCreateReqVO.class);
            reqVO.setAlarmType(Integer.valueOf(randomIntegerRange(1,17).toString()));
            reqVO.setOrderType(randomIntegerRange(1,5));
            reqVO.setStatus(Integer.valueOf(String.valueOf(randomIntegerRange(1,2))));
            reqVO.setHandlePhoto(String.valueOf(randomIntegerRange(1,2)));
            reqVO.setPhotoUrl(String.valueOf(randomIntegerRange(1,2)));
            reqVO.setIsFalse(randomIntegerRange(0,1));
            reqVO.setDevicePlace(randomIntegerRange(0,10).toString());
            // 调用
            String alarmEventId = alarmEventService.createAlarmEvent(reqVO);
            // 断言
            assertNotNull(alarmEventId);
            // 校验记录的属性是否正确
            AlarmEventDO alarmEvent = alarmEventMapper.selectById(alarmEventId);
//            assertPojoEquals(reqVO, alarmEvent);
        }
    }

    @Test
    public void testUpdateAlarmEvent_success() {
        // mock 数据
        AlarmEventDO dbAlarmEvent = randomPojo(AlarmEventDO.class);
        alarmEventMapper.insert(dbAlarmEvent);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AlarmEventUpdateReqVO reqVO = randomPojo(AlarmEventUpdateReqVO.class, o -> {
            o.setId(dbAlarmEvent.getId()); // 设置更新的 ID
        });

        // 调用
//        alarmEventService.updateAlarmEvent(reqVO);
        // 校验是否更新正确
        AlarmEventDO alarmEvent = alarmEventMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, alarmEvent);
    }

    @Test
    public void testUpdateAlarmEvent_notExists() {
        // 准备参数
        AlarmEventUpdateReqVO reqVO = randomPojo(AlarmEventUpdateReqVO.class);

        // 调用, 并断言异常
//        assertServiceException(() -> alarmEventService.updateAlarmEvent(reqVO), ALARM_EVENT_NOT_EXISTS);
    }

    @Test
    public void testDeleteAlarmEvent_success() {
        // mock 数据
        AlarmEventDO dbAlarmEvent = randomPojo(AlarmEventDO.class);
        alarmEventMapper.insert(dbAlarmEvent);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAlarmEvent.getId();

        // 调用
        alarmEventService.deleteAlarmEvent(id);
       // 校验数据不存在了
       assertNull(alarmEventMapper.selectById(id));
    }

    @Test
    public void testDeleteAlarmEvent_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> alarmEventService.deleteAlarmEvent(id), ALARM_EVENT_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmEventPage() {
       // mock 数据
       AlarmEventDO dbAlarmEvent = randomPojo(AlarmEventDO.class, o -> { // 等会查询到
           o.setAlarmTime(null);
           o.setAlarmLevel(null);
           o.setAlarmType(null);
           o.setEventCode(null);
           o.setDeviceId(null);
           o.setDeviceCode(null);
           o.setStatus(null);
           o.setIsOrder(null);
           o.setIsFalse(null);
           o.setHandlerId(null);
           o.setHandleTime(null);
           o.setHandleResult(null);
           o.setAlarmAddress(null);
           o.setCreator(null);
           o.setCreateTime(null);
           o.setAlarmDesc(null);
           o.setRemarks(null);
           o.setPhotoUrl(null);
           o.setHandlePhoto(null);
           o.setFlowId(null);
           o.setOrderCode(null);
           o.setOrderType(null);
           o.setOrderName(null);
           o.setHandleUrl(null);
       });
       alarmEventMapper.insert(dbAlarmEvent);
       // 测试 alarmTime 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmTime(null)));
       // 测试 alarmLevel 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmType(null)));
       // 测试 eventCode 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setEventCode(null)));
       // 测试 deviceId 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setDeviceId(null)));
       // 测试 deviceCode 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setDeviceCode(null)));
       // 测试 status 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setStatus(null)));
       // 测试 isOrder 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setIsOrder(null)));
       // 测试 isFalse 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setIsFalse(null)));
       // 测试 handlerId 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandlerId(null)));
       // 测试 handleTime 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandleTime(null)));
       // 测试 handleResult 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandleResult(null)));
       // 测试 alarmAddress 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmAddress(null)));
       // 测试 createBy 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setCreator(null)));
       // 测试 createTime 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setCreateTime(null)));
       // 测试 alarmDesc 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmDesc(null)));
       // 测试 remarks 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setRemarks(null)));
       // 测试 photoUrl 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setPhotoUrl(null)));
       // 测试 handlePhoto 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandlePhoto(null)));
       // 测试 flowId 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setFlowId(null)));
       // 测试 orderCode 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setOrderCode(null)));
       // 测试 orderType 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setOrderType(null)));
       // 测试 orderName 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setOrderName(null)));
       // 测试 handleUrl 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandleUrl(null)));
       // 准备参数
       AlarmEventPageReqVO reqVO = new AlarmEventPageReqVO();
       reqVO.setAlarmTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setAlarmLevel(null);
       reqVO.setAlarmType(null);
       reqVO.setEventCode(null);
       reqVO.setDeviceId(null);
       reqVO.setDeviceCode(null);
       reqVO.setStatus(null);
       reqVO.setIsOrder(null);
       reqVO.setIsFalse(null);
       reqVO.setHandlerId(null);
       reqVO.setHandleTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setHandleResult(null);
       reqVO.setAlarmAddress(null);
       reqVO.setCreateBy(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setAlarmDesc(null);
       reqVO.setRemarks(null);
       reqVO.setPhotoUrl(null);
       reqVO.setHandlePhoto(null);
       reqVO.setFlowId(null);
       reqVO.setOrderCode(null);
       reqVO.setOrderType(null);
       reqVO.setOrderName(null);
       reqVO.setHandleUrl(null);

       // 调用
       PageResult<AlarmEventDO> pageResult = alarmEventService.getAlarmEventPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAlarmEvent, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmEventList() {
       // mock 数据
       AlarmEventDO dbAlarmEvent = randomPojo(AlarmEventDO.class, o -> { // 等会查询到
           o.setAlarmTime(null);
           o.setAlarmLevel(null);
           o.setAlarmType(null);
           o.setEventCode(null);
           o.setDeviceId(null);
           o.setDeviceCode(null);
           o.setStatus(null);
           o.setIsOrder(null);
           o.setIsFalse(null);
           o.setHandlerId(null);
           o.setHandleTime(null);
           o.setHandleResult(null);
           o.setAlarmAddress(null);
           o.setCreator(null);
           o.setCreateTime(null);
           o.setAlarmDesc(null);
           o.setRemarks(null);
           o.setPhotoUrl(null);
           o.setHandlePhoto(null);
           o.setFlowId(null);
           o.setOrderCode(null);
           o.setOrderType(null);
           o.setOrderName(null);
           o.setHandleUrl(null);
       });
       alarmEventMapper.insert(dbAlarmEvent);
       // 测试 alarmTime 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmTime(null)));
       // 测试 alarmLevel 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmType(null)));
       // 测试 eventCode 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setEventCode(null)));
       // 测试 deviceId 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setDeviceId(null)));
       // 测试 deviceCode 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setDeviceCode(null)));
       // 测试 status 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setStatus(null)));
       // 测试 isOrder 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setIsOrder(null)));
       // 测试 isFalse 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setIsFalse(null)));
       // 测试 handlerId 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandlerId(null)));
       // 测试 handleTime 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandleTime(null)));
       // 测试 handleResult 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandleResult(null)));
       // 测试 alarmAddress 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmAddress(null)));
       // 测试 createBy 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setCreator(null)));
       // 测试 createTime 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setCreateTime(null)));
       // 测试 alarmDesc 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setAlarmDesc(null)));
       // 测试 remarks 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setRemarks(null)));
       // 测试 photoUrl 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setPhotoUrl(null)));
       // 测试 handlePhoto 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandlePhoto(null)));
       // 测试 flowId 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setFlowId(null)));
       // 测试 orderCode 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setOrderCode(null)));
       // 测试 orderType 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setOrderType(null)));
       // 测试 orderName 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setOrderName(null)));
       // 测试 handleUrl 不匹配
       alarmEventMapper.insert(cloneIgnoreId(dbAlarmEvent, o -> o.setHandleUrl(null)));
       // 准备参数
       AlarmEventExportReqVO reqVO = new AlarmEventExportReqVO();
       reqVO.setAlarmTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setAlarmLevel(null);
       reqVO.setAlarmType(null);
       reqVO.setEventCode(null);
       reqVO.setDeviceId(null);
       reqVO.setDeviceCode(null);
       reqVO.setStatus(null);
       reqVO.setIsOrder(null);
       reqVO.setIsFalse(null);
       reqVO.setHandlerId(null);
       reqVO.setHandleTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setHandleResult(null);
       reqVO.setAlarmAddress(null);
       reqVO.setCreateBy(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setAlarmDesc(null);
       reqVO.setRemarks(null);
       reqVO.setPhotoUrl(null);
       reqVO.setHandlePhoto(null);
       reqVO.setFlowId(null);
       reqVO.setOrderCode(null);
       reqVO.setOrderType(null);
       reqVO.setOrderName(null);
       reqVO.setHandleUrl(null);

       // 调用
       List<AlarmEventDO> list = alarmEventService.getAlarmEventList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbAlarmEvent, list.get(0));
    }
    @Test
    public void testCreate_success() {
        // 准备参数
        AlarmEventCreateReqVO reqVO = randomPojo(AlarmEventCreateReqVO.class);
        reqVO.setAlarmType(randomIntegerRange(1,17));
        reqVO.setOrderType(randomIntegerRange(1,5));
        reqVO.setStatus(randomIntegerRange(1,2));
        reqVO.setHandlePhoto(String.valueOf(randomIntegerRange(1,2)));
        reqVO.setPhotoUrl(String.valueOf(randomIntegerRange(1,2)));
        //误判
        reqVO.setIsFalse(1);
        reqVO.setIsOrder(1);
        reqVO.setDevicePlace(randomIntegerRange(0,10).toString());
        // 创建流程
        String alarmEventId = alarmEventService.createAlarmEvent(reqVO);
        AlarmEventDO alarmEvent = alarmEventService.getAlarmEvent(alarmEventId);
        AlarmEventUpdateReqVO updateReqVO = new AlarmEventUpdateReqVO();
        BeanUtils.copyProperties(alarmEvent,updateReqVO);
        // 派单
        updateReqVO.setStatus(1);
        // 派单
        Set<Long> as = new HashSet<>();
        as.add(1L);
        updateReqVO.setAssignes(as);
        updateReqVO.setUserId(1L);
//        alarmEventService.updateAlarmEvent(updateReqVO);
    }
    @Test
    public void testApprove_success() {
            // 准备参数
            AlarmEventCreateReqVO reqVO = randomPojo(AlarmEventCreateReqVO.class);
            reqVO.setAlarmType(randomIntegerRange(1,17));
            reqVO.setOrderType(randomIntegerRange(1,5));
            reqVO.setStatus(randomIntegerRange(1,2));
            reqVO.setHandlePhoto(String.valueOf(randomIntegerRange(1,2)));
            reqVO.setPhotoUrl(String.valueOf(randomIntegerRange(1,2)));
            //正常
            reqVO.setIsFalse(1);
            reqVO.setIsOrder(1);
            reqVO.setDevicePlace(randomIntegerRange(0,10).toString());
            // 创建流程
            String alarmEventId = alarmEventService.createAlarmEvent(reqVO);
            AlarmEventDO alarmEvent = alarmEventService.getAlarmEvent(String.valueOf(alarmEventId));
            AlarmEventUpdateReqVO updateReqVO = new AlarmEventUpdateReqVO();
            BeanUtils.copyProperties(alarmEvent,updateReqVO);
            // 派单
            Set<Long> as = new HashSet<>();
            as.add(1L);
            updateReqVO.setAssignes(as);
            updateReqVO.setUserId(1L);
            updateReqVO.setStatus(1);
//            alarmEventService.updateAlarmEvent(updateReqVO);
            updateReqVO.setStatus(2);
//            alarmEventService.updateAlarmEvent(updateReqVO);
    }


}
