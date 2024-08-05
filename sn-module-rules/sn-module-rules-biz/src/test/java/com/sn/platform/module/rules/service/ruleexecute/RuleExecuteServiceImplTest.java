package com.sn.platform.module.rules.service.ruleexecute;

import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteExportReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecutePageReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.dal.mysql.ruleexecute.RuleExecuteMapper;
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
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.RULE_EXECUTE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link RuleExecuteServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(RuleExecuteServiceImpl.class)
public class RuleExecuteServiceImplTest extends BaseDbUnitTest {
    
    @Resource
    private RuleExecuteServiceImpl ruleExecuteService;
    
    @Resource
    private RuleExecuteMapper ruleExecuteMapper;
    
    @Test
    public void testCreateRuleExecute_success() {
        // 准备参数
        RuleExecuteCreateReqVO reqVO = randomPojo(RuleExecuteCreateReqVO.class);
        
        // 调用
        String ruleExecuteId = ruleExecuteService.createRuleExecute(reqVO);
        // 断言
        assertNotNull(ruleExecuteId);
        // 校验记录的属性是否正确
        RuleExecuteDO ruleExecute = ruleExecuteMapper.selectById(ruleExecuteId);
        assertPojoEquals(reqVO, ruleExecute);
    }
    
    @Test
    public void testUpdateRuleExecute_success() {
        // mock 数据
        RuleExecuteDO dbRuleExecute = randomPojo(RuleExecuteDO.class);
        ruleExecuteMapper.insert(dbRuleExecute);// @Sql: 先插入出一条存在的数据
        // 准备参数
        RuleExecuteUpdateReqVO reqVO = randomPojo(RuleExecuteUpdateReqVO.class, o -> {
            o.setId(dbRuleExecute.getId()); // 设置更新的 ID
        });
        
        // 调用
        ruleExecuteService.updateRuleExecute(reqVO);
        // 校验是否更新正确
        RuleExecuteDO ruleExecute = ruleExecuteMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, ruleExecute);
    }
    
    @Test
    public void testUpdateRuleExecute_notExists() {
        // 准备参数
        RuleExecuteUpdateReqVO reqVO = randomPojo(RuleExecuteUpdateReqVO.class);
        
        // 调用, 并断言异常
        assertServiceException(() -> ruleExecuteService.updateRuleExecute(reqVO), RULE_EXECUTE_NOT_EXISTS);
    }
    
    @Test
    public void testDeleteRuleExecute_success() {
        // mock 数据
        RuleExecuteDO dbRuleExecute = randomPojo(RuleExecuteDO.class);
        ruleExecuteMapper.insert(dbRuleExecute);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbRuleExecute.getId();
        
        // 调用
        ruleExecuteService.deleteRuleExecute(id);
        // 校验数据不存在了
        assertNull(ruleExecuteMapper.selectById(id));
    }
    
    @Test
    public void testDeleteRuleExecute_notExists() {
        // 准备参数
        String id = randomStringId();
        
        // 调用, 并断言异常
        assertServiceException(() -> ruleExecuteService.deleteRuleExecute(id), RULE_EXECUTE_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return IdUtil.fastSimpleUUID();
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRuleExecutePage() {
        // mock 数据
        RuleExecuteDO dbRuleExecute = randomPojo(RuleExecuteDO.class, o -> { // 等会查询到
            o.setConfigId(null);
            o.setConfigName(null);
            o.setProjectTechnology(null);
            o.setPlanDetailCode(null);
            o.setRuleId(null);
            o.setRuleName(null);
            o.setCreateTime(null);
            o.setDeviceCode(null);
            o.setModelCode(null);
            o.setDeviceName(null);
            o.setModelName(null);
        });
        ruleExecuteMapper.insert(dbRuleExecute);
        // 测试 configId 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setConfigId(null)));
        // 测试 configName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setConfigName(null)));
        // 测试 projectTechnology 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setProjectTechnology(null)));
        // 测试 planDetailCode 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setPlanDetailCode(null)));
        // 测试 ruleId 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setRuleId(null)));
        // 测试 ruleName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setRuleName(null)));
        // 测试 createTime 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setCreateTime(null)));
        // 测试 deviceCode 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setDeviceCode(null)));
        // 测试 modelCode 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setModelCode(null)));
        // 测试 deviceName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setDeviceName(null)));
        // 测试 modelName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setModelName(null)));
        // 准备参数
        RuleExecutePageReqVO reqVO = new RuleExecutePageReqVO();
        reqVO.setConfigId(null);
        reqVO.setConfigName(null);
        reqVO.setProjectTechnology(null);
        reqVO.setPlanDetailCode(null);
        reqVO.setRuleId(null);
        reqVO.setRuleName(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setDeviceCode(null);
        reqVO.setModelCode(null);
        reqVO.setDeviceName(null);
        reqVO.setModelName(null);
        
        // 调用
        PageResult<RuleExecuteDO> pageResult = ruleExecuteService.getRuleExecutePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbRuleExecute, pageResult.getList().get(0));
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRuleExecuteList() {
        // mock 数据
        RuleExecuteDO dbRuleExecute = randomPojo(RuleExecuteDO.class, o -> { // 等会查询到
            o.setConfigId(null);
            o.setConfigName(null);
            o.setProjectTechnology(null);
            o.setPlanDetailCode(null);
            o.setRuleId(null);
            o.setRuleName(null);
            o.setCreateTime(null);
            o.setDeviceCode(null);
            o.setModelCode(null);
            o.setDeviceName(null);
            o.setModelName(null);
        });
        ruleExecuteMapper.insert(dbRuleExecute);
        // 测试 configId 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setConfigId(null)));
        // 测试 configName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setConfigName(null)));
        // 测试 projectTechnology 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setProjectTechnology(null)));
        // 测试 planDetailCode 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setPlanDetailCode(null)));
        // 测试 ruleId 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setRuleId(null)));
        // 测试 ruleName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setRuleName(null)));
        // 测试 createTime 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setCreateTime(null)));
        // 测试 deviceCode 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setDeviceCode(null)));
        // 测试 modelCode 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setModelCode(null)));
        // 测试 deviceName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setDeviceName(null)));
        // 测试 modelName 不匹配
        ruleExecuteMapper.insert(cloneIgnoreId(dbRuleExecute, o -> o.setModelName(null)));
        // 准备参数
        RuleExecuteExportReqVO reqVO = new RuleExecuteExportReqVO();
        reqVO.setConfigId(null);
        reqVO.setConfigName(null);
        reqVO.setProjectTechnology(null);
        reqVO.setPlanDetailCode(null);
        reqVO.setRuleId(null);
        reqVO.setRuleName(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setDeviceCode(null);
        reqVO.setModelCode(null);
        reqVO.setDeviceName(null);
        reqVO.setModelName(null);
        
        // 调用
        List<RuleExecuteDO> list = ruleExecuteService.getRuleExecuteList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbRuleExecute, list.get(0));
    }
    
}