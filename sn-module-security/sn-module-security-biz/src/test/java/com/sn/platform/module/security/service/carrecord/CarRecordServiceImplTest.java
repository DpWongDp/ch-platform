package com.sn.platform.module.security.service.carrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import com.sn.platform.module.security.dal.mysql.carrecord.CarRecordMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.CAR_RECORD_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link CarRecordServiceImpl} 的单元测试类
 *
 * @author ZHH
 */
@Import(CarRecordServiceImpl.class)
public class CarRecordServiceImplTest extends BaseDbUnitTest {

    @Resource
    private CarRecordServiceImpl carRecordService;

    @Resource
    private CarRecordMapper carRecordMapper;

    @Test
    public void testCreateCarRecord_success() {
        // 准备参数
        CarRecordCreateReqVO reqVO = randomPojo(CarRecordCreateReqVO.class);

        // 调用
        Long carRecordId = carRecordService.createCarRecord(reqVO);
        // 断言
        assertNotNull(carRecordId);
        // 校验记录的属性是否正确
        CarRecordDO carRecord = carRecordMapper.selectById(carRecordId);
        assertPojoEquals(reqVO, carRecord);
    }

    @Test
    public void testUpdateCarRecord_success() {
        // mock 数据
        CarRecordDO dbCarRecord = randomPojo(CarRecordDO.class);
        carRecordMapper.insert(dbCarRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        CarRecordUpdateReqVO reqVO = randomPojo(CarRecordUpdateReqVO.class, o -> {
            o.setId(dbCarRecord.getId()); // 设置更新的 ID
        });

        // 调用
        carRecordService.updateCarRecord(reqVO);
        // 校验是否更新正确
        CarRecordDO carRecord = carRecordMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, carRecord);
    }

    @Test
    public void testUpdateCarRecord_notExists() {
        // 准备参数
        CarRecordUpdateReqVO reqVO = randomPojo(CarRecordUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> carRecordService.updateCarRecord(reqVO), CAR_RECORD_NOT_EXISTS);
    }

    @Test
    public void testDeleteCarRecord_success() {
        // mock 数据
        CarRecordDO dbCarRecord = randomPojo(CarRecordDO.class);
        carRecordMapper.insert(dbCarRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbCarRecord.getId();

        // 调用
        carRecordService.deleteCarRecord(id);
       // 校验数据不存在了
       assertNull(carRecordMapper.selectById(id));
    }

    @Test
    public void testDeleteCarRecord_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> carRecordService.deleteCarRecord(id), CAR_RECORD_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCarRecordPage() {
       // mock 数据
       CarRecordDO dbCarRecord = randomPojo(CarRecordDO.class, o -> { // 等会查询到
           o.setCrossRecordSyscode(null);
           o.setParkSyscode(null);
           o.setParkName(null);
           o.setEntranceSyscode(null);
           o.setEntranceName(null);
           o.setRoadwaySyscode(null);
           o.setRoadwayName(null);
           o.setVehicleOut(null);
           o.setReleaseMode(null);
           o.setReleaseResult(null);
           o.setReleaseWay(null);
           o.setReleaseReason(null);
           o.setPlateNo(null);
           o.setCardNo(null);
           o.setVehicleColor(null);
           o.setVehicleType(null);
           o.setPlateColor(null);
           o.setPlateType(null);
           o.setCarCategory(null);
           o.setCarCategoryName(null);
           o.setVehiclePicUri(null);
           o.setPlateNoPicUri(null);
           o.setFacePicUri(null);
           o.setAswSyscode(null);
           o.setCrossTime(null);
           o.setCreateTime(null);
       });
       carRecordMapper.insert(dbCarRecord);
       // 测试 crossRecordSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCrossRecordSyscode(null)));
       // 测试 parkSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setParkSyscode(null)));
       // 测试 parkName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setParkName(null)));
       // 测试 entranceSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setEntranceSyscode(null)));
       // 测试 entranceName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setEntranceName(null)));
       // 测试 roadwaySyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setRoadwaySyscode(null)));
       // 测试 roadwayName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setRoadwayName(null)));
       // 测试 vehicleOut 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehicleOut(null)));
       // 测试 releaseMode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseMode(null)));
       // 测试 releaseResult 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseResult(null)));
       // 测试 releaseWay 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseWay(null)));
       // 测试 releaseReason 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseReason(null)));
       // 测试 plateNo 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateNo(null)));
       // 测试 cardNo 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCardNo(null)));
       // 测试 vehicleColor 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehicleColor(null)));
       // 测试 vehicleType 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehicleType(null)));
       // 测试 plateColor 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateColor(null)));
       // 测试 plateType 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateType(null)));
       // 测试 carCategory 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCarCategory(null)));
       // 测试 carCategoryName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCarCategoryName(null)));
       // 测试 vehiclePicUri 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehiclePicUri(null)));
       // 测试 plateNoPicUri 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateNoPicUri(null)));
       // 测试 facePicUri 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setFacePicUri(null)));
       // 测试 aswSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setAswSyscode(null)));
       // 测试 crossTime 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCrossTime(null)));
       // 测试 createTime 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCreateTime(null)));
       // 准备参数
       CarRecordPageReqVO reqVO = new CarRecordPageReqVO();
       reqVO.setCrossRecordSyscode(null);
       reqVO.setParkSyscode(null);
       reqVO.setParkName(null);
       reqVO.setEntranceSyscode(null);
       reqVO.setEntranceName(null);
       reqVO.setRoadwaySyscode(null);
       reqVO.setRoadwayName(null);
       reqVO.setVehicleOut(null);
       reqVO.setReleaseMode(null);
       reqVO.setReleaseResult(null);
       reqVO.setReleaseWay(null);
       reqVO.setReleaseReason(null);
       reqVO.setPlateNo(null);
       reqVO.setCardNo(null);
       reqVO.setVehicleColor(null);
       reqVO.setVehicleType(null);
       reqVO.setPlateColor(null);
       reqVO.setPlateType(null);
       reqVO.setCarCategory(null);
       reqVO.setCarCategoryName(null);
       reqVO.setVehiclePicUri(null);
       reqVO.setPlateNoPicUri(null);
       reqVO.setFacePicUri(null);
       reqVO.setAswSyscode(null);
       reqVO.setCrossTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<CarRecordDO> pageResult = carRecordService.getCarRecordPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbCarRecord, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCarRecordList() {
       // mock 数据
       CarRecordDO dbCarRecord = randomPojo(CarRecordDO.class, o -> { // 等会查询到
           o.setCrossRecordSyscode(null);
           o.setParkSyscode(null);
           o.setParkName(null);
           o.setEntranceSyscode(null);
           o.setEntranceName(null);
           o.setRoadwaySyscode(null);
           o.setRoadwayName(null);
           o.setVehicleOut(null);
           o.setReleaseMode(null);
           o.setReleaseResult(null);
           o.setReleaseWay(null);
           o.setReleaseReason(null);
           o.setPlateNo(null);
           o.setCardNo(null);
           o.setVehicleColor(null);
           o.setVehicleType(null);
           o.setPlateColor(null);
           o.setPlateType(null);
           o.setCarCategory(null);
           o.setCarCategoryName(null);
           o.setVehiclePicUri(null);
           o.setPlateNoPicUri(null);
           o.setFacePicUri(null);
           o.setAswSyscode(null);
           o.setCrossTime(null);
           o.setCreateTime(null);
       });
       carRecordMapper.insert(dbCarRecord);
       // 测试 crossRecordSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCrossRecordSyscode(null)));
       // 测试 parkSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setParkSyscode(null)));
       // 测试 parkName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setParkName(null)));
       // 测试 entranceSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setEntranceSyscode(null)));
       // 测试 entranceName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setEntranceName(null)));
       // 测试 roadwaySyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setRoadwaySyscode(null)));
       // 测试 roadwayName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setRoadwayName(null)));
       // 测试 vehicleOut 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehicleOut(null)));
       // 测试 releaseMode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseMode(null)));
       // 测试 releaseResult 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseResult(null)));
       // 测试 releaseWay 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseWay(null)));
       // 测试 releaseReason 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setReleaseReason(null)));
       // 测试 plateNo 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateNo(null)));
       // 测试 cardNo 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCardNo(null)));
       // 测试 vehicleColor 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehicleColor(null)));
       // 测试 vehicleType 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehicleType(null)));
       // 测试 plateColor 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateColor(null)));
       // 测试 plateType 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateType(null)));
       // 测试 carCategory 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCarCategory(null)));
       // 测试 carCategoryName 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCarCategoryName(null)));
       // 测试 vehiclePicUri 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setVehiclePicUri(null)));
       // 测试 plateNoPicUri 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setPlateNoPicUri(null)));
       // 测试 facePicUri 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setFacePicUri(null)));
       // 测试 aswSyscode 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setAswSyscode(null)));
       // 测试 crossTime 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCrossTime(null)));
       // 测试 createTime 不匹配
       carRecordMapper.insert(cloneIgnoreId(dbCarRecord, o -> o.setCreateTime(null)));
       // 准备参数
       CarRecordExportReqVO reqVO = new CarRecordExportReqVO();
       reqVO.setCrossRecordSyscode(null);
       reqVO.setParkSyscode(null);
       reqVO.setParkName(null);
       reqVO.setEntranceSyscode(null);
       reqVO.setEntranceName(null);
       reqVO.setRoadwaySyscode(null);
       reqVO.setRoadwayName(null);
       reqVO.setVehicleOut(null);
       reqVO.setReleaseMode(null);
       reqVO.setReleaseResult(null);
       reqVO.setReleaseWay(null);
       reqVO.setReleaseReason(null);
       reqVO.setPlateNo(null);
       reqVO.setCardNo(null);
       reqVO.setVehicleColor(null);
       reqVO.setVehicleType(null);
       reqVO.setPlateColor(null);
       reqVO.setPlateType(null);
       reqVO.setCarCategory(null);
       reqVO.setCarCategoryName(null);
       reqVO.setVehiclePicUri(null);
       reqVO.setPlateNoPicUri(null);
       reqVO.setFacePicUri(null);
       reqVO.setAswSyscode(null);
       reqVO.setCrossTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<CarRecordDO> list = carRecordService.getCarRecordList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbCarRecord, list.get(0));
    }

}
