package com.sn.platform.module.risk.service.inspectrecordprojectbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.dal.mysql.inspectrecordprojectbind.InspectRecordProjectBindMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectRecordProjectBindServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(InspectRecordProjectBindServiceImpl.class)
public class InspectRecordProjectBindServiceImplTest extends BaseDbUnitTest {
    
    @Resource
    private InspectRecordProjectBindServiceImpl inspectRecordProjectBindService;
    
    @Resource
    private InspectRecordProjectBindMapper inspectRecordProjectBindMapper;
    
    @Test
    public void testCreateInspectRecordProjectBind_success() {
        // 准备参数
        InspectRecordProjectBindCreateReqVO reqVO = randomPojo(InspectRecordProjectBindCreateReqVO.class);
        
        // 调用
        Long inspectRecordProjectBindId = inspectRecordProjectBindService.createInspectRecordProjectBind(reqVO);
        // 断言
        assertNotNull(inspectRecordProjectBindId);
        // 校验记录的属性是否正确
        InspectRecordProjectBindDO inspectRecordProjectBind = inspectRecordProjectBindMapper.selectById(inspectRecordProjectBindId);
        assertPojoEquals(reqVO, inspectRecordProjectBind);
    }
    
    @Test
    public void testUpdateInspectRecordProjectBind_success() {
        // mock 数据
        InspectRecordProjectBindDO dbInspectRecordProjectBind = randomPojo(InspectRecordProjectBindDO.class);
        inspectRecordProjectBindMapper.insert(dbInspectRecordProjectBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectRecordProjectBindUpdateReqVO reqVO = randomPojo(InspectRecordProjectBindUpdateReqVO.class, o -> {
            o.setId(dbInspectRecordProjectBind.getId()); // 设置更新的 ID
        });
        
        // 调用
        inspectRecordProjectBindService.updateInspectRecordProjectBind(reqVO);
        // 校验是否更新正确
        InspectRecordProjectBindDO inspectRecordProjectBind = inspectRecordProjectBindMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectRecordProjectBind);
    }
    
    @Test
    public void testUpdateInspectRecordProjectBind_notExists() {
        // 准备参数
        InspectRecordProjectBindUpdateReqVO reqVO = randomPojo(InspectRecordProjectBindUpdateReqVO.class);
        
        // 调用, 并断言异常
        assertServiceException(() -> inspectRecordProjectBindService.updateInspectRecordProjectBind(reqVO), INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS);
    }
    
    @Test
    public void testDeleteInspectRecordProjectBind_success() {
        // mock 数据
        InspectRecordProjectBindDO dbInspectRecordProjectBind = randomPojo(InspectRecordProjectBindDO.class);
        inspectRecordProjectBindMapper.insert(dbInspectRecordProjectBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectRecordProjectBind.getId();
        
        // 调用
        inspectRecordProjectBindService.deleteInspectRecordProjectBind(id);
        // 校验数据不存在了
        assertNull(inspectRecordProjectBindMapper.selectById(id));
    }
    
    @Test
    public void testDeleteInspectRecordProjectBind_notExists() {
        // 准备参数
        Long id = randomLongId();
        
        // 调用, 并断言异常
        assertServiceException(() -> inspectRecordProjectBindService.deleteInspectRecordProjectBind(id), INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS);
    }
    
    @Test
    @Disabled
    public void testGetInspectRecordProjectBindPage() {
        // mock 数据
        InspectRecordProjectBindDO dbInspectRecordProjectBind = randomPojo(InspectRecordProjectBindDO.class, o -> { // 等会查询到
            o.setPlanId(null);
            o.setPlanName(null);
            o.setProjectId(null);
            o.setProjectName(null);
            o.setInspectRecordId(null);
            o.setInspectRecordName(null);
            o.setVulnerabilityLevel(null);
            o.setVulnerabilityTypeId(null);
            o.setVulnerabilityTypeName(null);
            o.setStandard(null);
            o.setInspectBasis(null);
            o.setInspectResult(null);
            o.setDescription(null);
            o.setBeforeReform(null);
        });
        inspectRecordProjectBindMapper.insert(dbInspectRecordProjectBind);
        // 测试 planId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setPlanId(null)));
        // 测试 planName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setPlanName(null)));
        // 测试 projectId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setProjectId(null)));
        // 测试 projectName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setProjectName(null)));
        // 测试 inspectRecordId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectRecordId(null)));
        // 测试 inspectRecordName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectRecordName(null)));
        // 测试 vulnerabilityLevel 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setVulnerabilityLevel(null)));
        // 测试 vulnerabilityTypeId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setVulnerabilityTypeId(null)));
        // 测试 vulnerabilityTypeName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setVulnerabilityTypeName(null)));
        // 测试 standard 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setStandard(null)));
        // 测试 inspectBasis 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectBasis(null)));
        // 测试 inspectResult 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectResult(null)));
        // 测试 description 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setDescription(null)));
        // 测试 beforeReform 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setBeforeReform(null)));
        // 准备参数
        InspectRecordProjectBindPageReqVO reqVO = new InspectRecordProjectBindPageReqVO();
        reqVO.setPlanId(null);
        reqVO.setPlanName(null);
        reqVO.setProjectId(null);
        reqVO.setProjectName(null);
        reqVO.setInspectRecordId(null);
        reqVO.setInspectRecordName(null);
        reqVO.setVulnerabilityLevel(null);
        reqVO.setVulnerabilityTypeId(null);
        reqVO.setVulnerabilityTypeName(null);
        reqVO.setStandard(null);
        reqVO.setInspectBasis(null);
        reqVO.setInspectResult(null);
        reqVO.setDescription(null);
        reqVO.setBeforeReform(null);
        
        // 调用
        PageResult<InspectRecordProjectBindDO> pageResult = inspectRecordProjectBindService.getInspectRecordProjectBindPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbInspectRecordProjectBind, pageResult.getList().get(0));
    }
    
    @Test
    @Disabled
    public void testGetInspectRecordProjectBindList() {
        // mock 数据
        InspectRecordProjectBindDO dbInspectRecordProjectBind = randomPojo(InspectRecordProjectBindDO.class, o -> { // 等会查询到
            o.setPlanId(null);
            o.setPlanName(null);
            o.setProjectId(null);
            o.setProjectName(null);
            o.setInspectRecordId(null);
            o.setInspectRecordName(null);
            o.setVulnerabilityLevel(null);
            o.setVulnerabilityTypeId(null);
            o.setVulnerabilityTypeName(null);
            o.setStandard(null);
            o.setInspectBasis(null);
            o.setInspectResult(null);
            o.setDescription(null);
            o.setBeforeReform(null);
        });
        inspectRecordProjectBindMapper.insert(dbInspectRecordProjectBind);
        // 测试 planId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setPlanId(null)));
        // 测试 planName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setPlanName(null)));
        // 测试 projectId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setProjectId(null)));
        // 测试 projectName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setProjectName(null)));
        // 测试 inspectRecordId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectRecordId(null)));
        // 测试 inspectRecordName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectRecordName(null)));
        // 测试 vulnerabilityLevel 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setVulnerabilityLevel(null)));
        // 测试 vulnerabilityTypeId 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setVulnerabilityTypeId(null)));
        // 测试 vulnerabilityTypeName 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setVulnerabilityTypeName(null)));
        // 测试 standard 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setStandard(null)));
        // 测试 inspectBasis 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectBasis(null)));
        // 测试 inspectResult 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setInspectResult(null)));
        // 测试 description 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setDescription(null)));
        // 测试 beforeReform 不匹配
        inspectRecordProjectBindMapper.insert(cloneIgnoreId(dbInspectRecordProjectBind, o -> o.setBeforeReform(null)));
        // 准备参数
        InspectRecordProjectBindExportReqVO reqVO = new InspectRecordProjectBindExportReqVO();
        reqVO.setPlanId(null);
        reqVO.setPlanName(null);
        reqVO.setProjectId(null);
        reqVO.setProjectName(null);
        reqVO.setInspectRecordId(null);
        reqVO.setInspectRecordName(null);
        reqVO.setVulnerabilityLevel(null);
        reqVO.setVulnerabilityTypeId(null);
        reqVO.setVulnerabilityTypeName(null);
        reqVO.setStandard(null);
        reqVO.setInspectBasis(null);
        reqVO.setInspectResult(null);
        reqVO.setDescription(null);
        reqVO.setBeforeReform(null);
        
        // 调用
        List<InspectRecordProjectBindDO> list = inspectRecordProjectBindService.getInspectRecordProjectBindList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbInspectRecordProjectBind, list.get(0));
    }
    
}
