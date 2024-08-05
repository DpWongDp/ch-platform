package com.sn.platform.module.energy.service.targetmanage;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageCreateReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageExportReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManagePageReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.targetmanage.TargetManageDO;
import com.sn.platform.module.energy.dal.mysql.targetmanage.TargetManageMapper;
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
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.TARGET_MANAGE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link TargetManageServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(TargetManageServiceImpl.class)
public class TargetManageServiceImplTest extends BaseDbUnitTest {
    
    @Resource
    private TargetManageServiceImpl targetManageService;
    
    @Resource
    private TargetManageMapper targetManageMapper;
    
    @Test
    public void testCreateTargetManage_success() {
        // 准备参数
        TargetManageCreateReqVO reqVO = randomPojo(TargetManageCreateReqVO.class);
        
        // 调用
        Long targetManageId = targetManageService.createTargetManage(reqVO);
        // 断言
        assertNotNull(targetManageId);
        // 校验记录的属性是否正确
        TargetManageDO targetManage = targetManageMapper.selectById(targetManageId);
        assertPojoEquals(reqVO, targetManage);
    }
    
    @Test
    public void testUpdateTargetManage_success() {
        // mock 数据
        TargetManageDO dbTargetManage = randomPojo(TargetManageDO.class);
        targetManageMapper.insert(dbTargetManage);// @Sql: 先插入出一条存在的数据
        // 准备参数
        TargetManageUpdateReqVO reqVO = randomPojo(TargetManageUpdateReqVO.class, o -> {
            o.setId(dbTargetManage.getId()); // 设置更新的 ID
        });
        
        // 调用
        targetManageService.updateTargetManage(reqVO);
        // 校验是否更新正确
        TargetManageDO targetManage = targetManageMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, targetManage);
    }
    
    @Test
    public void testUpdateTargetManage_notExists() {
        // 准备参数
        TargetManageUpdateReqVO reqVO = randomPojo(TargetManageUpdateReqVO.class);
        
        // 调用, 并断言异常
        assertServiceException(() -> targetManageService.updateTargetManage(reqVO), TARGET_MANAGE_NOT_EXISTS);
    }
    
    @Test
    public void testDeleteTargetManage_success() {
        // mock 数据
        TargetManageDO dbTargetManage = randomPojo(TargetManageDO.class);
        targetManageMapper.insert(dbTargetManage);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbTargetManage.getId();
        
        // 调用
        targetManageService.deleteTargetManage(id);
        // 校验数据不存在了
        assertNull(targetManageMapper.selectById(id));
    }
    
    @Test
    public void testDeleteTargetManage_notExists() {
        // 准备参数
        Long id = randomLongId();
        
        // 调用, 并断言异常
        assertServiceException(() -> targetManageService.deleteTargetManage(id), TARGET_MANAGE_NOT_EXISTS);
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTargetManagePage() {
        // mock 数据
        TargetManageDO dbTargetManage = randomPojo(TargetManageDO.class, o -> { // 等会查询到
            o.setStatisticDate(null);
            o.setStatisticType(null);
            o.setEnergyType(null);
            o.setLocationId(null);
            o.setLocationName(null);
            o.setDeviceIds(null);
            o.setDeviceName(null);
            o.setPlanConsume(null);
            o.setPlanValue(null);
            o.setPlanUnitConsume(null);
        });
        targetManageMapper.insert(dbTargetManage);
        // 测试 statisticDate 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setStatisticDate(null)));
        // 测试 statisticType 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setStatisticType(null)));
        // 测试 energyType 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setEnergyType(null)));
        // 测试 locationId 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setLocationId(null)));
        // 测试 locationName 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setLocationName(null)));
        // 测试 deviceIds 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setDeviceIds(null)));
        // 测试 deviceName 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setDeviceName(null)));
        // 测试 planConsume 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setPlanConsume(null)));
        // 测试 planValue 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setPlanValue(null)));
        // 测试 planUnitConsume 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setPlanUnitConsume(null)));
        // 准备参数
        TargetManagePageReqVO reqVO = new TargetManagePageReqVO();
        reqVO.setStatisticDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setStatisticType(null);
        reqVO.setEnergyType(null);
        reqVO.setLocationId(null);
        reqVO.setLocationName(null);
        reqVO.setDeviceIds(null);
        reqVO.setDeviceName(null);
        reqVO.setPlanConsume(null);
        reqVO.setPlanValue(null);
        reqVO.setPlanUnitConsume(null);
        
        // 调用
        PageResult<TargetManageDO> pageResult = targetManageService.getTargetManagePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbTargetManage, pageResult.getList().get(0));
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTargetManageList() {
        // mock 数据
        TargetManageDO dbTargetManage = randomPojo(TargetManageDO.class, o -> { // 等会查询到
            o.setStatisticDate(null);
            o.setStatisticType(null);
            o.setEnergyType(null);
            o.setLocationId(null);
            o.setLocationName(null);
            o.setDeviceIds(null);
            o.setDeviceName(null);
            o.setPlanConsume(null);
            o.setPlanValue(null);
            o.setPlanUnitConsume(null);
        });
        targetManageMapper.insert(dbTargetManage);
        // 测试 statisticDate 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setStatisticDate(null)));
        // 测试 statisticType 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setStatisticType(null)));
        // 测试 energyType 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setEnergyType(null)));
        // 测试 locationId 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setLocationId(null)));
        // 测试 locationName 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setLocationName(null)));
        // 测试 deviceIds 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setDeviceIds(null)));
        // 测试 deviceName 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setDeviceName(null)));
        // 测试 planConsume 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setPlanConsume(null)));
        // 测试 planValue 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setPlanValue(null)));
        // 测试 planUnitConsume 不匹配
        targetManageMapper.insert(cloneIgnoreId(dbTargetManage, o -> o.setPlanUnitConsume(null)));
        // 准备参数
        TargetManageExportReqVO reqVO = new TargetManageExportReqVO();
        reqVO.setStatisticDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setStatisticType(null);
        reqVO.setEnergyType(null);
        reqVO.setLocationId(null);
        reqVO.setLocationName(null);
        reqVO.setDeviceIds(null);
        reqVO.setDeviceName(null);
        reqVO.setPlanConsume(null);
        reqVO.setPlanValue(null);
        reqVO.setPlanUnitConsume(null);
        
        // 调用
        List<TargetManageDO> list = targetManageService.getTargetManageList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbTargetManage, list.get(0));
    }
    
}
