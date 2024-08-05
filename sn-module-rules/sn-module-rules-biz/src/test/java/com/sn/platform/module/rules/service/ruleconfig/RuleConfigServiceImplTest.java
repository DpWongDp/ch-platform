package com.sn.platform.module.rules.service.ruleconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigCreateReqVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigExportReqVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigPageReqVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import com.sn.platform.module.rules.dal.mysql.ruleconfig.RuleConfigMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.UUID;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.RULE_CONFIG_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link RuleConfigServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(RuleConfigServiceImpl.class)
public class RuleConfigServiceImplTest extends BaseDbUnitTest {

    @Resource
    private RuleConfigServiceImpl ruleConfigService;

    @Resource
    private RuleConfigMapper ruleConfigMapper;

    @Test
    public void testCreateRuleConfig_success() {
        // 准备参数
        RuleConfigCreateReqVO reqVO = randomPojo(RuleConfigCreateReqVO.class);

        // 调用
        String ruleConfigId = ruleConfigService.createRuleConfig(reqVO);
        // 断言
        assertNotNull(ruleConfigId);
        // 校验记录的属性是否正确
        RuleConfigDO ruleConfig = ruleConfigMapper.selectById(ruleConfigId);
        assertPojoEquals(reqVO, ruleConfig);
    }

    @Test
    public void testUpdateRuleConfig_success() {
        // mock 数据
        RuleConfigDO dbRuleConfig = randomPojo(RuleConfigDO.class);
        ruleConfigMapper.insert(dbRuleConfig);// @Sql: 先插入出一条存在的数据
        // 准备参数
        RuleConfigUpdateReqVO reqVO = randomPojo(RuleConfigUpdateReqVO.class, o -> {
            o.setId(dbRuleConfig.getId()); // 设置更新的 ID
        });

        // 调用
        ruleConfigService.updateRuleConfig(reqVO);
        // 校验是否更新正确
        RuleConfigDO ruleConfig = ruleConfigMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, ruleConfig);
    }

    @Test
    public void testUpdateRuleConfig_notExists() {
        // 准备参数
        RuleConfigUpdateReqVO reqVO = randomPojo(RuleConfigUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> ruleConfigService.updateRuleConfig(reqVO), RULE_CONFIG_NOT_EXISTS);
    }

    @Test
    public void testDeleteRuleConfig_success() {
        // mock 数据
        RuleConfigDO dbRuleConfig = randomPojo(RuleConfigDO.class);
        ruleConfigMapper.insert(dbRuleConfig);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbRuleConfig.getId();

        // 调用
        ruleConfigService.deleteRuleConfig(id);
       // 校验数据不存在了
       assertNull(ruleConfigMapper.selectById(id));
    }

    @Test
    public void testDeleteRuleConfig_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> ruleConfigService.deleteRuleConfig(id), RULE_CONFIG_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return UUID.randomUUID().toString();
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRuleConfigPage() {
       // mock 数据
       RuleConfigDO dbRuleConfig = randomPojo(RuleConfigDO.class, o -> { // 等会查询到
           o.setConfigCode(null);
           o.setCode(null);
           o.setName(null);
           o.setProjectCategoryCode(null);
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setProjectTechnology(null);
           o.setCorrelationDeviceId(null);
           o.setCorrelationDeviceName(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setRespStartTime(null);
           o.setRespEndTime(null);
           o.setEnabled(null);
       });
       ruleConfigMapper.insert(dbRuleConfig);
       // 测试 configCode 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setConfigCode(null)));
       // 测试 code 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setCode(null)));
       // 测试 name 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setName(null)));
       // 测试 projectCategoryCode 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setProjectCategoryCode(null)));
       // 测试 planDetailCode 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setPlanDetailName(null)));
       // 测试 projectTechnology 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setProjectTechnology(null)));
       // 测试 correlationDeviceid 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setCorrelationDeviceId(null)));
       // 测试 correlationDeviceName 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setCorrelationDeviceName(null)));
       // 测试 startTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setEndTime(null)));
       // 测试 respStartTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setRespStartTime(null)));
       // 测试 respEndTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setRespEndTime(null)));
       // 测试 enabled 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setEnabled(null)));
       // 准备参数
       RuleConfigPageReqVO reqVO = new RuleConfigPageReqVO();
       reqVO.setConfigCode(null);
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setProjectCategoryCode(null);
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setProjectTechnology(null);
       reqVO.setCorrelationDeviceId(null);
       reqVO.setCorrelationDeviceName(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEnabled(null);

       // 调用
       PageResult<RuleConfigDO> pageResult = ruleConfigService.getRuleConfigPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbRuleConfig, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetRuleConfigList() {
       // mock 数据
       RuleConfigDO dbRuleConfig = randomPojo(RuleConfigDO.class, o -> { // 等会查询到
           o.setConfigCode(null);
           o.setCode(null);
           o.setName(null);
           o.setProjectCategoryCode(null);
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setProjectTechnology(null);
           o.setCorrelationDeviceId(null);
           o.setCorrelationDeviceName(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setRespStartTime(null);
           o.setRespEndTime(null);
           o.setEnabled(null);
       });
       ruleConfigMapper.insert(dbRuleConfig);
       // 测试 configCode 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setConfigCode(null)));
       // 测试 code 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setCode(null)));
       // 测试 name 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setName(null)));
       // 测试 projectCategoryCode 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setProjectCategoryCode(null)));
       // 测试 planDetailCode 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setPlanDetailName(null)));
       // 测试 projectTechnology 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setProjectTechnology(null)));
       // 测试 correlationDeviceid 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setCorrelationDeviceId(null)));
       // 测试 correlationDeviceName 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setCorrelationDeviceName(null)));
       // 测试 startTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setEndTime(null)));
       // 测试 respStartTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setRespStartTime(null)));
       // 测试 respEndTime 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setRespEndTime(null)));
       // 测试 enabled 不匹配
       ruleConfigMapper.insert(cloneIgnoreId(dbRuleConfig, o -> o.setEnabled(null)));
       // 准备参数
       RuleConfigExportReqVO reqVO = new RuleConfigExportReqVO();
       reqVO.setConfigCode(null);
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setProjectCategoryCode(null);
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setProjectTechnology(null);
       reqVO.setCorrelationDeviceId(null);
       reqVO.setCorrelationDeviceName(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEnabled(null);

       // 调用
       List<RuleConfigDO> list = ruleConfigService.getRuleConfigList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbRuleConfig, list.get(0));
    }

}
