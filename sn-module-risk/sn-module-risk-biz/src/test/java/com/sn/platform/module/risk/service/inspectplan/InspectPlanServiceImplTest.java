package com.sn.platform.module.risk.service.inspectplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.mysql.inspectplan.InspectPlanMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectPlanServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Slf4j
@SpringBootTest
public class InspectPlanServiceImplTest {

    @Resource
    private InspectPlanService inspectPlanService;

    @Resource
    private InspectPlanMapper inspectPlanMapper;

    @Test
    public void testCreateInspectPlan_success() {
        // 准备参数
        InspectPlanCreateReqVO reqVO = randomPojo(InspectPlanCreateReqVO.class);

        // 调用
        Long inspectPlanId = inspectPlanService.createInspectPlan(reqVO);
        // 断言
        assertNotNull(inspectPlanId);
        // 校验记录的属性是否正确
        InspectPlanDO inspectPlan = inspectPlanMapper.selectById(inspectPlanId);
        assertPojoEquals(reqVO, inspectPlan);
    }

    @Test
    public void testUpdateInspectPlan_success() {
        // mock 数据
        InspectPlanDO dbInspectPlan = randomPojo(InspectPlanDO.class);
        inspectPlanMapper.insert(dbInspectPlan);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectPlanUpdateReqVO reqVO = randomPojo(InspectPlanUpdateReqVO.class, o -> {
            o.setId(dbInspectPlan.getId()); // 设置更新的 ID
        });

        // 调用
        inspectPlanService.updateInspectPlan(reqVO);
        // 校验是否更新正确
        InspectPlanDO inspectPlan = inspectPlanMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectPlan);
    }

    @Test
    public void testUpdateInspectPlan_notExists() {
        // 准备参数
        InspectPlanUpdateReqVO reqVO = randomPojo(InspectPlanUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanService.updateInspectPlan(reqVO), INSPECT_PLAN_NOT_EXISTS);
    }

    @Test
    public void testDeleteInspectPlan_success() {
        // mock 数据
        InspectPlanDO dbInspectPlan = randomPojo(InspectPlanDO.class);
        inspectPlanMapper.insert(dbInspectPlan);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectPlan.getId();

        // 调用
        inspectPlanService.deleteInspectPlan(id);
       // 校验数据不存在了
       assertNull(inspectPlanMapper.selectById(id));
    }

    @Test
    public void testDeleteInspectPlan_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanService.deleteInspectPlan(id), INSPECT_PLAN_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanPage() {
       // mock 数据
       InspectPlanDO dbInspectPlan = randomPojo(InspectPlanDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setProcessInstanceId(null);
           o.setCheckTypeId(null);
           o.setCheckTypeName(null);
           o.setInitiatorId(null);
           o.setInitiatorName(null);
           o.setInitiatorDeptId(null);
           o.setInitiatorDeptName(null);
           o.setLeaderId(null);
           o.setLeaderName(null);
           o.setInspectorId(null);
           o.setInspectorName(null);
           o.setCorn(null);
           o.setInspectDeptId(null);
           o.setInspectDeptName(null);
           o.setAssemblingPlace(null);
           o.setEnabled(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       inspectPlanMapper.insert(dbInspectPlan);
       // 测试 name 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setName(null)));
       // 测试 processInstanceId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setProcessInstanceId(null)));
       // 测试 checkTypeId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCheckTypeId(null)));
       // 测试 checkTypeName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCheckTypeName(null)));
       // 测试 initiatorId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorId(null)));
       // 测试 initiatorName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorName(null)));
       // 测试 initiatorDeptId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorDeptId(null)));
       // 测试 initiatorDeptName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorDeptName(null)));
       // 测试 leaderId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setLeaderId(null)));
       // 测试 leaderName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setLeaderName(null)));
       // 测试 inspectorId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectorId(null)));
       // 测试 inspectorName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectorName(null)));
       // 测试 corn 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCorn(null)));
       // 测试 inspectDeptId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectDeptId(null)));
       // 测试 inspectDeptName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectDeptName(null)));
       // 测试 assemblingPlace 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setAssemblingPlace(null)));
       // 测试 enabled 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setEnabled(null)));
       // 测试 describe 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCreateTime(null)));
       // 准备参数
       InspectPlanPageReqVO reqVO = new InspectPlanPageReqVO();
       reqVO.setName(null);
       reqVO.setProcessInstanceId(null);
       reqVO.setCheckTypeId(null);
       reqVO.setCheckTypeName(null);
       reqVO.setInitiatorId(null);
       reqVO.setInitiatorName(null);
       reqVO.setInitiatorDeptId(null);
       reqVO.setInitiatorDeptName(null);
       reqVO.setLeaderId(null);
       reqVO.setLeaderName(null);
       reqVO.setInspectorId(null);
       reqVO.setInspectorName(null);
       reqVO.setCorn(null);
       reqVO.setInspectDeptId(null);
       reqVO.setInspectDeptName(null);
       reqVO.setAssemblingPlace(null);
       reqVO.setEnabled(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<InspectPlanDO> pageResult = inspectPlanService.getInspectPlanPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbInspectPlan, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanList() {
       // mock 数据
       InspectPlanDO dbInspectPlan = randomPojo(InspectPlanDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setProcessInstanceId(null);
           o.setCheckTypeId(null);
           o.setCheckTypeName(null);
           o.setInitiatorId(null);
           o.setInitiatorName(null);
           o.setInitiatorDeptId(null);
           o.setInitiatorDeptName(null);
           o.setLeaderId(null);
           o.setLeaderName(null);
           o.setInspectorId(null);
           o.setInspectorName(null);
           o.setCorn(null);
           o.setInspectDeptId(null);
           o.setInspectDeptName(null);
           o.setAssemblingPlace(null);
           o.setEnabled(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       inspectPlanMapper.insert(dbInspectPlan);
       // 测试 name 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setName(null)));
       // 测试 processInstanceId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setProcessInstanceId(null)));
       // 测试 checkTypeId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCheckTypeId(null)));
       // 测试 checkTypeName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCheckTypeName(null)));
       // 测试 initiatorId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorId(null)));
       // 测试 initiatorName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorName(null)));
       // 测试 initiatorDeptId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorDeptId(null)));
       // 测试 initiatorDeptName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInitiatorDeptName(null)));
       // 测试 leaderId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setLeaderId(null)));
       // 测试 leaderName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setLeaderName(null)));
       // 测试 inspectorId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectorId(null)));
       // 测试 inspectorName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectorName(null)));
       // 测试 corn 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCorn(null)));
       // 测试 inspectDeptId 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectDeptId(null)));
       // 测试 inspectDeptName 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setInspectDeptName(null)));
       // 测试 assemblingPlace 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setAssemblingPlace(null)));
       // 测试 enabled 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setEnabled(null)));
       // 测试 describe 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       inspectPlanMapper.insert(cloneIgnoreId(dbInspectPlan, o -> o.setCreateTime(null)));
       // 准备参数
       InspectPlanExportReqVO reqVO = new InspectPlanExportReqVO();
       reqVO.setName(null);
       reqVO.setProcessInstanceId(null);
       reqVO.setCheckTypeId(null);
       reqVO.setCheckTypeName(null);
       reqVO.setInitiatorId(null);
       reqVO.setInitiatorName(null);
       reqVO.setInitiatorDeptId(null);
       reqVO.setInitiatorDeptName(null);
       reqVO.setLeaderId(null);
       reqVO.setLeaderName(null);
       reqVO.setInspectorId(null);
       reqVO.setInspectorName(null);
       reqVO.setCorn(null);
       reqVO.setInspectDeptId(null);
       reqVO.setInspectDeptName(null);
       reqVO.setAssemblingPlace(null);
       reqVO.setEnabled(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<InspectPlanDO> list = inspectPlanService.getInspectPlanList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbInspectPlan, list.get(0));
    }

}
