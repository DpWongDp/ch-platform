package com.sn.platform.module.risk.service.inspectplanjob;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import com.sn.platform.module.risk.dal.mysql.inspectplanjob.InspectPlanJobMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_JOB_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectPlanJobServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(InspectPlanJobServiceImpl.class)
public class InspectPlanJobServiceImplTest extends BaseDbUnitTest {

    @Resource
    private InspectPlanJobServiceImpl inspectPlanJobService;

    @Resource
    private InspectPlanJobMapper inspectPlanJobMapper;

    @Test
    public void testCreateInspectPlanJob_success() {
        // 准备参数
        InspectPlanJobCreateReqVO reqVO = randomPojo(InspectPlanJobCreateReqVO.class);

        // 调用
        Long inspectPlanJobId = inspectPlanJobService.createInspectPlanJob(reqVO);
        // 断言
        assertNotNull(inspectPlanJobId);
        // 校验记录的属性是否正确
        InspectPlanJobDO inspectPlanJob = inspectPlanJobMapper.selectById(inspectPlanJobId);
        assertPojoEquals(reqVO, inspectPlanJob);
    }

    @Test
    public void testUpdateInspectPlanJob_success() {
        // mock 数据
        InspectPlanJobDO dbInspectPlanJob = randomPojo(InspectPlanJobDO.class);
        inspectPlanJobMapper.insert(dbInspectPlanJob);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectPlanJobUpdateReqVO reqVO = randomPojo(InspectPlanJobUpdateReqVO.class, o -> {
            o.setId(dbInspectPlanJob.getId()); // 设置更新的 ID
        });

        // 调用
        inspectPlanJobService.updateInspectPlanJob(reqVO);
        // 校验是否更新正确
        InspectPlanJobDO inspectPlanJob = inspectPlanJobMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectPlanJob);
    }

    @Test
    public void testUpdateInspectPlanJob_notExists() {
        // 准备参数
        InspectPlanJobUpdateReqVO reqVO = randomPojo(InspectPlanJobUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanJobService.updateInspectPlanJob(reqVO), INSPECT_PLAN_JOB_NOT_EXISTS);
    }

    @Test
    public void testDeleteInspectPlanJob_success() {
        // mock 数据
        InspectPlanJobDO dbInspectPlanJob = randomPojo(InspectPlanJobDO.class);
        inspectPlanJobMapper.insert(dbInspectPlanJob);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectPlanJob.getId();

        // 调用
        inspectPlanJobService.deleteInspectPlanJob(id);
       // 校验数据不存在了
       assertNull(inspectPlanJobMapper.selectById(id));
    }

    @Test
    public void testDeleteInspectPlanJob_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanJobService.deleteInspectPlanJob(id), INSPECT_PLAN_JOB_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanJobPage() {
       // mock 数据
       InspectPlanJobDO dbInspectPlanJob = randomPojo(InspectPlanJobDO.class, o -> { // 等会查询到
           o.setPlanId(null);
           o.setConf(null);
           o.setCreateTime(null);
           o.setState(null);
       });
       inspectPlanJobMapper.insert(dbInspectPlanJob);
       // 测试 planId 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setPlanId(null)));
       // 测试 conf 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setConf(null)));
       // 测试 createTime 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setCreateTime(null)));
       // 测试 state 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setState(null)));
       // 准备参数
       InspectPlanJobPageReqVO reqVO = new InspectPlanJobPageReqVO();
       reqVO.setPlanId(null);
       reqVO.setConf(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setState(null);

       // 调用
       PageResult<InspectPlanJobDO> pageResult = inspectPlanJobService.getInspectPlanJobPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbInspectPlanJob, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanJobList() {
       // mock 数据
       InspectPlanJobDO dbInspectPlanJob = randomPojo(InspectPlanJobDO.class, o -> { // 等会查询到
           o.setPlanId(null);
           o.setConf(null);
           o.setCreateTime(null);
           o.setState(null);
       });
       inspectPlanJobMapper.insert(dbInspectPlanJob);
       // 测试 planId 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setPlanId(null)));
       // 测试 conf 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setConf(null)));
       // 测试 createTime 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setCreateTime(null)));
       // 测试 state 不匹配
       inspectPlanJobMapper.insert(cloneIgnoreId(dbInspectPlanJob, o -> o.setState(null)));
       // 准备参数
       InspectPlanJobExportReqVO reqVO = new InspectPlanJobExportReqVO();
       reqVO.setPlanId(null);
       reqVO.setConf(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setState(null);

       // 调用
       List<InspectPlanJobDO> list = inspectPlanJobService.getInspectPlanJobList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbInspectPlanJob, list.get(0));
    }

}
