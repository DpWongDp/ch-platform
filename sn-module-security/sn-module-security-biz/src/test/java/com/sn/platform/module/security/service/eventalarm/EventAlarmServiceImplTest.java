package com.sn.platform.module.security.service.eventalarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.security.dal.mysql.eventalarm.EventAlarmMapper;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.Optional;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.EVENT_ALARM_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link EventAlarmServiceImpl} 的单元测试类
 *
 * @author 系统管理员
 */
@SpringBootTest
@Import(EventAlarmServiceImpl.class)
public class EventAlarmServiceImplTest {

    @Resource
    private EventAlarmServiceImpl eventAlarmService;

    @Resource
    private EventAlarmMapper eventAlarmMapper;

    @Test
    public void testCreateEventAlarm_success() {
        // 准备参数
        EventAlarmSaveReqVO createReqVO = randomPojo(EventAlarmSaveReqVO.class).setId(null);
        createReqVO.setIsOrder(0);
        // 填充必要字段
        createReqVO.setAlarmTime(Optional.ofNullable(createReqVO.getAlarmTime()).orElse(LocalDateTimeUtils.now()));
        createReqVO.setStatus(AlarmRecordStatusEnum.confirmed.getCode());
        createReqVO.setIsOrder(0);
        createReqVO.setIsFalse(1);
        // 调用
        String eventAlarmId = eventAlarmService.createEventAlarm(createReqVO);
        // 断言
        assertNotNull(eventAlarmId);
        // 校验记录的属性是否正确
        EventAlarmDO eventAlarm = eventAlarmMapper.selectById(eventAlarmId);
        assertPojoEquals(createReqVO, eventAlarm, "id");
    }

    @Test
    public void testUpdateEventAlarm_success() {
        // mock 数据
        EventAlarmDO dbEventAlarm = randomPojo(EventAlarmDO.class);
        eventAlarmMapper.insert(dbEventAlarm);// @Sql: 先插入出一条存在的数据
        // 准备参数
        EventAlarmSaveReqVO updateReqVO = randomPojo(EventAlarmSaveReqVO.class, o -> {
            o.setId(dbEventAlarm.getId()); // 设置更新的 ID
        });

        // 调用
        eventAlarmService.updateEventAlarm(updateReqVO);
        // 校验是否更新正确
        EventAlarmDO eventAlarm = eventAlarmMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, eventAlarm);
    }

    @Test
    public void testUpdateEventAlarm_notExists() {
        // 准备参数
        EventAlarmSaveReqVO updateReqVO = randomPojo(EventAlarmSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> eventAlarmService.updateEventAlarm(updateReqVO), EVENT_ALARM_NOT_EXISTS);
    }

    @Test
    public void testDeleteEventAlarm_success() {
        // mock 数据
        EventAlarmDO dbEventAlarm = randomPojo(EventAlarmDO.class);
        eventAlarmMapper.insert(dbEventAlarm);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbEventAlarm.getId();

        // 调用
        eventAlarmService.deleteEventAlarm(id);
       // 校验数据不存在了
       assertNull(eventAlarmMapper.selectById(id));
    }

    @Test
    public void testDeleteEventAlarm_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> eventAlarmService.deleteEventAlarm(id), EVENT_ALARM_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled
    public void testGetEventAlarmPage() {
       // mock 数据
       EventAlarmDO dbEventAlarm = randomPojo(EventAlarmDO.class, o -> { // 等会查询到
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
           o.setHandleSuggestion(null);
           o.setAlarmAddress(null);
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
           o.setDevicePlace(null);
           o.setVideoBackUrl(null);
           o.setDeviceNameEn(null);
           o.setDealType(null);
           o.setDeviceName(null);
           o.setDevicePlaceId(null);
           o.setAlarmRules(null);
           o.setRelatedProcesses(null);
           o.setTriggerAttr(null);
           o.setTriggerName(null);
           o.setAttrUnit(null);
           o.setAlarmValue(null);
           o.setTriggerCon(null);
           o.setPlatConfirm(null);
           o.setDtConfirm(null);
           o.setDeAlarmType(null);
           o.setDeviceProductId(null);
           o.setDeviceProductName(null);
           o.setRuleId(null);
       });
       eventAlarmMapper.insert(dbEventAlarm);
       // 测试 alarmTime 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmTime(null)));
       // 测试 alarmLevel 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmType(null)));
       // 测试 eventCode 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setEventCode(null)));
       // 测试 deviceId 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeviceId(null)));
       // 测试 deviceCode 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeviceCode(null)));
       // 测试 status 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setStatus(null)));
       // 测试 isOrder 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setIsOrder(null)));
       // 测试 isFalse 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setIsFalse(null)));
       // 测试 handlerId 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setHandlerId(null)));
       // 测试 handleTime 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setHandleTime(null)));
       // 测试 handleResult 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setHandleResult(null)));
       // 测试 handleSuggestion 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setHandleSuggestion(null)));
       // 测试 alarmAddress 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmAddress(null)));
       // 测试 createTime 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setCreateTime(null)));
       // 测试 alarmDesc 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmDesc(null)));
       // 测试 remarks 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setRemarks(null)));
       // 测试 photoUrl 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setPhotoUrl(null)));
       // 测试 handlePhoto 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setHandlePhoto(null)));
       // 测试 flowId 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setFlowId(null)));
       // 测试 orderCode 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setOrderCode(null)));
       // 测试 orderType 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setOrderType(null)));
       // 测试 orderName 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setOrderName(null)));
       // 测试 handleUrl 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setHandleUrl(null)));
       // 测试 deviceSpace 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDevicePlace(null)));
       // 测试 videoBackUrl 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setVideoBackUrl(null)));
       // 测试 deviceNameEn 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeviceNameEn(null)));
       // 测试 dealType 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDealType(null)));
       // 测试 deviceName 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeviceName(null)));
       // 测试 deviceSpaceId 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDevicePlaceId(null)));
       // 测试 alarmName 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmRules(null)));
       // 测试 relatedProcesses 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setRelatedProcesses(null)));
       // 测试 triggerAttr 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setTriggerAttr(null)));
       // 测试 triggerName 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setTriggerName(null)));
       // 测试 attrUnit 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAttrUnit(null)));
       // 测试 alarmValue 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setAlarmValue(null)));
       // 测试 triggerCon 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setTriggerCon(null)));
       // 测试 platConfirm 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setPlatConfirm(null)));
       // 测试 dtConfirm 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDtConfirm(null)));
       // 测试 deAlarmType 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeAlarmType(null)));
       // 测试 deviceProductId 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeviceProductId(null)));
       // 测试 deviceProductName 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setDeviceProductName(null)));
       // 测试 ruleId 不匹配
       eventAlarmMapper.insert(cloneIgnoreId(dbEventAlarm, o -> o.setRuleId(null)));
       // 准备参数
       EventAlarmPageReqVO reqVO = new EventAlarmPageReqVO();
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
       reqVO.setHandleSuggestion(null);
       reqVO.setAlarmAddress(null);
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
       reqVO.setDevicePlace(null);
       reqVO.setVideoBackUrl(null);
       reqVO.setDeviceNameEn(null);
       reqVO.setDealType(null);
       reqVO.setDeviceName(null);
       reqVO.setDevicePlaceId(null);
       reqVO.setAlarmRules(null);
       reqVO.setRelatedProcesses(null);
       reqVO.setTriggerAttr(null);
       reqVO.setTriggerName(null);
       reqVO.setAttrUnit(null);
       reqVO.setAlarmValue(null);
       reqVO.setTriggerCon(null);
       reqVO.setPlatConfirm(null);
       reqVO.setDtConfirm(null);
       reqVO.setDeAlarmType(null);
       reqVO.setDeviceProductId(null);
       reqVO.setDeviceProductName(null);
       reqVO.setRuleId(null);

       // 调用
       PageResult<EventAlarmDO> pageResult = eventAlarmService.getEventAlarmPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbEventAlarm, pageResult.getList().get(0));
    }

}