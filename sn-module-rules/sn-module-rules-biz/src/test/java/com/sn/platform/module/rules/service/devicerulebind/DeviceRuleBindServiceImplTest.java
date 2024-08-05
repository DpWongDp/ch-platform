package com.sn.platform.module.rules.service.devicerulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindCreateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindExportReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindPageReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerulebind.DeviceRuleBindDO;
import com.sn.platform.module.rules.dal.mysql.devicerulebind.DeviceRuleBindMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.DEVICE_RULE_BIND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DeviceRuleBindServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(DeviceRuleBindServiceImpl.class)
public class DeviceRuleBindServiceImplTest extends BaseDbUnitTest {

    @Resource
    private DeviceRuleBindServiceImpl deviceRuleBindService;

    @Resource
    private DeviceRuleBindMapper deviceRuleBindMapper;

    @Test
    public void testCreateDeviceRuleBind_success() {
        // 准备参数
        DeviceRuleBindCreateReqVO reqVO = randomPojo(DeviceRuleBindCreateReqVO.class);

        // 调用
        Long deviceRuleBindId = deviceRuleBindService.createDeviceRuleBind(reqVO);
        // 断言
        assertNotNull(deviceRuleBindId);
        // 校验记录的属性是否正确
        DeviceRuleBindDO deviceRuleBind = deviceRuleBindMapper.selectById(deviceRuleBindId);
        assertPojoEquals(reqVO, deviceRuleBind);
    }

    @Test
    public void testUpdateDeviceRuleBind_success() {
        // mock 数据
        DeviceRuleBindDO dbDeviceRuleBind = randomPojo(DeviceRuleBindDO.class);
        deviceRuleBindMapper.insert(dbDeviceRuleBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DeviceRuleBindUpdateReqVO reqVO = randomPojo(DeviceRuleBindUpdateReqVO.class, o -> {
            o.setId(dbDeviceRuleBind.getId()); // 设置更新的 ID
        });

        // 调用
        deviceRuleBindService.updateDeviceRuleBind(reqVO);
        // 校验是否更新正确
        DeviceRuleBindDO deviceRuleBind = deviceRuleBindMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceRuleBind);
    }

    @Test
    public void testUpdateDeviceRuleBind_notExists() {
        // 准备参数
        DeviceRuleBindUpdateReqVO reqVO = randomPojo(DeviceRuleBindUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceRuleBindService.updateDeviceRuleBind(reqVO), DEVICE_RULE_BIND_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceRuleBind_success() {
        // mock 数据
        DeviceRuleBindDO dbDeviceRuleBind = randomPojo(DeviceRuleBindDO.class);
        deviceRuleBindMapper.insert(dbDeviceRuleBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceRuleBind.getId();

        // 调用
        deviceRuleBindService.deleteDeviceRuleBind(id);
       // 校验数据不存在了
       assertNull(deviceRuleBindMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceRuleBind_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceRuleBindService.deleteDeviceRuleBind(id), DEVICE_RULE_BIND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRuleBindPage() {
       // mock 数据
       DeviceRuleBindDO dbDeviceRuleBind = randomPojo(DeviceRuleBindDO.class, o -> { // 等会查询到
           o.setDeviceRuleId(null);
           o.setDeviceRuleName(null);
           o.setRuleId(null);
           o.setRuleName(null);
       });
       deviceRuleBindMapper.insert(dbDeviceRuleBind);
       // 测试 deviceRuleId 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setDeviceRuleId(null)));
       // 测试 deviceRuleName 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setDeviceRuleName(null)));
       // 测试 ruleId 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setRuleId(null)));
       // 测试 ruleName 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setRuleName(null)));
       // 准备参数
       DeviceRuleBindPageReqVO reqVO = new DeviceRuleBindPageReqVO();
       reqVO.setDeviceRuleId(null);
       reqVO.setDeviceRuleName(null);
       reqVO.setRuleId(null);
       reqVO.setRuleName(null);

       // 调用
       PageResult<DeviceRuleBindDO> pageResult = deviceRuleBindService.getDeviceRuleBindPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDeviceRuleBind, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRuleBindList() {
       // mock 数据
       DeviceRuleBindDO dbDeviceRuleBind = randomPojo(DeviceRuleBindDO.class, o -> { // 等会查询到
           o.setDeviceRuleId(null);
           o.setDeviceRuleName(null);
           o.setRuleId(null);
           o.setRuleName(null);
       });
       deviceRuleBindMapper.insert(dbDeviceRuleBind);
       // 测试 deviceRuleId 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setDeviceRuleId(null)));
       // 测试 deviceRuleName 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setDeviceRuleName(null)));
       // 测试 ruleId 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setRuleId(null)));
       // 测试 ruleName 不匹配
       deviceRuleBindMapper.insert(cloneIgnoreId(dbDeviceRuleBind, o -> o.setRuleName(null)));
       // 准备参数
       DeviceRuleBindExportReqVO reqVO = new DeviceRuleBindExportReqVO();
       reqVO.setDeviceRuleId(null);
       reqVO.setDeviceRuleName(null);
       reqVO.setRuleId(null);
       reqVO.setRuleName(null);

       // 调用
       List<DeviceRuleBindDO> list = deviceRuleBindService.getDeviceRuleBindList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbDeviceRuleBind, list.get(0));
    }

}
