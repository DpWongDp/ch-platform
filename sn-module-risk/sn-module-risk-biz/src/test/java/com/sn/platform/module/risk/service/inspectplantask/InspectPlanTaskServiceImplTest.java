package com.sn.platform.module.risk.service.inspectplantask;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import com.sn.platform.module.risk.dal.mysql.inspectplantask.InspectPlanTaskMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_TASK_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectPlanTaskServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(InspectPlanTaskServiceImpl.class)
public class InspectPlanTaskServiceImplTest extends BaseDbUnitTest {

    @Resource
    private InspectPlanTaskServiceImpl inspectPlanTaskService;

    @Resource
    private InspectPlanTaskMapper inspectPlanTaskMapper;

    @Test
    public void testCreateInspectPlanTask_success() {
        // 准备参数
        InspectPlanTaskCreateReqVO reqVO = randomPojo(InspectPlanTaskCreateReqVO.class);

        // 调用
        Long inspectPlanTaskId = inspectPlanTaskService.createInspectPlanTask(reqVO);
        // 断言
        assertNotNull(inspectPlanTaskId);
        // 校验记录的属性是否正确
        InspectPlanTaskDO inspectPlanTask = inspectPlanTaskMapper.selectById(inspectPlanTaskId);
        assertPojoEquals(reqVO, inspectPlanTask);
    }

    @Test
    public void testUpdateInspectPlanTask_success() {
        // mock 数据
        InspectPlanTaskDO dbInspectPlanTask = randomPojo(InspectPlanTaskDO.class);
        inspectPlanTaskMapper.insert(dbInspectPlanTask);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectPlanTaskUpdateReqVO reqVO = randomPojo(InspectPlanTaskUpdateReqVO.class, o -> {
            o.setId(dbInspectPlanTask.getId()); // 设置更新的 ID
        });

        // 调用
        inspectPlanTaskService.updateInspectPlanTask(reqVO);
        // 校验是否更新正确
        InspectPlanTaskDO inspectPlanTask = inspectPlanTaskMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectPlanTask);
    }

    @Test
    public void testUpdateInspectPlanTask_notExists() {
        // 准备参数
        InspectPlanTaskUpdateReqVO reqVO = randomPojo(InspectPlanTaskUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanTaskService.updateInspectPlanTask(reqVO), INSPECT_PLAN_TASK_NOT_EXISTS);
    }

    @Test
    public void testDeleteInspectPlanTask_success() {
        // mock 数据
        InspectPlanTaskDO dbInspectPlanTask = randomPojo(InspectPlanTaskDO.class);
        inspectPlanTaskMapper.insert(dbInspectPlanTask);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectPlanTask.getId();

        // 调用
        inspectPlanTaskService.deleteInspectPlanTask(id);
       // 校验数据不存在了
       assertNull(inspectPlanTaskMapper.selectById(id));
    }

    @Test
    public void testDeleteInspectPlanTask_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanTaskService.deleteInspectPlanTask(id), INSPECT_PLAN_TASK_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanTaskPage() {
       // mock 数据
       InspectPlanTaskDO dbInspectPlanTask = randomPojo(InspectPlanTaskDO.class, o -> { // 等会查询到
           o.setCreateTime(null);
           o.setPlanId(null);
           o.setYearNum(null);
           o.setMonthNum(null);
           o.setDayNum(null);
           o.setHourNum(null);
           o.setMinuteNum(null);
           o.setSecondNum(null);
           o.setTimeNum(null);
           o.setJobId(null);
           o.setRecordId(null);
           o.setState(null);
       });
       inspectPlanTaskMapper.insert(dbInspectPlanTask);
       // 测试 createTime 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setCreateTime(null)));
       // 测试 planId 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setPlanId(null)));
       // 测试 yearNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setYearNum(null)));
       // 测试 monthNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setMonthNum(null)));
       // 测试 dayNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setDayNum(null)));
       // 测试 hourNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setHourNum(null)));
       // 测试 minuteNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setMinuteNum(null)));
       // 测试 secondNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setSecondNum(null)));
       // 测试 timeNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setTimeNum(null)));
       // 测试 jobId 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setJobId(null)));
       // 测试 recordId 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setRecordId(null)));
       // 测试 state 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setState(null)));
       // 准备参数
       InspectPlanTaskPageReqVO reqVO = new InspectPlanTaskPageReqVO();
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setPlanId(null);
       reqVO.setYearNum(null);
       reqVO.setMonthNum(null);
       reqVO.setDayNum(null);
       reqVO.setHourNum(null);
       reqVO.setMinuteNum(null);
       reqVO.setSecondNum(null);
       reqVO.setTimeNum(null);
       reqVO.setJobId(null);
       reqVO.setRecordId(null);
       reqVO.setState(null);

       // 调用
       PageResult<InspectPlanTaskDO> pageResult = inspectPlanTaskService.getInspectPlanTaskPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbInspectPlanTask, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanTaskList() {
       // mock 数据
       InspectPlanTaskDO dbInspectPlanTask = randomPojo(InspectPlanTaskDO.class, o -> { // 等会查询到
           o.setCreateTime(null);
           o.setPlanId(null);
           o.setYearNum(null);
           o.setMonthNum(null);
           o.setDayNum(null);
           o.setHourNum(null);
           o.setMinuteNum(null);
           o.setSecondNum(null);
           o.setTimeNum(null);
           o.setJobId(null);
           o.setRecordId(null);
           o.setState(null);
       });
       inspectPlanTaskMapper.insert(dbInspectPlanTask);
       // 测试 createTime 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setCreateTime(null)));
       // 测试 planId 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setPlanId(null)));
       // 测试 yearNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setYearNum(null)));
       // 测试 monthNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setMonthNum(null)));
       // 测试 dayNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setDayNum(null)));
       // 测试 hourNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setHourNum(null)));
       // 测试 minuteNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setMinuteNum(null)));
       // 测试 secondNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setSecondNum(null)));
       // 测试 timeNum 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setTimeNum(null)));
       // 测试 jobId 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setJobId(null)));
       // 测试 recordId 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setRecordId(null)));
       // 测试 state 不匹配
       inspectPlanTaskMapper.insert(cloneIgnoreId(dbInspectPlanTask, o -> o.setState(null)));
       // 准备参数
       InspectPlanTaskExportReqVO reqVO = new InspectPlanTaskExportReqVO();
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setPlanId(null);
       reqVO.setYearNum(null);
       reqVO.setMonthNum(null);
       reqVO.setDayNum(null);
       reqVO.setHourNum(null);
       reqVO.setMinuteNum(null);
       reqVO.setSecondNum(null);
       reqVO.setTimeNum(null);
       reqVO.setJobId(null);
       reqVO.setRecordId(null);
       reqVO.setState(null);

       // 调用
       List<InspectPlanTaskDO> list = inspectPlanTaskService.getInspectPlanTaskList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbInspectPlanTask, list.get(0));
    }

}
