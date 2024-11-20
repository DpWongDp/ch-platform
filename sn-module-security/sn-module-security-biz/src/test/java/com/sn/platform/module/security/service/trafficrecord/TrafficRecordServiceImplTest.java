package com.sn.platform.module.security.service.trafficrecord;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.api.common.ESScrollPageResult;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import com.sn.platform.module.security.dal.mysql.trafficrecord.TrafficRecordMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.TRAFFIC_RECORD_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link TrafficRecordServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(TrafficRecordServiceImpl.class)
public class TrafficRecordServiceImplTest extends BaseDbUnitTest {

    @Resource
    private TrafficRecordServiceImpl trafficRecordService;

    @Resource
    private TrafficRecordMapper trafficRecordMapper;

    @Test
    public void testCreateTrafficRecord_success() {
        for (int i = 0; i < 10000; i++) {
            // 准备参数
            TrafficRecordCreateReqVO reqVO = randomPojo(TrafficRecordCreateReqVO.class);
            reqVO.setEventDate(null);
            reqVO.setCrossPlace(String.valueOf(randomIntegerRange(1,20)));
            reqVO.setPersonDept(String.valueOf(randomIntegerRange(1,10)));
            reqVO.setInAndOutType(randomIntegerRange(0,1));
            reqVO.setUserType(randomIntegerRange(1,10));
            // 调用
            String trafficRecordId = trafficRecordService.createTrafficRecord(reqVO);
            // 断言
            assertNotNull(trafficRecordId);
            // 校验记录的属性是否正确
            TrafficRecordDO trafficRecord = trafficRecordMapper.selectById(trafficRecordId);
//            assertPojoEquals(reqVO, trafficRecord);
        }

    }

    @Test
    public void testUpdateTrafficRecord_success() {
        // mock 数据
        TrafficRecordDO dbTrafficRecord = randomPojo(TrafficRecordDO.class);
        trafficRecordMapper.insert(dbTrafficRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        TrafficRecordUpdateReqVO reqVO = randomPojo(TrafficRecordUpdateReqVO.class, o -> {
            o.setId(dbTrafficRecord.getId()); // 设置更新的 ID
        });

        // 调用
        trafficRecordService.updateTrafficRecord(reqVO);
        // 校验是否更新正确
        TrafficRecordDO trafficRecord = trafficRecordMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, trafficRecord);
    }

    @Test
    public void testUpdateTrafficRecord_notExists() {
        // 准备参数
        TrafficRecordUpdateReqVO reqVO = randomPojo(TrafficRecordUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> trafficRecordService.updateTrafficRecord(reqVO), TRAFFIC_RECORD_NOT_EXISTS);
    }

    @Test
    public void testDeleteTrafficRecord_success() {
        // mock 数据
        TrafficRecordDO dbTrafficRecord = randomPojo(TrafficRecordDO.class);
        trafficRecordMapper.insert(dbTrafficRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbTrafficRecord.getId();

        // 调用
        trafficRecordService.deleteTrafficRecord(id);
       // 校验数据不存在了
       assertNull(trafficRecordMapper.selectById(id));
    }

    @Test
    public void testDeleteTrafficRecord_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> trafficRecordService.deleteTrafficRecord(id), TRAFFIC_RECORD_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTrafficRecordPage() {
       // mock 数据
       TrafficRecordDO dbTrafficRecord = randomPojo(TrafficRecordDO.class, o -> { // 等会查询到
           o.setEventName(null);
           o.setEventTime(null);
           o.setCrossPlace(null);
           o.setDoorName(null);
           o.setPersonName(null);
           o.setEventDate(null);
           o.setUserType(null);
           o.setInAndOutType(null);
           o.setPicUri(null);
           o.setPersonDept(null);
       });
       trafficRecordMapper.insert(dbTrafficRecord);
       // 测试 eventName 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setEventName(null)));
       // 测试 eventTime 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setEventTime(null)));
       // 测试 crossPlace 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setCrossPlace(null)));
       // 测试 doorName 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setDoorName(null)));
       // 测试 personName 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setPersonName(null)));
       // 测试 eventDate 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setEventDate(null)));
       // 测试 userType 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setUserType(null)));
       // 测试 inAndOutType 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setInAndOutType(null)));
       // 测试 picUri 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setPicUri(null)));
       // 测试 personDept 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setPersonDept(null)));
       // 准备参数
       TrafficRecordPageReqVO reqVO = new TrafficRecordPageReqVO();
       reqVO.setEventName(null);
       reqVO.setEventTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCrossPlace(null);
       reqVO.setDoorName(null);
       reqVO.setPersonName(null);
//       reqVO.setEventDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setUserType(null);
       reqVO.setInAndOutType(null);
       reqVO.setPicUri(null);
       reqVO.setPersonDept(null);

       // 调用
        ESScrollPageResult<TrafficRecordDO> pageResult = trafficRecordService.getTrafficRecordPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbTrafficRecord, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTrafficRecordList() {
       // mock 数据
       TrafficRecordDO dbTrafficRecord = randomPojo(TrafficRecordDO.class, o -> { // 等会查询到
           o.setEventName(null);
           o.setEventTime(null);
           o.setCrossPlace(null);
           o.setDoorName(null);
           o.setPersonName(null);
           o.setEventDate(null);
           o.setUserType(null);
           o.setInAndOutType(null);
           o.setPicUri(null);
           o.setPersonDept(null);
       });
       trafficRecordMapper.insert(dbTrafficRecord);
       // 测试 eventName 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setEventName(null)));
       // 测试 eventTime 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setEventTime(null)));
       // 测试 crossPlace 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setCrossPlace(null)));
       // 测试 doorName 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setDoorName(null)));
       // 测试 personName 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setPersonName(null)));
       // 测试 eventDate 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setEventDate(null)));
       // 测试 userType 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setUserType(null)));
       // 测试 inAndOutType 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setInAndOutType(null)));
       // 测试 picUri 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setPicUri(null)));
       // 测试 personDept 不匹配
       trafficRecordMapper.insert(cloneIgnoreId(dbTrafficRecord, o -> o.setPersonDept(null)));
       // 准备参数
       TrafficRecordExportReqVO reqVO = new TrafficRecordExportReqVO();
       reqVO.setEventName(null);
       reqVO.setEventTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCrossPlace(null);
       reqVO.setDoorName(null);
       reqVO.setPersonName(null);
//       reqVO.setEventDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setUserType(null);
       reqVO.setInAndOutType(null);
       reqVO.setPicUri(null);
       reqVO.setPersonDept(null);

       // 调用
       List<TrafficRecordDO> list = trafficRecordService.getTrafficRecordList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbTrafficRecord, list.get(0));
    }

}
