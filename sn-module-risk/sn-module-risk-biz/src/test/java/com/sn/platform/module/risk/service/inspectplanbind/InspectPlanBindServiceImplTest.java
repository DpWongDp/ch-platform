package com.sn.platform.module.risk.service.inspectplanbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import com.sn.platform.module.risk.dal.mysql.inspectplanbind.InspectPlanBindMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_BIND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectPlanBindServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(InspectPlanBindServiceImpl.class)
public class InspectPlanBindServiceImplTest extends BaseDbUnitTest {

    @Resource
    private InspectPlanBindServiceImpl inspectPlanBindService;

    @Resource
    private InspectPlanBindMapper inspectPlanBindMapper;

    @Test
    public void testCreateInspectPlanBind_success() {
        // 准备参数
        InspectPlanBindCreateReqVO reqVO = randomPojo(InspectPlanBindCreateReqVO.class);

        // 调用
        Long inspectPlanBindId = inspectPlanBindService.createInspectPlanBind(reqVO);
        // 断言
        assertNotNull(inspectPlanBindId);
        // 校验记录的属性是否正确
        InspectPlanBindDO inspectPlanBind = inspectPlanBindMapper.selectById(inspectPlanBindId);
        assertPojoEquals(reqVO, inspectPlanBind);
    }

    @Test
    public void testUpdateInspectPlanBind_success() {
        // mock 数据
        InspectPlanBindDO dbInspectPlanBind = randomPojo(InspectPlanBindDO.class);
        inspectPlanBindMapper.insert(dbInspectPlanBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectPlanBindUpdateReqVO reqVO = randomPojo(InspectPlanBindUpdateReqVO.class, o -> {
            o.setId(dbInspectPlanBind.getId()); // 设置更新的 ID
        });

        // 调用
        inspectPlanBindService.updateInspectPlanBind(reqVO);
        // 校验是否更新正确
        InspectPlanBindDO inspectPlanBind = inspectPlanBindMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectPlanBind);
    }

    @Test
    public void testUpdateInspectPlanBind_notExists() {
        // 准备参数
        InspectPlanBindUpdateReqVO reqVO = randomPojo(InspectPlanBindUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanBindService.updateInspectPlanBind(reqVO), INSPECT_PLAN_BIND_NOT_EXISTS);
    }

    @Test
    public void testDeleteInspectPlanBind_success() {
        // mock 数据
        InspectPlanBindDO dbInspectPlanBind = randomPojo(InspectPlanBindDO.class);
        inspectPlanBindMapper.insert(dbInspectPlanBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectPlanBind.getId();

        // 调用
        inspectPlanBindService.deleteInspectPlanBind(id);
       // 校验数据不存在了
       assertNull(inspectPlanBindMapper.selectById(id));
    }

    @Test
    public void testDeleteInspectPlanBind_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> inspectPlanBindService.deleteInspectPlanBind(id), INSPECT_PLAN_BIND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanBindPage() {
       // mock 数据
       InspectPlanBindDO dbInspectPlanBind = randomPojo(InspectPlanBindDO.class, o -> { // 等会查询到
           o.setPlanId(null);
           o.setPlanName(null);
           o.setProjectId(null);
           o.setProjectName(null);
           // o.setVulnerabilityType(null);
           // o.setStandard(null);
           // o.setInspectBasis(null);
           // o.setInspectResult(null);
           // o.setDescription(null);
           // o.setBeforeReform(null);
       });
       inspectPlanBindMapper.insert(dbInspectPlanBind);
       // 测试 planId 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setPlanId(null)));
       // 测试 planName 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setPlanName(null)));
       // 测试 projectId 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setProjectId(null)));
       // 测试 projectName 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setProjectName(null)));
       // 测试 vulnerabilityType 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setVulnerabilityType(null)));
       // 测试 standard 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setStandard(null)));
       // // 测试 inspectBasis 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setInspectBasis(null)));
       // // 测试 inspectResult 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setInspectResult(null)));
       // // 测试 description 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setDescription(null)));
       // // 测试 beforReform 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setBeforeReform(null)));
       // 准备参数
       InspectPlanBindPageReqVO reqVO = new InspectPlanBindPageReqVO();
       reqVO.setPlanId(null);
       reqVO.setPlanName(null);
       reqVO.setProjectId(null);
       reqVO.setProjectName(null);
       // // reqVO.setVulnerabilityType(null);
       // reqVO.setStandard(null);
       // reqVO.setInspectBasis(null);
       // reqVO.setInspectResult(null);
       // reqVO.setDescription(null);
       // reqVO.setBeforeReform(null);

       // 调用
       PageResult<InspectPlanBindDO> pageResult = inspectPlanBindService.getInspectPlanBindPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbInspectPlanBind, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectPlanBindList() {
       // mock 数据
       InspectPlanBindDO dbInspectPlanBind = randomPojo(InspectPlanBindDO.class, o -> { // 等会查询到
           o.setPlanId(null);
           o.setPlanName(null);
           o.setProjectId(null);
           o.setProjectName(null);
           // // o.setVulnerabilityType(null);
           // o.setStandard(null);
           // o.setInspectBasis(null);
           // o.setInspectResult(null);
           // o.setDescription(null);
           // o.setBeforeReform(null);
       });
       inspectPlanBindMapper.insert(dbInspectPlanBind);
       // 测试 planId 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setPlanId(null)));
       // 测试 planName 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setPlanName(null)));
       // 测试 projectId 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setProjectId(null)));
       // 测试 projectName 不匹配
       inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setProjectName(null)));
       // 测试 vulnerabilityType 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setVulnerabilityType(null)));
       // // 测试 standard 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setStandard(null)));
       // // 测试 inspectBasis 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setInspectBasis(null)));
       // // 测试 inspectResult 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setInspectResult(null)));
       // // 测试 description 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setDescription(null)));
       // // 测试 beforReform 不匹配
       // inspectPlanBindMapper.insert(cloneIgnoreId(dbInspectPlanBind, o -> o.setBeforeReform(null)));
       // 准备参数
       InspectPlanBindExportReqVO reqVO = new InspectPlanBindExportReqVO();
       reqVO.setPlanId(null);
       reqVO.setPlanName(null);
       reqVO.setProjectId(null);
       reqVO.setProjectName(null);
       // // reqVO.setVulnerabilityType(null);
       // reqVO.setStandard(null);
       // reqVO.setInspectBasis(null);
       // reqVO.setInspectResult(null);
       // reqVO.setDescription(null);
       // reqVO.setBeforeReform(null);

       // 调用
       List<InspectPlanBindDO> list = inspectPlanBindService.getInspectPlanBindList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbInspectPlanBind, list.get(0));
    }

}
