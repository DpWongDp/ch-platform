package com.sn.platform.module.risk.service.bind;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FromProjectBindExportReqVO;
import com.sn.platform.module.risk.convert.bind.FromProjectBindConvert;
import com.sn.platform.module.risk.dal.dataobject.bind.FormProjectBindDO;
import com.sn.platform.module.risk.dal.mysql.bind.FormProjectBindMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.FROM_PROJECT_BIND_NOT_EXISTS;

/**
 * 风险-项目检查表&检查项目关系 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class FromProjectBindServiceImpl extends ServiceImpl<FormProjectBindMapper, FormProjectBindDO>
        implements FromProjectBindService {

    @Resource
    private FormProjectBindMapper formProjectBindMapper;

    @Override
    public Long createFromProjectBind(FormProjectBindCreateReqVO createReqVO) {
        // 插入
        FormProjectBindDO fromProjectBind = FromProjectBindConvert.INSTANCE.convert(createReqVO);
        formProjectBindMapper.insert(fromProjectBind);
        // 返回
        return fromProjectBind.getId();
    }

    @Override
    public void updateFromProjectBind(FormProjectBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateFromProjectBindExists(updateReqVO.getId());
        // 更新
        FormProjectBindDO updateObj = FromProjectBindConvert.INSTANCE.convert(updateReqVO);
        formProjectBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteFromProjectBind(Long id) {
        // 校验存在
        validateFromProjectBindExists(id);
        // 删除
        formProjectBindMapper.deleteById(id);
    }

    private void validateFromProjectBindExists(Long id) {
        if (formProjectBindMapper.selectById(id) == null) {
            throw exception(FROM_PROJECT_BIND_NOT_EXISTS);
        }
    }

    @Override
    public FormProjectBindDO getFromProjectBind(Long id) {
        return formProjectBindMapper.selectById(id);
    }

    @Override
    public List<FormProjectBindDO> getFromProjectBindList(Collection<Long> ids) {
        return formProjectBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<FormProjectBindDO> getFromProjectBindPage(FormProjectBindPageReqVO pageReqVO) {
        return formProjectBindMapper.selectPage(pageReqVO);
    }

    @Override
    public List<FormProjectBindDO> getFromProjectBindList(FromProjectBindExportReqVO exportReqVO) {
        return formProjectBindMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<FormProjectBindDO> getProjectByFormId(Collection<Long> formIds) {
        return formProjectBindMapper.selectList(FormProjectBindDO::getInfoId, formIds);
    }
    
}
