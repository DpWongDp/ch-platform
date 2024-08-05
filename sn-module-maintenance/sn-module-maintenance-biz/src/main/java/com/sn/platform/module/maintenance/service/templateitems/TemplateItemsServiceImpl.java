package com.sn.platform.module.maintenance.service.templateitems;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsUpdateReqVO;
import com.sn.platform.module.maintenance.convert.templateitems.TemplateItemsConvert;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import com.sn.platform.module.maintenance.dal.mysql.templateitems.TemplateItemsMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.TEMPLATE_ITEMS_NOT_EXISTS;

/**
 * 保养标准关联工具 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TemplateItemsServiceImpl implements TemplateItemsService {

    @Resource
    private TemplateItemsMapper templateItemsMapper;

    @Override
    public Long createTemplateItems(TemplateItemsCreateReqVO createReqVO) {
        // 插入
        TemplateItemsDO templateItems = TemplateItemsConvert.INSTANCE.convert(createReqVO);
        templateItemsMapper.insert(templateItems);
        // 返回
        return templateItems.getId();
    }

    @Override
    public void updateTemplateItems(TemplateItemsUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateItemsExists(updateReqVO.getId());
        // 更新
        TemplateItemsDO updateObj = TemplateItemsConvert.INSTANCE.convert(updateReqVO);
        templateItemsMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplateItems(Long id) {
        // 校验存在
        validateTemplateItemsExists(id);
        // 删除
        templateItemsMapper.deleteById(id);
    }

    private void validateTemplateItemsExists(Long id) {
        if (templateItemsMapper.selectById(id) == null) {
            throw exception(TEMPLATE_ITEMS_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTemplateItems(Set<Long> ids) {
        // 校验存在
        validateTemplateItemsExists(ids);
        // 删除
        templateItemsMapper.deleteBatchIds(ids);
    }

    private void validateTemplateItemsExists(Set<Long> ids) {
        Set<Long> idResult = templateItemsMapper
            .selectList(TemplateItemsDO::getId, ids)
            .stream()
            .map(TemplateItemsDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TEMPLATE_ITEMS_NOT_EXISTS.getCode(),
            TEMPLATE_ITEMS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TemplateItemsDO getTemplateItems(Long id) {
        return templateItemsMapper.selectById(id);
    }

    @Override
    public List<TemplateItemsDO> getTemplateItemsList(Collection<Long> ids) {
        return templateItemsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplateItemsDO> getTemplateItemsPage(TemplateItemsPageReqVO pageReqVO) {
        return templateItemsMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TemplateItemsDO> getTemplateItemsList(TemplateItemsExportReqVO exportReqVO) {
        return templateItemsMapper.selectList(exportReqVO);
    }

}
