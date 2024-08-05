package com.sn.platform.module.risk.service.form;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.form.vo.*;
import com.sn.platform.module.risk.convert.bind.FromProjectBindConvert;
import com.sn.platform.module.risk.convert.form.FormInfoConvert;
import com.sn.platform.module.risk.dal.dataobject.bind.FormProjectBindDO;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.dal.mysql.form.FormInfoMapper;
import com.sn.platform.module.risk.service.bind.FromProjectBindService;
import com.sn.platform.module.risk.service.project.CheckProjectService;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.*;

/**
 * 风险-检查 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
public class FormInfoServiceImpl implements FormInfoService {
    
    @Resource
    private FormInfoMapper formInfoMapper;
    @Resource
    private FromProjectBindService bindService;
    @Resource
    private CheckProjectService projectService;
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long createFormInfo(FormInfoCreateReqVO createReqVO) {
        if (ObjectUtil.isNull(createReqVO)) {
            throw exception(CHECK_PROJECT_INFO_EMPTY);
        }
        // 插入
        FormInfoDO formInfo = FormInfoConvert.INSTANCE.convert(createReqVO);
        formInfoMapper.insert(formInfo);
        
        // 删除项目绑定信息
        bindService.getFromProjectBindList(Collections.singletonList(formInfo.getId()))
                .stream().map(FormProjectBindDO::getId)
                .forEach(bindService::deleteFromProjectBind);
        
        // 保存新的权限
        if (CollUtil.isEmpty(createReqVO.getProjectIds())) {
            throw exception(FORM_INFO_NOT_EXISTS);
        }
        createReqVO.getProjectIds()
                .stream()
                .map(id -> FromProjectBindConvert.INSTANCE.convert(formInfo, id))
                .forEach(bindService::createFromProjectBind);
        
        // 返回
        return formInfo.getId();
    }
    
    @Override
    public void updateFormInfo(FormInfoUpdateReqVO updateReqVO) {
        // 校验存在
        validateFormInfoExists(updateReqVO.getId());
        // 更新
        FormInfoDO updateObj = FormInfoConvert.INSTANCE.convert(updateReqVO);
        // 2024年4月22日: 转换了类型需要重新编辑((1作业/ 岗位隐患排查, 2设备隐患排查))
        if (ObjectUtil.equal(1, updateObj.getType())) {
            updateObj.setDeviceType(StrUtil.EMPTY);
        }
        formInfoMapper.updateById(updateObj);
        
        // 删除项目绑定信息
        bindService.getFromProjectBindList(Collections.singletonList(updateObj.getId()))
                .stream().map(FormProjectBindDO::getId)
                .forEach(bindService::deleteFromProjectBind);
        
        // 保存新的权限
        if (CollUtil.isEmpty(updateReqVO.getProjectIds())) {
            throw exception(FORM_INFO_PROJECT_EMPTY);
        }
        updateReqVO.getProjectIds()
                .stream()
                .map(id -> FromProjectBindConvert.INSTANCE.convert(updateObj, id))
                .forEach(bindService::createFromProjectBind);
    }
    
    @Override
    public void deleteFormInfo(Long id) {
        // 校验存在
        validateFormInfoExists(id);
        // 删除项目绑定信息
        bindService.getFromProjectBindList(Collections.singletonList(id))
                .stream().map(FormProjectBindDO::getId)
                .forEach(bindService::deleteFromProjectBind);
        // 删除
        formInfoMapper.deleteById(id);
    }
    
    private void validateFormInfoExists(Long id) {
        if (formInfoMapper.selectById(id) == null) {
            throw exception(FORM_INFO_NOT_EXISTS);
        }
    }
    
    @Override
    public FormInfoDO getFormInfo(Long id) {
        return formInfoMapper.selectById(id);
    }
    
    @Override
    public List<FormInfoDO> getFormInfoList(Collection<Long> ids) {
        return formInfoMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<FormInfoDO> getFormInfoPage(FormInfoPageReqVO pageReqVO) {
        return formInfoMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<FormInfoDO> getFormInfoList(FormInfoExportReqVO exportReqVO) {
        return formInfoMapper.selectList(exportReqVO);
    }
    
    @Override
    public FormInfoImportRespVO importFormInfoList(List<FormInfoImportExcelVO> importFormInfos, Boolean isUpdateSupport) {
        if (CollUtil.isEmpty(importFormInfos)) {
            throw exception(FROM_PROJECT_BIND_IMPORT_LIST_IS_EMPTY);
        }
        FormInfoImportRespVO respVO = FormInfoImportRespVO
                .builder()
                .insert(0)
                .update(0)
                .failure(0)
                .build();
        importFormInfos.forEach(importFormInfo -> {
            // 校验，判断是否有不符合的原因
            try {
                validateFormInfoForCreateOrUpdate(importFormInfo.getName(),
                        importFormInfo.getType(),
                        importFormInfo.getCode(),
                        importFormInfo.getEnabled());
            } catch (ServiceException ex) {
                log.warn("校验检查表出现错误: [{}]", ex.getMessage());
                respVO.setFailure(respVO.getFailure() + 1);
                return;
            }
            FormInfoDO updateFormInfo = FormInfoConvert.INSTANCE.convert(importFormInfo);
            formInfoMapper.insert(updateFormInfo);
            respVO.setInsert(respVO.getInsert() + 1);
        });
        return respVO;
    }
    
    @Override
    public List<CheckProjectDO> getProjectsByFormId(Collection<Long> formIds) {
        List<FormProjectBindDO> bindDOList = bindService.getProjectByFormId(formIds);
        Set<Long> projectIds = bindDOList.stream().map(FormProjectBindDO::getItemId).collect(Collectors.toSet());
        if (projectIds.isEmpty()) {
            // throw new ServiceException(INTERNAL_SERVER_ERROR.getCode(), "无效 formIds");
            log.warn("当前检查表：[{}] 没有绑定检查项目", JSONObject.toJSON(formIds));
            return Collections.emptyList();
        }
        return projectService.getCheckProjectList(projectIds);
    }
    
    private void validateFormInfoForCreateOrUpdate(String name, Integer type, String code, Integer enabled) {
        if (StringUtils.isBlank(name)) {
            throw exception(FORM_INFO_BIND_NAME_EMPTY);
        }
        if (ObjectUtil.isNull(type)) {
            throw exception(FORM_INFO_BIND_NAME_EMPTY);
        }
        if (StringUtils.isBlank(code)) {
            throw exception(FROM_INFO_BIND_CODE_EMPTY);
        }
        if (ObjectUtil.isNull(enabled)) {
            throw exception(FROM_INFO_BIND_ENABLED_IS_NULL);
        }
    }
    
}
