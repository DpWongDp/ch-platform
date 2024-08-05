package com.sn.platform.module.security.service.alarmdetailrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import com.sn.platform.module.security.dal.mysql.alarmdetailrules.AlarmDetailRulesMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_DETAIL_RULES_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AlarmDetailRulesServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(AlarmDetailRulesServiceImpl.class)
public class AlarmDetailRulesServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AlarmDetailRulesServiceImpl alarmDetailRulesService;

    @Resource
    private AlarmDetailRulesMapper alarmDetailRulesMapper;

    @Test
    public void testCreateAlarmDetailRules_success() {
        // 准备参数
        AlarmDetailRulesCreateReqVO reqVO = randomPojo(AlarmDetailRulesCreateReqVO.class);

        // 调用
        Long alarmDetailRulesId = alarmDetailRulesService.createAlarmDetailRules(reqVO);
        // 断言
        assertNotNull(alarmDetailRulesId);
        // 校验记录的属性是否正确
        AlarmDetailRulesDO alarmDetailRules = alarmDetailRulesMapper.selectById(alarmDetailRulesId);
        assertPojoEquals(reqVO, alarmDetailRules);
    }

    @Test
    public void testUpdateAlarmDetailRules_success() {
        // mock 数据
        AlarmDetailRulesDO dbAlarmDetailRules = randomPojo(AlarmDetailRulesDO.class);
        alarmDetailRulesMapper.insert(dbAlarmDetailRules);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AlarmDetailRulesUpdateReqVO reqVO = randomPojo(AlarmDetailRulesUpdateReqVO.class, o -> {
            o.setId(dbAlarmDetailRules.getId()); // 设置更新的 ID
        });

        // 调用
        alarmDetailRulesService.updateAlarmDetailRules(reqVO);
        // 校验是否更新正确
        AlarmDetailRulesDO alarmDetailRules = alarmDetailRulesMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, alarmDetailRules);
    }

    @Test
    public void testUpdateAlarmDetailRules_notExists() {
        // 准备参数
        AlarmDetailRulesUpdateReqVO reqVO = randomPojo(AlarmDetailRulesUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> alarmDetailRulesService.updateAlarmDetailRules(reqVO), ALARM_DETAIL_RULES_NOT_EXISTS);
    }

    @Test
    public void testDeleteAlarmDetailRules_success() {
        // mock 数据
        AlarmDetailRulesDO dbAlarmDetailRules = randomPojo(AlarmDetailRulesDO.class);
        alarmDetailRulesMapper.insert(dbAlarmDetailRules);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbAlarmDetailRules.getId();

        // 调用
        alarmDetailRulesService.deleteAlarmDetailRules(id);
       // 校验数据不存在了
       assertNull(alarmDetailRulesMapper.selectById(id));
    }

    @Test
    public void testDeleteAlarmDetailRules_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> alarmDetailRulesService.deleteAlarmDetailRules(id), ALARM_DETAIL_RULES_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmDetailRulesPage() {
       // mock 数据
       AlarmDetailRulesDO dbAlarmDetailRules = randomPojo(AlarmDetailRulesDO.class, o -> { // 等会查询到
           o.setRuleCode(null);
           o.setAlarmType(null);
           o.setStatus(null);
           o.setRemarks(null);
           o.setThresholdUp(null);
           o.setThresholdDown(null);
           o.setIsReceive(null);
           o.setCreateTime(null);
       });
       alarmDetailRulesMapper.insert(dbAlarmDetailRules);
       // 测试 ruleCode 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setRuleCode(null)));
       // 测试 alarmType 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setAlarmType(null)));
       // 测试 status 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setStatus(null)));
       // 测试 remarks 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setRemarks(null)));
       // 测试 thresholdUp 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setThresholdUp(null)));
       // 测试 thresholdDown 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setThresholdDown(null)));
       // 测试 isReceive 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setIsReceive(null)));
       // 测试 createTime 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setCreateTime(null)));
       // 准备参数
       AlarmDetailRulesPageReqVO reqVO = new AlarmDetailRulesPageReqVO();
       reqVO.setRuleCode(null);
       reqVO.setAlarmType(null);
       reqVO.setStatus(null);
       reqVO.setRemarks(null);
       reqVO.setThresholdUp(null);
       reqVO.setThresholdDown(null);
       reqVO.setIsReceive(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<AlarmDetailRulesDO> pageResult = alarmDetailRulesService.getAlarmDetailRulesPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAlarmDetailRules, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmDetailRulesList() {
       // mock 数据
       AlarmDetailRulesDO dbAlarmDetailRules = randomPojo(AlarmDetailRulesDO.class, o -> { // 等会查询到
           o.setRuleCode(null);
           o.setAlarmType(null);
           o.setStatus(null);
           o.setRemarks(null);
           o.setThresholdUp(null);
           o.setThresholdDown(null);
           o.setIsReceive(null);
           o.setCreateTime(null);
       });
       alarmDetailRulesMapper.insert(dbAlarmDetailRules);
       // 测试 ruleCode 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setRuleCode(null)));
       // 测试 alarmType 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setAlarmType(null)));
       // 测试 status 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setStatus(null)));
       // 测试 remarks 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setRemarks(null)));
       // 测试 thresholdUp 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setThresholdUp(null)));
       // 测试 thresholdDown 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setThresholdDown(null)));
       // 测试 isReceive 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setIsReceive(null)));
       // 测试 createTime 不匹配
       alarmDetailRulesMapper.insert(cloneIgnoreId(dbAlarmDetailRules, o -> o.setCreateTime(null)));
       // 准备参数
       AlarmDetailRulesExportReqVO reqVO = new AlarmDetailRulesExportReqVO();
       reqVO.setRuleCode(null);
       reqVO.setAlarmType(null);
       reqVO.setStatus(null);
       reqVO.setRemarks(null);
       reqVO.setThresholdUp(null);
       reqVO.setThresholdDown(null);
       reqVO.setIsReceive(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<AlarmDetailRulesDO> list = alarmDetailRulesService.getAlarmDetailRulesList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbAlarmDetailRules, list.get(0));
    }

}
