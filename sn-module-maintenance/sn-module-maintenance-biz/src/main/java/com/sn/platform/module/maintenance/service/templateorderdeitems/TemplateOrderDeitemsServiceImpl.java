package com.sn.platform.module.maintenance.service.templateorderdeitems;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsUpdateReqVO;
import com.sn.platform.module.maintenance.convert.templateorderdeitems.TemplateOrderDeitemsConvert;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.mysql.templateorderdeitems.TemplateOrderDeitemsMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.TEMPLATE_ORDER_DEITEMS_NOT_EXISTS;

/**
 * 工单关联设备填写管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TemplateOrderDeitemsServiceImpl implements TemplateOrderDeitemsService {

    @Resource
    private TemplateOrderDeitemsMapper templateOrderDeitemsMapper;

    @Override
    public Long createTemplateOrderDeitems(TemplateOrderDeitemsCreateReqVO createReqVO) {
        // 插入
        TemplateOrderDeitemsDO templateOrderDeitems = TemplateOrderDeitemsConvert.INSTANCE.convert(createReqVO);
        templateOrderDeitemsMapper.insert(templateOrderDeitems);
        // 返回
        return templateOrderDeitems.getId();
    }

    @Override
    public void updateTemplateOrderDeitems(TemplateOrderDeitemsUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateOrderDeitemsExists(updateReqVO.getId());
        // 更新
        TemplateOrderDeitemsDO updateObj = TemplateOrderDeitemsConvert.INSTANCE.convert(updateReqVO);
        templateOrderDeitemsMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplateOrderDeitems(Long id) {
        // 校验存在
        validateTemplateOrderDeitemsExists(id);
        // 删除
        templateOrderDeitemsMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private TemplateOrderDeitemsDO validateTemplateOrderDeitemsExists(Long id) {
        TemplateOrderDeitemsDO result = templateOrderDeitemsMapper.selectById(id);
        if (result == null) {
            throw exception(TEMPLATE_ORDER_DEITEMS_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchTemplateOrderDeitems(Set<Long> ids) {
        // 校验存在
        validateTemplateOrderDeitemsExists(ids);
        // 删除
        templateOrderDeitemsMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<TemplateOrderDeitemsDO> validateTemplateOrderDeitemsExists(Set<Long> ids) {
        List<TemplateOrderDeitemsDO> resultList = templateOrderDeitemsMapper
            .selectList(TemplateOrderDeitemsDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(TemplateOrderDeitemsDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TEMPLATE_ORDER_DEITEMS_NOT_EXISTS.getCode(),
            TEMPLATE_ORDER_DEITEMS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public TemplateOrderDeitemsDO getTemplateOrderDeitems(Long id) {
        return templateOrderDeitemsMapper.selectById(id);
    }

    @Override
    public List<TemplateOrderDeitemsDO> getTemplateOrderDeitemsList(Collection<Long> ids) {
        return templateOrderDeitemsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplateOrderDeitemsDO> getTemplateOrderDeitemsPage(TemplateOrderDeitemsPageReqVO pageReqVO) {
        return templateOrderDeitemsMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TemplateOrderDeitemsDO> getTemplateOrderDeitemsList(TemplateOrderDeitemsExportReqVO exportReqVO) {
        return templateOrderDeitemsMapper.selectList(exportReqVO);
    }

}
