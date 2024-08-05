package com.sn.platform.module.risk.service.project;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.project.vo.*;
import com.sn.platform.module.risk.convert.project.CheckProjectConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.dal.mysql.project.CheckProjectMapper;
import com.sn.platform.module.risk.service.inspectplanbind.InspectPlanBindService;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.*;

/**
 * 风险-检查项目 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
public class CheckProjectServiceImpl implements CheckProjectService {

    @Resource
    private CheckProjectMapper checkProjectMapper;
    @Resource
    private InspectPlanBindService bindService;

    @Override
    public Long createCheckProject(CheckProjectCreateReqVO createReqVO) {
        // 插入
        CheckProjectDO checkProject = CheckProjectConvert.INSTANCE.convert(createReqVO);
        checkProjectMapper.insert(checkProject);
        // 返回
        return checkProject.getId();
    }

    @Override
    public void updateCheckProject(CheckProjectUpdateReqVO updateReqVO) {
        // 校验存在
        validateCheckProjectExists(updateReqVO.getId());
        // 更新
        CheckProjectDO updateObj = CheckProjectConvert.INSTANCE.convert(updateReqVO);
        checkProjectMapper.updateById(updateObj);
    }

    @Override
    public void deleteCheckProject(Long id) {
        // 校验存在
        validateCheckProjectExists(id);
        // 删除
        checkProjectMapper.deleteById(id);
    }

    private void validateCheckProjectExists(Long id) {
        if (checkProjectMapper.selectById(id) == null) {
            throw exception(CHECK_PROJECT_NOT_EXISTS);
        }
    }

    @Override
    public CheckProjectDO getCheckProject(Long id) {
        return checkProjectMapper.selectById(id);
    }

    @Override
    public List<CheckProjectDO> getCheckProjectList(Collection<Long> ids) {
        return checkProjectMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CheckProjectDO> getCheckProjectPage(CheckProjectPageReqVO pageReqVO) {
        return checkProjectMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CheckProjectDO> getCheckProjectList(CheckProjectExportReqVO exportReqVO) {
        return checkProjectMapper.selectList(exportReqVO);
    }

    @Override
    public List<CheckProjectDO> getCheckProjectList(CheckProjectPageReqVO pageReqVO) {
        return checkProjectMapper.selectList(pageReqVO);
    }

    @Override
    public CheckProjectImportRespVO importCheckProjectList(List<CheckProjectImportExcelVO> checkProjects,
                                                           Boolean isUpdateSupport) {
        if (CollUtil.isEmpty(checkProjects)) {
            throw exception(CHECK_PROJECT_NOT_EXISTS);
        }
        CheckProjectImportRespVO respVO = CheckProjectImportRespVO.of(0, 0, 0);
        checkProjects.forEach(project -> {
            // 校验，判断是否有不符合的原因
            try {
                validateCheckProjectForCreateOrUpdate(project.getName(),
                                                      project.getVulnerabilityTypeId(),
                                                      project.getVulnerabilityTypeName(),
                                                      project.getStandard(),
                                                      project.getInspectBasis(),
                                                      project.getJudgingReference(),
                                                      project.getVulnerabilityLevel(),
                                                      project.getCheckbox1(),
                                                      project.getCheckbox2());
            } catch (ServiceException ex) {
                log.warn("校验不通过: [{}], 原因: [{}]", project, ex.getMessage());
                respVO.setFailure(respVO.getFailure() + 1);
                return;
            }
            CheckProjectDO updateObj = CheckProjectConvert.INSTANCE.convert(project);
            checkProjectMapper.insert(updateObj);
            respVO.setInsert(respVO.getInsert() + 1);
        });
        return respVO;
    }
    
    @Override
    public List<CheckProjectDO> getAllCheckProjectList() {
        return checkProjectMapper.selectList(new CheckProjectExportReqVO());
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteBatchCheckProject(Collection<Long> ids) {
        ids.forEach(this::deleteCheckProject);
    }
    
    @Override
    public List<CheckProjectDO> getCheckProjectByPlanId(Long planId) {
        InspectPlanBindExportReqVO inspectPlanBindExportReqVO = new InspectPlanBindExportReqVO();
        inspectPlanBindExportReqVO.setPlanId(planId);
        List<InspectPlanBindDO> bindList = bindService.getInspectPlanBindList(inspectPlanBindExportReqVO);
        return bindList.stream()
                .map(InspectPlanBindDO::getProjectId)
                .map(this::getCheckProject)
                .collect(Collectors.toList());
    }
    
    private void validateCheckProjectForCreateOrUpdate(String name,
                                                       Long vulnerabilityTypeId,
                                                       String vulnerabilityTypeName,
                                                       String standard,
                                                       String inspectBasis,
                                                       String judgingReference,
                                                       Integer vulnerabilityLevel,
                                                       String checkbox1,
                                                       String checkbox2) {
        if (StringUtils.isBlank(name)) {
            throw exception(CHECK_PROJECT_NAME_EMPTY);
        }
        //项目名称长度校验
        if (name.length() > 25){
            throw exception(CHECK_PROJECT_NAME_TOO_LONG);
        }
        if (ObjectUtil.isNull(vulnerabilityTypeId)) {
            throw exception(CHECK_PROJECT_TYPE_ID_IS_NULL);
        }
        if (StringUtils.isBlank(vulnerabilityTypeName)) {
            throw exception(CHECK_PROJECT_TYPE_NAME_EMPTY);
        }
        if (StringUtils.isBlank(standard)) {
            throw exception(CHECK_PROJECT_STANDARD_EMPTY);
        }
        if (standard.length() > 200) {
            throw exception(CHECK_PROJECT_STANDARD_TOO_LONG);
        }
        //检查依据不为空时的长度校验
        if (!StringUtils.isBlank(inspectBasis) && inspectBasis.length() > 200){
            throw exception(CHECK_PROJECT_INSPECT_BASIS_TOO_LONG);
        }
        //重大隐患判断依据不为空时的长度校验
        if (!StringUtils.isBlank(judgingReference) && judgingReference.length() > 200){
            throw exception(CHECK_PROJECT_JUDGING_REFERENCE_TOO_LONG);
        }
        if (ObjectUtil.isNull(vulnerabilityLevel)) {
            throw exception(CHECK_PROJECT_LEVEL_IS_NULL);
        }
        if (StringUtils.isBlank(checkbox1) || StringUtils.isBlank(checkbox2)) {
            throw exception(CHECK_PROJECT_CHECKBOX_EMPTY);
        }
    }


}
