package com.sn.platform.module.rules.service.manufacturingtechnique;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniquePageReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueUpdateReqVO;
import com.sn.platform.module.rules.convert.manufacturingtechnique.ManufacturingTechniqueConvert;
import com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique.ManufacturingTechniqueDO;
import com.sn.platform.module.rules.dal.mysql.manufacturingtechnique.ManufacturingTechniqueMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.MANUFACTURING_TECHNIQUE_NOT_EXISTS;

/**
 * MES生产工艺 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ManufacturingTechniqueServiceImpl implements ManufacturingTechniqueService {

    @Resource
    private ManufacturingTechniqueMapper manufacturingTechniqueMapper;

    @Override
    public String createManufacturingTechnique(ManufacturingTechniqueCreateReqVO createReqVO) {
        // 插入
        ManufacturingTechniqueDO manufacturingTechnique = ManufacturingTechniqueConvert.INSTANCE.convert(createReqVO);
        manufacturingTechniqueMapper.insert(manufacturingTechnique);
        // 返回
        return manufacturingTechnique.getId();
    }

    @Override
    public void updateManufacturingTechnique(ManufacturingTechniqueUpdateReqVO updateReqVO) {
        // 校验存在
        validateManufacturingTechniqueExists(updateReqVO.getId());
        // 更新
        ManufacturingTechniqueDO updateObj = ManufacturingTechniqueConvert.INSTANCE.convert(updateReqVO);
        manufacturingTechniqueMapper.updateById(updateObj);
    }

    @Override
    public void deleteManufacturingTechnique(String id) {
        // 校验存在
        validateManufacturingTechniqueExists(id);
        // 删除
        manufacturingTechniqueMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ManufacturingTechniqueDO validateManufacturingTechniqueExists(String id) {
        ManufacturingTechniqueDO result = manufacturingTechniqueMapper.selectById(id);
        if (result == null) {
            throw exception(MANUFACTURING_TECHNIQUE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchManufacturingTechnique(Set<String> ids) {
        // 校验存在
        validateManufacturingTechniqueExists(ids);
        // 删除
        manufacturingTechniqueMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ManufacturingTechniqueDO> validateManufacturingTechniqueExists(Set<String> ids) {
        List<ManufacturingTechniqueDO> resultList = manufacturingTechniqueMapper
            .selectList(ManufacturingTechniqueDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(ManufacturingTechniqueDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            MANUFACTURING_TECHNIQUE_NOT_EXISTS.getCode(),
            MANUFACTURING_TECHNIQUE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ManufacturingTechniqueDO getManufacturingTechnique(String id) {
        return manufacturingTechniqueMapper.selectById(id);
    }

    @Override
    public List<ManufacturingTechniqueDO> getManufacturingTechniqueList(Collection<String> ids) {
        return manufacturingTechniqueMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ManufacturingTechniqueDO> getManufacturingTechniquePage(ManufacturingTechniquePageReqVO pageReqVO) {
        return manufacturingTechniqueMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ManufacturingTechniqueDO> getManufacturingTechniqueList(ManufacturingTechniqueExportReqVO exportReqVO) {
        return manufacturingTechniqueMapper.selectList(exportReqVO);
    }

    @Override
    public List<ManufacturingTechniqueDO> getAllManufacturingTechniqueList() {
        return manufacturingTechniqueMapper.selectList(new ManufacturingTechniqueExportReqVO());
    }

}
