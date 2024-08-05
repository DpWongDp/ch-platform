package com.sn.platform.module.risk.service.project;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectCreateReqVO;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectExportReqVO;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectPageReqVO;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.dal.mysql.project.CheckProjectMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.CHECK_PROJECT_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link CheckProjectServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@SpringBootTest
public class CheckProjectServiceImplTest {

    @Resource
    private CheckProjectServiceImpl checkProjectService;

    @Resource
    private CheckProjectMapper checkProjectMapper;

    @Test
    public void testCreateCheckProject_success() {
        // 准备参数
        CheckProjectCreateReqVO reqVO = randomPojo(CheckProjectCreateReqVO.class);

        // 调用
        Long checkProjectId = checkProjectService.createCheckProject(reqVO);
        // 断言
        assertNotNull(checkProjectId);
        // 校验记录的属性是否正确
        CheckProjectDO checkProject = checkProjectMapper.selectById(checkProjectId);
        assertPojoEquals(reqVO, checkProject);
    }

    @Test
    public void testUpdateCheckProject_success() {
        // mock 数据
        CheckProjectDO dbCheckProject = randomPojo(CheckProjectDO.class);
        checkProjectMapper.insert(dbCheckProject);// @Sql: 先插入出一条存在的数据
        // 准备参数
        CheckProjectUpdateReqVO reqVO = randomPojo(CheckProjectUpdateReqVO.class, o -> {
            o.setId(dbCheckProject.getId()); // 设置更新的 ID
        });

        // 调用
        checkProjectService.updateCheckProject(reqVO);
        // 校验是否更新正确
        CheckProjectDO checkProject = checkProjectMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, checkProject);
    }

    @Test
    public void testUpdateCheckProject_notExists() {
        // 准备参数
        CheckProjectUpdateReqVO reqVO = randomPojo(CheckProjectUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> checkProjectService.updateCheckProject(reqVO), CHECK_PROJECT_NOT_EXISTS);
    }

    @Test
    public void testDeleteCheckProject_success() {
        // mock 数据
        CheckProjectDO dbCheckProject = randomPojo(CheckProjectDO.class);
        checkProjectMapper.insert(dbCheckProject);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbCheckProject.getId();

        // 调用
        checkProjectService.deleteCheckProject(id);
       // 校验数据不存在了
       assertNull(checkProjectMapper.selectById(id));
    }

    @Test
    public void testDeleteCheckProject_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> checkProjectService.deleteCheckProject(id), CHECK_PROJECT_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCheckProjectPage() {
       // mock 数据
       CheckProjectDO dbCheckProject = randomPojo(CheckProjectDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setVulnerabilityTypeId(null);
           o.setVulnerabilityTypeName(null);
           o.setStandard(null);
           o.setInspectBasis(null);
           o.setVulnerabilityLevel(null);
           o.setJudgingReference(null);
           o.setCheckbox1(null);
           o.setCheckbox2(null);
           o.setCheckbox3(null);
           o.setCreateTime(null);
       });
       checkProjectMapper.insert(dbCheckProject);
       // 测试 name 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setName(null)));
       // 测试 vulnerabilityTypeId 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setVulnerabilityTypeId(null)));
       // 测试 vulnerabilityTypeName 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setVulnerabilityTypeName(null)));
       // 测试 standard 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setStandard(null)));
       // 测试 inspectBasis 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setInspectBasis(null)));
       // 测试 vulnerabilityLevel 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setVulnerabilityLevel(null)));
       // 测试 judgingReference 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setJudgingReference(null)));
       // 测试 checkbox1 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCheckbox1(null)));
       // 测试 checkbox2 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCheckbox2(null)));
       // 测试 checkbox3 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCheckbox3(null)));
       // 测试 createTime 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCreateTime(null)));
       // 准备参数
       CheckProjectPageReqVO reqVO = new CheckProjectPageReqVO();
       reqVO.setName(null);
       reqVO.setVulnerabilityTypeId(null);
       reqVO.setVulnerabilityTypeName(null);
       reqVO.setStandard(null);
       reqVO.setInspectBasis(null);
       reqVO.setVulnerabilityLevel(null);
       reqVO.setJudgingReference(null);
       reqVO.setCheckbox1(null);
       reqVO.setCheckbox2(null);
       reqVO.setCheckbox3(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<CheckProjectDO> pageResult = checkProjectService.getCheckProjectPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbCheckProject, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCheckProjectList() {
       // mock 数据
       CheckProjectDO dbCheckProject = randomPojo(CheckProjectDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setVulnerabilityTypeId(null);
           o.setVulnerabilityTypeName(null);
           o.setStandard(null);
           o.setInspectBasis(null);
           o.setVulnerabilityLevel(null);
           o.setJudgingReference(null);
           o.setCheckbox1(null);
           o.setCheckbox2(null);
           o.setCheckbox3(null);
           o.setCreateTime(null);
       });
       checkProjectMapper.insert(dbCheckProject);
       // 测试 name 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setName(null)));
       // 测试 vulnerabilityTypeId 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setVulnerabilityTypeId(null)));
       // 测试 vulnerabilityTypeName 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setVulnerabilityTypeName(null)));
       // 测试 standard 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setStandard(null)));
       // 测试 inspectBasis 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setInspectBasis(null)));
       // 测试 vulnerabilityLevel 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setVulnerabilityLevel(null)));
       // 测试 judgingReference 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setJudgingReference(null)));
       // 测试 checkbox1 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCheckbox1(null)));
       // 测试 checkbox2 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCheckbox2(null)));
       // 测试 checkbox3 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCheckbox3(null)));
       // 测试 createTime 不匹配
       checkProjectMapper.insert(cloneIgnoreId(dbCheckProject, o -> o.setCreateTime(null)));
       // 准备参数
       CheckProjectExportReqVO reqVO = new CheckProjectExportReqVO();
       reqVO.setName(null);
       reqVO.setVulnerabilityTypeId(null);
       reqVO.setVulnerabilityTypeName(null);
       reqVO.setStandard(null);
       reqVO.setInspectBasis(null);
       reqVO.setVulnerabilityLevel(null);
       reqVO.setJudgingReference(null);
       reqVO.setCheckbox1(null);
       reqVO.setCheckbox2(null);
       reqVO.setCheckbox3(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<CheckProjectDO> list = checkProjectService.getCheckProjectList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbCheckProject, list.get(0));
    }

}
