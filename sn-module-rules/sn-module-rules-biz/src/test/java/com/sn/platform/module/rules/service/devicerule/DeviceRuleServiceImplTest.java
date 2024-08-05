package com.sn.platform.module.rules.service.devicerule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleCreateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleExportReqVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRulePageReqVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerule.DeviceRuleDO;
import com.sn.platform.module.rules.dal.mysql.devicerule.DeviceRuleMapper;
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
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.DEVICE_RULE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DeviceRuleServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(DeviceRuleServiceImpl.class)
public class DeviceRuleServiceImplTest extends BaseDbUnitTest {
    
    @Resource
    private DeviceRuleServiceImpl deviceRuleService;
    
    @Resource
    private DeviceRuleMapper deviceRuleMapper;
    
    @Test
    public void testCreateDeviceRule_success() {
        // 准备参数
        DeviceRuleCreateReqVO reqVO = randomPojo(DeviceRuleCreateReqVO.class);
        
        // 调用
        Long deviceRuleId = deviceRuleService.createDeviceRule(reqVO);
        // 断言
        assertNotNull(deviceRuleId);
        // 校验记录的属性是否正确
        DeviceRuleDO deviceRule = deviceRuleMapper.selectById(deviceRuleId);
        assertPojoEquals(reqVO, deviceRule);
    }
    
    @Test
    public void testUpdateDeviceRule_success() {
        // mock 数据
        DeviceRuleDO dbDeviceRule = randomPojo(DeviceRuleDO.class);
        deviceRuleMapper.insert(dbDeviceRule);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DeviceRuleUpdateReqVO reqVO = randomPojo(DeviceRuleUpdateReqVO.class, o -> {
            o.setId(dbDeviceRule.getId()); // 设置更新的 ID
        });
        
        // 调用
        deviceRuleService.updateDeviceRule(reqVO);
        // 校验是否更新正确
        DeviceRuleDO deviceRule = deviceRuleMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceRule);
    }
    
    @Test
    public void testUpdateDeviceRule_notExists() {
        // 准备参数
        DeviceRuleUpdateReqVO reqVO = randomPojo(DeviceRuleUpdateReqVO.class);
        
        // 调用, 并断言异常
        assertServiceException(() -> deviceRuleService.updateDeviceRule(reqVO), DEVICE_RULE_NOT_EXISTS);
    }
    
    @Test
    public void testDeleteDeviceRule_success() {
        // mock 数据
        DeviceRuleDO dbDeviceRule = randomPojo(DeviceRuleDO.class);
        deviceRuleMapper.insert(dbDeviceRule);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceRule.getId();
        
        // 调用
        deviceRuleService.deleteDeviceRule(id);
        // 校验数据不存在了
        assertNull(deviceRuleMapper.selectById(id));
    }
    
    @Test
    public void testDeleteDeviceRule_notExists() {
        // 准备参数
        Long id = randomLongId();
        
        // 调用, 并断言异常
        assertServiceException(() -> deviceRuleService.deleteDeviceRule(id), DEVICE_RULE_NOT_EXISTS);
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRulePage() {
        // mock 数据
        DeviceRuleDO dbDeviceRule = randomPojo(DeviceRuleDO.class, o -> { // 等会查询到
            o.setCode(null);
            o.setName(null);
            o.setDeviceName(null);
            o.setEnabled(null);
            o.setCreateTime(null);
        });
        deviceRuleMapper.insert(dbDeviceRule);
        // 测试 code 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setCode(null)));
        // 测试 name 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setName(null)));
        // 测试 deviceName 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setDeviceName(null)));
        // 测试 enabled 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setEnabled(null)));
        // 测试 createTime 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setCreateTime(null)));
        // 准备参数
        DeviceRulePageReqVO reqVO = new DeviceRulePageReqVO();
        reqVO.setCode(null);
        reqVO.setName(null);
        reqVO.setDeviceName(null);
        reqVO.setEnabled(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        
        // 调用
        PageResult<DeviceRuleDO> pageResult = deviceRuleService.getDeviceRulePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbDeviceRule, pageResult.getList().get(0));
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRuleList() {
        // mock 数据
        DeviceRuleDO dbDeviceRule = randomPojo(DeviceRuleDO.class, o -> { // 等会查询到
            o.setCode(null);
            o.setName(null);
            o.setDeviceName(null);
            o.setEnabled(null);
            o.setCreateTime(null);
        });
        deviceRuleMapper.insert(dbDeviceRule);
        // 测试 code 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setCode(null)));
        // 测试 name 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setName(null)));
        // 测试 deviceName 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setDeviceName(null)));
        // 测试 enabled 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setEnabled(null)));
        // 测试 createTime 不匹配
        deviceRuleMapper.insert(cloneIgnoreId(dbDeviceRule, o -> o.setCreateTime(null)));
        // 准备参数
        DeviceRuleExportReqVO reqVO = new DeviceRuleExportReqVO();
        reqVO.setCode(null);
        reqVO.setName(null);
        reqVO.setDeviceName(null);
        reqVO.setEnabled(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        
        // 调用
        List<DeviceRuleDO> list = deviceRuleService.getDeviceRuleList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbDeviceRule, list.get(0));
    }
    
}
