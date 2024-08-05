package com.sn.platform.module.assets.service.quantitytype;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeUpdateReqVO;
import com.sn.platform.module.assets.convert.quantitytype.QuantityTypeConvert;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import com.sn.platform.module.assets.dal.mysql.quantitytype.QuantityTypeMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.QUANTITY_TYPE_NOT_EXISTS;

/**
 * 物量类型宏观 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class QuantityTypeServiceImpl implements QuantityTypeService {

    @Resource
    private QuantityTypeMapper quantityTypeMapper;

    @Override
    public Long createQuantityType(QuantityTypeCreateReqVO createReqVO) {
        // 插入
        QuantityTypeDO quantityType = QuantityTypeConvert.INSTANCE.convert(createReqVO);
        quantityTypeMapper.insert(quantityType);
        // 返回
        return quantityType.getId();
    }

    @Override
    public void updateQuantityType(QuantityTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateQuantityTypeExists(updateReqVO.getId());
        // 更新
        QuantityTypeDO updateObj = QuantityTypeConvert.INSTANCE.convert(updateReqVO);
        quantityTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteQuantityType(Long id) {
        // 校验存在
        validateQuantityTypeExists(id);
        // 删除
        quantityTypeMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private QuantityTypeDO validateQuantityTypeExists(Long id) {
        QuantityTypeDO result = quantityTypeMapper.selectById(id);
        if (result == null) {
            throw exception(QUANTITY_TYPE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchQuantityType(Set<Long> ids) {
        // 校验存在
        validateQuantityTypeExists(ids);
        // 删除
        quantityTypeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<QuantityTypeDO> validateQuantityTypeExists(Set<Long> ids) {
        List<QuantityTypeDO> resultList = quantityTypeMapper
            .selectList(QuantityTypeDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(QuantityTypeDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            QUANTITY_TYPE_NOT_EXISTS.getCode(),
            QUANTITY_TYPE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public QuantityTypeDO getQuantityType(Long id) {
        return quantityTypeMapper.selectById(id);
    }

    @Override
    public List<QuantityTypeDO> getQuantityTypeList(Collection<Long> ids) {
        return quantityTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<QuantityTypeDO> getQuantityTypePage(QuantityTypePageReqVO pageReqVO) {
        return quantityTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<QuantityTypeDO> getQuantityTypeList(QuantityTypeExportReqVO exportReqVO) {
        return quantityTypeMapper.selectList(exportReqVO);
    }

    @Override
    public List<QuantityTypeDO> getAllQuantityTypeList() {
        return quantityTypeMapper.selectList(new QuantityTypeExportReqVO());
    }

}
