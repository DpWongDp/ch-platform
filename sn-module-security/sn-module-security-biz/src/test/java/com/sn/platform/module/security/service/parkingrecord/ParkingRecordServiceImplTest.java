package com.sn.platform.module.security.service.parkingrecord;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.security.controller.admin.parkingrecord.vo.*;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.dal.mysql.parkingrecord.ParkingRecordMapper;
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
 * {@link ParkingRecordServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(ParkingRecordServiceImpl.class)
public class ParkingRecordServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ParkingRecordServiceImpl parkingRecordService;

    @Resource
    private ParkingRecordMapper parkingRecordMapper;

    @Test
    public void testCreateParkingRecord_success() {
        // 准备参数
        ParkingRecordSaveReqVO createReqVO = randomPojo(ParkingRecordSaveReqVO.class).setId(null);

        // 调用
        String parkingRecordId = parkingRecordService.createParkingRecord(createReqVO);
        // 断言
        assertNotNull(parkingRecordId);
        // 校验记录的属性是否正确
        ParkingRecordDO parkingRecord = parkingRecordMapper.selectById(parkingRecordId);
        assertPojoEquals(createReqVO, parkingRecord, "id");
    }

    @Test
    public void testUpdateParkingRecord_success() {
        // mock 数据
        ParkingRecordDO dbParkingRecord = randomPojo(ParkingRecordDO.class);
        parkingRecordMapper.insert(dbParkingRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ParkingRecordSaveReqVO updateReqVO = randomPojo(ParkingRecordSaveReqVO.class, o -> {
            o.setId(dbParkingRecord.getId()); // 设置更新的 ID
        });

        // 调用
        parkingRecordService.updateParkingRecord(updateReqVO);
        // 校验是否更新正确
        ParkingRecordDO parkingRecord = parkingRecordMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, parkingRecord);
    }

    @Test
    public void testUpdateParkingRecord_notExists() {
        // 准备参数
        ParkingRecordSaveReqVO updateReqVO = randomPojo(ParkingRecordSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> parkingRecordService.updateParkingRecord(updateReqVO), PARKING_RECORD_NOT_EXISTS);
    }

    @Test
    public void testDeleteParkingRecord_success() {
        // mock 数据
        ParkingRecordDO dbParkingRecord = randomPojo(ParkingRecordDO.class);
        parkingRecordMapper.insert(dbParkingRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbParkingRecord.getId();

        // 调用
        parkingRecordService.deleteParkingRecord(id);
       // 校验数据不存在了
       assertNull(parkingRecordMapper.selectById(id));
    }

    @Test
    public void testDeleteParkingRecord_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> parkingRecordService.deleteParkingRecord(id), PARKING_RECORD_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetParkingRecordPage() {
       // mock 数据
       ParkingRecordDO dbParkingRecord = randomPojo(ParkingRecordDO.class, o -> { // 等会查询到
           o.setParkName(null);
           o.setParkCode(null);
           o.setCarNumber(null);
           o.setCarType(null);
           o.setInTime(null);
           o.setInCarPhoto(null);
           o.setInAccessLocation(null);
           o.setOutTime(null);
           o.setOutCarPhoto(null);
           o.setOutAccessLocation(null);
           o.setCreateTime(null);
       });
       parkingRecordMapper.insert(dbParkingRecord);
       // 测试 parkName 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setParkName(null)));
       // 测试 parkCode 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setParkCode(null)));
       // 测试 carNumber 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setCarNumber(null)));
       // 测试 carType 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setCarType(null)));
       // 测试 inTime 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setInTime(null)));
       // 测试 inCarPhoto 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setInCarPhoto(null)));
       // 测试 inAccessLocation 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setInAccessLocation(null)));
       // 测试 outTime 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setOutTime(null)));
       // 测试 outCarPhoto 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setOutCarPhoto(null)));
       // 测试 outAccessLocation 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setOutAccessLocation(null)));
       // 测试 createTime 不匹配
       parkingRecordMapper.insert(cloneIgnoreId(dbParkingRecord, o -> o.setCreateTime(null)));
       // 准备参数
       ParkingRecordPageReqVO reqVO = new ParkingRecordPageReqVO();
       reqVO.setParkName(null);
       reqVO.setParkCode(null);
       reqVO.setCarNumber(null);
       reqVO.setCarType(null);
       reqVO.setInTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setInCarPhoto(null);
       reqVO.setInAccessLocation(null);
       reqVO.setOutTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setOutCarPhoto(null);
       reqVO.setOutAccessLocation(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ParkingRecordDO> pageResult = parkingRecordService.getParkingRecordPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbParkingRecord, pageResult.getList().get(0));
    }

}