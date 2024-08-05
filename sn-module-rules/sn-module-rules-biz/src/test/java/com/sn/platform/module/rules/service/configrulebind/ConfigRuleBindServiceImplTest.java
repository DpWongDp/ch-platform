package com.sn.platform.module.rules.service.configrulebind;

import cn.hutool.core.lang.UUID;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindCreateReqVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindExportReqVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindPageReqVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.mysql.configrulebind.ConfigRuleBindMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.CONFIG_RULE_BIND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ConfigRuleBindServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(ConfigRuleBindServiceImpl.class)
public class ConfigRuleBindServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ConfigRuleBindServiceImpl configRuleBindService;

    @Resource
    private ConfigRuleBindMapper configRuleBindMapper;

    @Test
    public void testCreateConfigRuleBind_success() {
        // 准备参数
        ConfigRuleBindCreateReqVO reqVO = randomPojo(ConfigRuleBindCreateReqVO.class);

        // 调用
        String configRuleBindId = configRuleBindService.createConfigRuleBind(reqVO);
        // 断言
        assertNotNull(configRuleBindId);
        // 校验记录的属性是否正确
        ConfigRuleBindDO configRuleBind = configRuleBindMapper.selectById(configRuleBindId);
        assertPojoEquals(reqVO, configRuleBind);
    }

    @Test
    public void testUpdateConfigRuleBind_success() {
        // mock 数据
        ConfigRuleBindDO dbConfigRuleBind = randomPojo(ConfigRuleBindDO.class);
        configRuleBindMapper.insert(dbConfigRuleBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ConfigRuleBindUpdateReqVO reqVO = randomPojo(ConfigRuleBindUpdateReqVO.class, o -> {
            o.setId(dbConfigRuleBind.getId()); // 设置更新的 ID
        });

        // 调用
        configRuleBindService.updateConfigRuleBind(reqVO);
        // 校验是否更新正确
        ConfigRuleBindDO configRuleBind = configRuleBindMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, configRuleBind);
    }

    @Test
    public void testUpdateConfigRuleBind_notExists() {
        // 准备参数
        ConfigRuleBindUpdateReqVO reqVO = randomPojo(ConfigRuleBindUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> configRuleBindService.updateConfigRuleBind(reqVO), CONFIG_RULE_BIND_NOT_EXISTS);
    }

    @Test
    public void testDeleteConfigRuleBind_success() {
        // mock 数据
        ConfigRuleBindDO dbConfigRuleBind = randomPojo(ConfigRuleBindDO.class);
        configRuleBindMapper.insert(dbConfigRuleBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbConfigRuleBind.getId();

        // 调用
        configRuleBindService.deleteConfigRuleBind(id);
       // 校验数据不存在了
       assertNull(configRuleBindMapper.selectById(id));
    }

    @Test
    public void testDeleteConfigRuleBind_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> configRuleBindService.deleteConfigRuleBind(id), CONFIG_RULE_BIND_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return UUID.fastUUID().toString();
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetConfigRuleBindPage() {
       // mock 数据
       ConfigRuleBindDO dbConfigRuleBind = randomPojo(ConfigRuleBindDO.class, o -> { // 等会查询到
           o.setConfigId(null);
           o.setConfigName(null);
           o.setRuleId(null);
           o.setRuleName(null);
       });
       configRuleBindMapper.insert(dbConfigRuleBind);
       // 测试 configId 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setConfigId(null)));
       // 测试 configName 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setConfigName(null)));
       // 测试 ruleId 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setRuleId(null)));
       // 测试 ruleName 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setRuleName(null)));
       // 准备参数
       ConfigRuleBindPageReqVO reqVO = new ConfigRuleBindPageReqVO();
       reqVO.setConfigId(null);
       reqVO.setConfigName(null);
       reqVO.setRuleId(null);
       reqVO.setRuleName(null);

       // 调用
       PageResult<ConfigRuleBindDO> pageResult = configRuleBindService.getConfigRuleBindPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbConfigRuleBind, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetConfigRuleBindList() {
       // mock 数据
       ConfigRuleBindDO dbConfigRuleBind = randomPojo(ConfigRuleBindDO.class, o -> { // 等会查询到
           o.setConfigId(null);
           o.setConfigName(null);
           o.setRuleId(null);
           o.setRuleName(null);
       });
       configRuleBindMapper.insert(dbConfigRuleBind);
       // 测试 configId 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setConfigId(null)));
       // 测试 configName 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setConfigName(null)));
       // 测试 ruleId 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setRuleId(null)));
       // 测试 ruleName 不匹配
       configRuleBindMapper.insert(cloneIgnoreId(dbConfigRuleBind, o -> o.setRuleName(null)));
       // 准备参数
       ConfigRuleBindExportReqVO reqVO = new ConfigRuleBindExportReqVO();
       reqVO.setConfigId(null);
       reqVO.setConfigName(null);
       reqVO.setRuleId(null);
       reqVO.setRuleName(null);

       // 调用
       List<ConfigRuleBindDO> list = configRuleBindService.getConfigRuleBindList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbConfigRuleBind, list.get(0));
    }

}
