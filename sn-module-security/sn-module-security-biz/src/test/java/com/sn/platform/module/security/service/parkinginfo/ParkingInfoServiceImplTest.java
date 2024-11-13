package com.sn.platform.module.security.service.parkinginfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import com.sn.platform.module.security.dal.mysql.parkinginfo.ParkingInfoMapper;
import com.sn.platform.module.security.service.parkinginfo.impl.ParkingInfoServiceImpl;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PARKING_INFO_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ParkingInfoServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(ParkingInfoServiceImpl.class)
public class ParkingInfoServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ParkingInfoServiceImpl parkingInfoService;

    @Resource
    private ParkingInfoMapper parkingInfoMapper;

    @Test
    public void testCreateParkingInfo_success() {
        // 准备参数
        ParkingInfoSaveReqVO createReqVO = randomPojo(ParkingInfoSaveReqVO.class).setId(null);

        // 调用
        String parkingInfoId = parkingInfoService.createParkingInfo(createReqVO);
        // 断言
        assertNotNull(parkingInfoId);
        // 校验记录的属性是否正确
        ParkingInfoDO parkingInfo = parkingInfoMapper.selectById(parkingInfoId);
        assertPojoEquals(createReqVO, parkingInfo, "id");
    }

    @Test
    public void testUpdateParkingInfo_success() {
        // mock 数据
        ParkingInfoDO dbParkingInfo = randomPojo(ParkingInfoDO.class);
        parkingInfoMapper.insert(dbParkingInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ParkingInfoSaveReqVO updateReqVO = randomPojo(ParkingInfoSaveReqVO.class, o -> {
            o.setId(dbParkingInfo.getId()); // 设置更新的 ID
        });

        // 调用
        parkingInfoService.updateParkingInfo(updateReqVO);
        // 校验是否更新正确
        ParkingInfoDO parkingInfo = parkingInfoMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, parkingInfo);
    }

    @Test
    public void testUpdateParkingInfo_notExists() {
        // 准备参数
        ParkingInfoSaveReqVO updateReqVO = randomPojo(ParkingInfoSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> parkingInfoService.updateParkingInfo(updateReqVO), PARKING_INFO_NOT_EXISTS);
    }

    @Test
    public void testDeleteParkingInfo_success() {
        // mock 数据
        ParkingInfoDO dbParkingInfo = randomPojo(ParkingInfoDO.class);
        parkingInfoMapper.insert(dbParkingInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbParkingInfo.getId();

        // 调用
        parkingInfoService.deleteParkingInfo(id);
       // 校验数据不存在了
       assertNull(parkingInfoMapper.selectById(id));
    }

    @Test
    public void testDeleteParkingInfo_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> parkingInfoService.deleteParkingInfo(id), PARKING_INFO_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetParkingInfoPage() {
       // mock 数据
       ParkingInfoDO dbParkingInfo = randomPojo(ParkingInfoDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setCode(null);
           o.setThirdId(null);
           o.setTotalSpace(null);
           o.setRemainSpace(null);
           o.setTotalBookSpace(null);
           o.setRemainBookSpace(null);
           o.setStatus(null);
           o.setCreateTime(null);
       });
       parkingInfoMapper.insert(dbParkingInfo);
       // 测试 name 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setName(null)));
       // 测试 code 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setCode(null)));
       // 测试 thirdId 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setThirdId(null)));
       // 测试 totalSpace 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setTotalSpace(null)));
       // 测试 remainSpace 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setRemainSpace(null)));
       // 测试 totalBookSpace 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setTotalBookSpace(null)));
       // 测试 remainBookSpace 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setRemainBookSpace(null)));
       // 测试 status 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setStatus(null)));
       // 测试 createTime 不匹配
       parkingInfoMapper.insert(cloneIgnoreId(dbParkingInfo, o -> o.setCreateTime(null)));
       // 准备参数
       ParkingInfoPageReqVO reqVO = new ParkingInfoPageReqVO();
       reqVO.setName(null);
       reqVO.setCode(null);
       reqVO.setThirdId(null);
       reqVO.setTotalSpace(null);
       reqVO.setRemainSpace(null);
       reqVO.setTotalBookSpace(null);
       reqVO.setRemainBookSpace(null);
       reqVO.setStatus(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ParkingInfoDO> pageResult = parkingInfoService.getParkingInfoPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbParkingInfo, pageResult.getList().get(0));
    }

}