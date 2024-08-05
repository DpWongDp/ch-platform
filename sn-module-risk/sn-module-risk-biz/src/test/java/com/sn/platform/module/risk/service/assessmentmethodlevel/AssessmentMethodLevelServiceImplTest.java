package com.sn.platform.module.risk.service.assessmentmethodlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelPageReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import com.sn.platform.module.risk.dal.mysql.assessmentmethodlevel.AssessmentMethodLevelMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESSMENT_METHOD_LEVEL_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AssessmentMethodLevelServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(AssessmentMethodLevelServiceImpl.class)
public class AssessmentMethodLevelServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AssessmentMethodLevelServiceImpl assessmentMethodLevelService;

    @Resource
    private AssessmentMethodLevelMapper assessmentMethodLevelMapper;

    @Test
    public void testCreateAssessmentMethodLevel_success() {
        // 准备参数
        AssessmentMethodLevelCreateReqVO reqVO = randomPojo(AssessmentMethodLevelCreateReqVO.class);

        // 调用
        Long assessmentMethodLevelId = assessmentMethodLevelService.createAssessmentMethodLevel(reqVO);
        // 断言
        assertNotNull(assessmentMethodLevelId);
        // 校验记录的属性是否正确
        AssessmentMethodLevelDO assessmentMethodLevel = assessmentMethodLevelMapper.selectById(assessmentMethodLevelId);
        assertPojoEquals(reqVO, assessmentMethodLevel);
    }

    @Test
    public void testUpdateAssessmentMethodLevel_success() {
        // mock 数据
        AssessmentMethodLevelDO dbAssessmentMethodLevel = randomPojo(AssessmentMethodLevelDO.class);
        assessmentMethodLevelMapper.insert(dbAssessmentMethodLevel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AssessmentMethodLevelUpdateReqVO reqVO = randomPojo(AssessmentMethodLevelUpdateReqVO.class, o -> {
            o.setId(dbAssessmentMethodLevel.getId()); // 设置更新的 ID
        });

        // 调用
        assessmentMethodLevelService.updateAssessmentMethodLevel(reqVO);
        // 校验是否更新正确
        AssessmentMethodLevelDO assessmentMethodLevel = assessmentMethodLevelMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, assessmentMethodLevel);
    }

    @Test
    public void testUpdateAssessmentMethodLevel_notExists() {
        // 准备参数
        AssessmentMethodLevelUpdateReqVO reqVO = randomPojo(AssessmentMethodLevelUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> assessmentMethodLevelService.updateAssessmentMethodLevel(reqVO), ASSESSMENT_METHOD_LEVEL_NOT_EXISTS);
    }

    @Test
    public void testDeleteAssessmentMethodLevel_success() {
        // mock 数据
        AssessmentMethodLevelDO dbAssessmentMethodLevel = randomPojo(AssessmentMethodLevelDO.class);
        assessmentMethodLevelMapper.insert(dbAssessmentMethodLevel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbAssessmentMethodLevel.getId();

        // 调用
        assessmentMethodLevelService.deleteAssessmentMethodLevel(id);
       // 校验数据不存在了
       assertNull(assessmentMethodLevelMapper.selectById(id));
    }

    @Test
    public void testDeleteAssessmentMethodLevel_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> assessmentMethodLevelService.deleteAssessmentMethodLevel(id), ASSESSMENT_METHOD_LEVEL_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAssessmentMethodLevelPage() {
       // mock 数据
       AssessmentMethodLevelDO dbAssessmentMethodLevel = randomPojo(AssessmentMethodLevelDO.class, o -> { // 等会查询到
           o.setValue(null);
           o.setDegree(null);
           o.setLevel(null);
           o.setColor(null);
       });
       assessmentMethodLevelMapper.insert(dbAssessmentMethodLevel);
       // 测试 value 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setValue(null)));
       // 测试 degree 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setDegree(null)));
       // 测试 level 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setLevel(null)));
       // 测试 color 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setColor(null)));
       // 准备参数
       AssessmentMethodLevelPageReqVO reqVO = new AssessmentMethodLevelPageReqVO();
       reqVO.setValue(null);
       reqVO.setDegree(null);
       reqVO.setLevel(null);
       reqVO.setColor(null);

       // 调用
       PageResult<AssessmentMethodLevelDO> pageResult = assessmentMethodLevelService.getAssessmentMethodLevelPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAssessmentMethodLevel, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAssessmentMethodLevelList() {
       // mock 数据
       AssessmentMethodLevelDO dbAssessmentMethodLevel = randomPojo(AssessmentMethodLevelDO.class, o -> { // 等会查询到
           o.setValue(null);
           o.setDegree(null);
           o.setLevel(null);
           o.setColor(null);
       });
       assessmentMethodLevelMapper.insert(dbAssessmentMethodLevel);
       // 测试 value 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setValue(null)));
       // 测试 degree 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setDegree(null)));
       // 测试 level 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setLevel(null)));
       // 测试 color 不匹配
       assessmentMethodLevelMapper.insert(cloneIgnoreId(dbAssessmentMethodLevel, o -> o.setColor(null)));
       // 准备参数
       AssessmentMethodLevelExportReqVO reqVO = new AssessmentMethodLevelExportReqVO();
       reqVO.setValue(null);
       reqVO.setDegree(null);
       reqVO.setLevel(null);
       reqVO.setColor(null);

       // 调用
       List<AssessmentMethodLevelDO> list = assessmentMethodLevelService.getAssessmentMethodLevelList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbAssessmentMethodLevel, list.get(0));
    }

}
