package com.sn.platform.module.rules.service.techniquedevice;

import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDevicePageReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import com.sn.platform.module.rules.dal.mysql.techniquedevice.TechniqueDeviceMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.TECHNIQUE_DEVICE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link TechniqueDeviceServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(TechniqueDeviceServiceImpl.class)
public class TechniqueDeviceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private TechniqueDeviceServiceImpl techniqueDeviceService;

    @Resource
    private TechniqueDeviceMapper techniqueDeviceMapper;

    @Test
    public void testCreateTechniqueDevice_success() {
        // 准备参数
        TechniqueDeviceCreateReqVO reqVO = randomPojo(TechniqueDeviceCreateReqVO.class);

        // 调用
        String techniqueDeviceId = techniqueDeviceService.createTechniqueDevice(reqVO);
        // 断言
        assertNotNull(techniqueDeviceId);
        // 校验记录的属性是否正确
        TechniqueDeviceDO techniqueDevice = techniqueDeviceMapper.selectById(techniqueDeviceId);
        assertPojoEquals(reqVO, techniqueDevice);
    }

    @Test
    public void testUpdateTechniqueDevice_success() {
        // mock 数据
        TechniqueDeviceDO dbTechniqueDevice = randomPojo(TechniqueDeviceDO.class);
        techniqueDeviceMapper.insert(dbTechniqueDevice);// @Sql: 先插入出一条存在的数据
        // 准备参数
        TechniqueDeviceUpdateReqVO reqVO = randomPojo(TechniqueDeviceUpdateReqVO.class, o -> {
            o.setId(dbTechniqueDevice.getId()); // 设置更新的 ID
        });

        // 调用
        techniqueDeviceService.updateTechniqueDevice(reqVO);
        // 校验是否更新正确
        TechniqueDeviceDO techniqueDevice = techniqueDeviceMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, techniqueDevice);
    }

    @Test
    public void testUpdateTechniqueDevice_notExists() {
        // 准备参数
        TechniqueDeviceUpdateReqVO reqVO = randomPojo(TechniqueDeviceUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> techniqueDeviceService.updateTechniqueDevice(reqVO), TECHNIQUE_DEVICE_NOT_EXISTS);
    }

    @Test
    public void testDeleteTechniqueDevice_success() {
        // mock 数据
        TechniqueDeviceDO dbTechniqueDevice = randomPojo(TechniqueDeviceDO.class);
        techniqueDeviceMapper.insert(dbTechniqueDevice);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbTechniqueDevice.getId();

        // 调用
        techniqueDeviceService.deleteTechniqueDevice(id);
       // 校验数据不存在了
       assertNull(techniqueDeviceMapper.selectById(id));
    }

    @Test
    public void testDeleteTechniqueDevice_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> techniqueDeviceService.deleteTechniqueDevice(id), TECHNIQUE_DEVICE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTechniqueDevicePage() {
       // mock 数据
       TechniqueDeviceDO dbTechniqueDevice = randomPojo(TechniqueDeviceDO.class, o -> { // 等会查询到
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setDeviceId(null);
           o.setDeviceCode(null);
           o.setAttributeId(null);
           o.setAttributeCode(null);
           o.setAttributeName(null);
           o.setDeviceDataType(null);
           o.setUnit(null);
           o.setAttribute(null);
       });
       techniqueDeviceMapper.insert(dbTechniqueDevice);
       // 测试 planDetailCode 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setPlanDetailName(null)));
       // 测试 deviceId 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setDeviceId(null)));
       // 测试 deviceCode 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setDeviceCode(null)));
       // 测试 attributeId 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttributeId(null)));
       // 测试 attributeCode 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttributeCode(null)));
       // 测试 attributeName 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttributeName(null)));
       // 测试 deviceDataType 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setDeviceDataType(null)));
       // 测试 unit 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setUnit(null)));
       // 测试 attribute 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttribute(null)));
       // 准备参数
       TechniqueDevicePageReqVO reqVO = new TechniqueDevicePageReqVO();
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setDeviceId(null);
       reqVO.setDeviceCode(null);
       reqVO.setAttributeId(null);
       reqVO.setAttributeCode(null);
       reqVO.setAttributeName(null);
       reqVO.setDeviceDataType(null);
       reqVO.setUnit(null);
       reqVO.setAttribute(null);

       // 调用
       PageResult<TechniqueDeviceDO> pageResult = techniqueDeviceService.getTechniqueDevicePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbTechniqueDevice, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTechniqueDeviceList() {
       // mock 数据
       TechniqueDeviceDO dbTechniqueDevice = randomPojo(TechniqueDeviceDO.class, o -> { // 等会查询到
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setDeviceId(null);
           o.setDeviceCode(null);
           o.setAttributeId(null);
           o.setAttributeCode(null);
           o.setAttributeName(null);
           o.setDeviceDataType(null);
           o.setUnit(null);
           o.setAttribute(null);
       });
       techniqueDeviceMapper.insert(dbTechniqueDevice);
       // 测试 planDetailCode 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setPlanDetailName(null)));
       // 测试 deviceId 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setDeviceId(null)));
       // 测试 deviceCode 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setDeviceCode(null)));
       // 测试 attributeId 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttributeId(null)));
       // 测试 attributeCode 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttributeCode(null)));
       // 测试 attributeName 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttributeName(null)));
       // 测试 deviceDataType 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setDeviceDataType(null)));
       // 测试 unit 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setUnit(null)));
       // 测试 attribute 不匹配
       techniqueDeviceMapper.insert(cloneIgnoreId(dbTechniqueDevice, o -> o.setAttribute(null)));
       // 准备参数
       TechniqueDeviceExportReqVO reqVO = new TechniqueDeviceExportReqVO();
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setDeviceId(null);
       reqVO.setDeviceCode(null);
       reqVO.setAttributeId(null);
       reqVO.setAttributeCode(null);
       reqVO.setAttributeName(null);
       reqVO.setDeviceDataType(null);
       reqVO.setUnit(null);
       reqVO.setAttribute(null);

       // 调用
       List<TechniqueDeviceDO> list = techniqueDeviceService.getTechniqueDeviceList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbTechniqueDevice, list.get(0));
    }

    private String randomStringId() {
        return IdUtil.fastSimpleUUID();
    }
}
