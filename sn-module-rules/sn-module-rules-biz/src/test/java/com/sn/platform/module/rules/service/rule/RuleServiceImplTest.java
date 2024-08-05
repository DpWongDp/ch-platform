package com.sn.platform.module.rules.service.rule;

import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleCreateReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleExportReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RulePageReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.mysql.rule.RuleMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.RULE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link RuleServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(RuleServiceImpl.class)
public class RuleServiceImplTest extends BaseDbUnitTest {
    
    @Resource
    private RuleServiceImpl ruleService;
    
    @Resource
    private RuleMapper ruleMapper;
    
    @Test
    public void testCreateRule_success() {
        // 准备参数
        RuleCreateReqVO reqVO = randomPojo(RuleCreateReqVO.class);
        
        // 调用
        String ruleId = ruleService.createRule(reqVO);
        // 断言
        assertNotNull(ruleId);
        // 校验记录的属性是否正确
        RuleDO rule = ruleMapper.selectById(ruleId);
        assertPojoEquals(reqVO, rule);
    }
    
    @Test
    public void testUpdateRule_success() {
        // mock 数据
        RuleDO dbRule = randomPojo(RuleDO.class);
        ruleMapper.insert(dbRule);// @Sql: 先插入出一条存在的数据
        // 准备参数
        RuleUpdateReqVO reqVO = randomPojo(RuleUpdateReqVO.class, o -> {
            o.setId(dbRule.getId()); // 设置更新的 ID
        });
        
        // 调用
        ruleService.updateRule(reqVO);
        // 校验是否更新正确
        RuleDO rule = ruleMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, rule);
    }
    
    @Test
    public void testUpdateRule_notExists() {
        // 准备参数
        RuleUpdateReqVO reqVO = randomPojo(RuleUpdateReqVO.class);
        
        // 调用, 并断言异常
        assertServiceException(() -> ruleService.updateRule(reqVO), RULE_NOT_EXISTS);
    }
    
    @Test
    public void testDeleteRule_success() {
        // mock 数据
        RuleDO dbRule = randomPojo(RuleDO.class);
        ruleMapper.insert(dbRule);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbRule.getId();
        
        // 调用
        ruleService.deleteRule(id);
        // 校验数据不存在了
        assertNull(ruleMapper.selectById(id));
    }
    
    @Test
    public void testDeleteRule_notExists() {
        // 准备参数
        String id = randomStringId();
        
        // 调用, 并断言异常
        assertServiceException(() -> ruleService.deleteRule(id), RULE_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return IdUtil.fastSimpleUUID();
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRulePage() {
        // mock 数据
        RuleDO dbRule = randomPojo(RuleDO.class, o -> { // 等会查询到
            o.setName(null);
            o.setType(null);
            o.setExecutorId(null);
            o.setExecutorName(null);
            o.setExecutorCmp(null);
            o.setEnabled(null);
            o.setCreateTime(null);
            o.setExecutorType(null);
            o.setAlarmTypeId(null);
            o.setAlarmTypeName(null);
            o.setLevel(null);
            o.setDescription(null);
            o.setDeviceId(null);
            o.setDeviceCode(null);
            o.setDeviceName(null);
            o.setModelExpress(null);
            o.setModelCode(null);
            o.setModelName(null);
            o.setModelType(null);
            o.setModelValue(null);
        });
        ruleMapper.insert(dbRule);
        // 测试 name 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setName(null)));
        // 测试 type 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setType(null)));
        // 测试 executorId 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorId(null)));
        // 测试 executorName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorName(null)));
        // 测试 executorCmp 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorCmp(null)));
        // 测试 enabled 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setEnabled(null)));
        // 测试 createTime 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setCreateTime(null)));
        // 测试 executorType 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorType(null)));
        // 测试 alarmTypeId 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setAlarmTypeId(null)));
        // 测试 alarmTypeName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setAlarmTypeName(null)));
        // 测试 level 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setLevel(null)));
        // 测试 description 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDescription(null)));
        // 测试 deviceId 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDeviceId(null)));
        // 测试 deviceCode 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDeviceCode(null)));
        // 测试 deviceName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDeviceName(null)));
        // 测试 modelExpress 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelExpress(null)));
        // 测试 modelCode 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelCode(null)));
        // 测试 modelName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelName(null)));
        // 测试 modelType 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelType(null)));
        // 测试 modelValue 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelValue(null)));
        // 准备参数
        RulePageReqVO reqVO = new RulePageReqVO();
        reqVO.setName(null);
        reqVO.setType(null);
        reqVO.setExecutorId(null);
        reqVO.setExecutorName(null);
        reqVO.setExecutorCmp(null);
        reqVO.setEnabled(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setExecutorType(null);
        reqVO.setAlarmTypeId(null);
        reqVO.setAlarmTypeName(null);
        reqVO.setLevel(null);
        reqVO.setDescription(null);
        reqVO.setDeviceId(null);
        reqVO.setDeviceCode(null);
        reqVO.setDeviceName(null);
        reqVO.setModelExpress(null);
        reqVO.setModelCode(null);
        reqVO.setModelName(null);
        reqVO.setModelType(null);
        reqVO.setModelValue(null);
        
        // 调用
        PageResult<RuleDO> pageResult = ruleService.getRulePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbRule, pageResult.getList().get(0));
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRuleList() {
        // mock 数据
        RuleDO dbRule = randomPojo(RuleDO.class, o -> { // 等会查询到
            o.setName(null);
            o.setType(null);
            o.setExecutorId(null);
            o.setExecutorName(null);
            o.setExecutorCmp(null);
            o.setEnabled(null);
            o.setCreateTime(null);
            o.setExecutorType(null);
            o.setAlarmTypeId(null);
            o.setAlarmTypeName(null);
            o.setLevel(null);
            o.setDescription(null);
            o.setDeviceId(null);
            o.setDeviceCode(null);
            o.setDeviceName(null);
            o.setModelExpress(null);
            o.setModelCode(null);
            o.setModelName(null);
            o.setModelType(null);
            o.setModelValue(null);
        });
        ruleMapper.insert(dbRule);
        // 测试 name 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setName(null)));
        // 测试 type 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setType(null)));
        // 测试 executorId 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorId(null)));
        // 测试 executorName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorName(null)));
        // 测试 executorCmp 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorCmp(null)));
        // 测试 enabled 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setEnabled(null)));
        // 测试 createTime 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setCreateTime(null)));
        // 测试 executorType 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setExecutorType(null)));
        // 测试 alarmTypeId 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setAlarmTypeId(null)));
        // 测试 alarmTypeName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setAlarmTypeName(null)));
        // 测试 level 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setLevel(null)));
        // 测试 description 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDescription(null)));
        // 测试 deviceId 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDeviceId(null)));
        // 测试 deviceCode 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDeviceCode(null)));
        // 测试 deviceName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setDeviceName(null)));
        // 测试 modelExpress 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelExpress(null)));
        // 测试 modelCode 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelCode(null)));
        // 测试 modelName 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelName(null)));
        // 测试 modelType 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelType(null)));
        // 测试 modelValue 不匹配
        ruleMapper.insert(cloneIgnoreId(dbRule, o -> o.setModelValue(null)));
        // 准备参数
        RuleExportReqVO reqVO = new RuleExportReqVO();
        reqVO.setName(null);
        reqVO.setType(null);
        reqVO.setExecutorId(null);
        reqVO.setExecutorName(null);
        reqVO.setExecutorCmp(null);
        reqVO.setEnabled(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setExecutorType(null);
        reqVO.setAlarmTypeId(null);
        reqVO.setAlarmTypeName(null);
        reqVO.setLevel(null);
        reqVO.setDescription(null);
        reqVO.setDeviceId(null);
        reqVO.setDeviceCode(null);
        reqVO.setDeviceName(null);
        reqVO.setModelExpress(null);
        reqVO.setModelCode(null);
        reqVO.setModelName(null);
        reqVO.setModelType(null);
        reqVO.setModelValue(null);
        
        // 调用
        List<RuleDO> list = ruleService.getRuleList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbRule, list.get(0));
    }
}
