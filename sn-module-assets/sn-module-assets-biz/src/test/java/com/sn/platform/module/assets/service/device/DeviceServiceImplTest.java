package com.sn.platform.module.assets.service.device;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DevicePageReqVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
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
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.DEVICE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DeviceServiceImpl} 的单元测试类
 *
 * @author lidongming
 */
@Import(DeviceServiceImpl.class)
public class DeviceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private DeviceServiceImpl deviceService;

    @Resource
    private DeviceMapper deviceMapper;

    @Test
    public void testCreateDevice_success() throws Exception {
        // 准备参数
        DeviceCreateReqVO reqVO = randomPojo(DeviceCreateReqVO.class);

        // 调用
        Long deviceId = deviceService.createDevice(reqVO);
        // 断言
        assertNotNull(deviceId);
        // 校验记录的属性是否正确
        DeviceDO device = deviceMapper.selectById(deviceId);
        assertPojoEquals(reqVO, device);
    }

    @Test
    public void testUpdateDevice_success() throws Exception {
        // mock 数据
        DeviceDO dbDevice = randomPojo(DeviceDO.class);
        deviceMapper.insert(dbDevice);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DeviceUpdateReqVO reqVO = randomPojo(DeviceUpdateReqVO.class, o -> {
            o.setId(Long.valueOf(dbDevice.getId())); // 设置更新的 ID
        });

        // 调用
        deviceService.updateDevice(reqVO);
        // 校验是否更新正确
        DeviceDO device = deviceMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, device);
    }

    @Test
    public void testUpdateDevice_notExists() {
        // 准备参数
        DeviceUpdateReqVO reqVO = randomPojo(DeviceUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceService.updateDevice(reqVO), DEVICE_NOT_EXISTS);
    }

    @Test
    public void testDeleteDevice_success() {
        // mock 数据
        DeviceDO dbDevice = randomPojo(DeviceDO.class);
        deviceMapper.insert(dbDevice);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = Long.valueOf(dbDevice.getId());

        // 调用
        deviceService.deleteDevice(id);
       // 校验数据不存在了
       assertNull(deviceMapper.selectById(id));
    }

    @Test
    public void testDeleteDevice_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceService.deleteDevice(id), DEVICE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDevicePage() {
       // mock 数据
       DeviceDO dbDevice = randomPojo(DeviceDO.class, o -> { // 等会查询到
           o.setDeviceName(null);
           o.setDeviceCode(null);
           o.setThirdId(null);
           o.setDeviceType(null);
           o.setDeriveMetadata(null);
           o.setProductId(null);
           o.setProductName(null);
           o.setParentId(null);
           o.setState(null);
           o.setPhotoUrl(null);
           o.setQrcodeUrl(null);
           o.setBrands(null);
           o.setModel(null);
           o.setGeoPoint(null);
           o.setSpec(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       deviceMapper.insert(dbDevice);
       // 测试 deviceName 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeviceName(null)));
       // 测试 deviceCode 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeviceCode(null)));
       // 测试 thirdId 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setThirdId(null)));
       // 测试 deviceType 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeviceType(null)));
       // 测试 deriveMetadata 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeriveMetadata(null)));
       // 测试 productId 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setProductId(null)));
       // 测试 productName 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setProductName(null)));
       // 测试 parentId 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setParentId(null)));
       // 测试 state 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setState(null)));
       // 测试 photoUrl 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setPhotoUrl(null)));
       // 测试 qrcodeUrl 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setQrcodeUrl(null)));
       // 测试 brands 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setBrands(null)));
       // 测试 model 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setModel(null)));
       // 测试 geoPoint 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setGeoPoint(null)));
       // 测试 spec 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setSpec(null)));
       // 测试 description 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setCreateTime(null)));
       // 准备参数
       DevicePageReqVO reqVO = new DevicePageReqVO();
       reqVO.setDeviceName(null);
       reqVO.setDeviceCode(null);
       reqVO.setThirdId(null);
       reqVO.setDeviceType(null);
       reqVO.setDeriveMetadata(null);
       reqVO.setProductId(null);
       reqVO.setProductName(null);
       reqVO.setParentId(null);
       reqVO.setState(null);
       reqVO.setPhotoUrl(null);
       reqVO.setQrcodeUrl(null);
       reqVO.setBrands(null);
       reqVO.setModel(null);
       reqVO.setGeoPoint(null);
       reqVO.setSpec(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<DeviceDO> pageResult = deviceService.getDevicePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDevice, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceList() {
        // mock 数据
        DeviceDO dbDevice = randomPojo(DeviceDO.class, o -> { // 等会查询到
            o.setDeviceName(null);
            o.setDeviceCode(null);
            o.setThirdId(null);
            o.setDeviceType(null);
            o.setDeriveMetadata(null);
            o.setProductId(null);
            o.setProductName(null);
            o.setParentId(null);
            o.setState(null);
            o.setPhotoUrl(null);
            o.setQrcodeUrl(null);
            o.setBrands(null);
            o.setModel(null);
            o.setGeoPoint(null);
            o.setSpec(null);
            o.setDescription(null);
            o.setCreateTime(null);
        });
        deviceMapper.insert(dbDevice);
        // 测试 deviceName 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeviceName(null)));
        // 测试 deviceCode 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeviceCode(null)));
        // 测试 thirdId 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setThirdId(null)));
        // 测试 deviceType 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeviceType(null)));
        // 测试 deriveMetadata 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDeriveMetadata(null)));
        // 测试 productId 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setProductId(null)));
        // 测试 productName 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setProductName(null)));
        // 测试 parentId 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setParentId(null)));
        // 测试 state 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setState(null)));
        // 测试 photoUrl 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setPhotoUrl(null)));
        // 测试 qrcodeUrl 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setQrcodeUrl(null)));
        // 测试 brands 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setBrands(null)));
        // 测试 model 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setModel(null)));
        // 测试 geoPoint 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setGeoPoint(null)));
        // 测试 spec 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setSpec(null)));
        // 测试 description 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setDescription(null)));
        // 测试 createTime 不匹配
        deviceMapper.insert(cloneIgnoreId(dbDevice, o -> o.setCreateTime(null)));
        // 准备参数
        DeviceExportReqVO reqVO = new DeviceExportReqVO();
        reqVO.setDeviceName(null);
        reqVO.setDeviceCode(null);
        reqVO.setThirdId(null);
        reqVO.setDeviceType(null);
        reqVO.setDeriveMetadata(null);
        reqVO.setProductId(null);
        reqVO.setProductName(null);
        reqVO.setParentId(null);
        reqVO.setState(null);
        reqVO.setPhotoUrl(null);
        reqVO.setQrcodeUrl(null);
        reqVO.setBrands(null);
        reqVO.setModel(null);
        reqVO.setGeoPoint(null);
        reqVO.setSpec(null);
        reqVO.setDescription(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<DeviceDO> list = deviceService.getDeviceList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbDevice, list.get(0));
    }

}
