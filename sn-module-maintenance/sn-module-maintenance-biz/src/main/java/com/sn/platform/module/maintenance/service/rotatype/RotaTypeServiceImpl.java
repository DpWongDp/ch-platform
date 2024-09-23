package com.sn.platform.module.maintenance.service.rotatype;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeUpdateReqVO;
import com.sn.platform.module.maintenance.convert.rotatype.RotaTypeConvert;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import com.sn.platform.module.maintenance.dal.mysql.rotaduty.RotaDutyMapper;
import com.sn.platform.module.maintenance.dal.mysql.rotatype.RotaTypeMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.*;

/**
 * 班次类型管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class RotaTypeServiceImpl implements RotaTypeService {

    @Resource
    private RotaTypeMapper rotaTypeMapper;
    @Resource
    private RotaDutyMapper dutyMapper;

    @Override
    public Long createRotaType(RotaTypeCreateReqVO createReqVO) {

        // 插入
        RotaTypeDO rotaType = RotaTypeConvert.INSTANCE.convert(createReqVO);
        LambdaQueryWrapper<RotaTypeDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,RotaTypeDO::getName,rotaType.getName());
        lqw.eq(true,RotaTypeDO::getStartTime,rotaType.getStartTime());
        lqw.eq(true,RotaTypeDO::getEndTime,rotaType.getEndTime());
        lqw.eq(true,RotaTypeDO::getIsEnable,rotaType.getIsEnable());
        Long count=rotaTypeMapper.selectCount(lqw);
        if (count<1){
            rotaTypeMapper.insert(rotaType);
        }else {
            throw exception(ROTA_TYPE_EXISTS);
        }

        // 返回
        return rotaType.getId();
    }

    @Override
    public void updateRotaType(RotaTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateUpdateRotaTypeExists(updateReqVO.getId());
        // 更新
        RotaTypeDO updateObj = RotaTypeConvert.INSTANCE.convert(updateReqVO);
        rotaTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteRotaType(Long id) {
        // 校验存在
        validateRotaTypeExists(id);
        // 删除
        rotaTypeMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private RotaTypeDO validateRotaTypeExists(Long id) {
        RotaTypeDO result = rotaTypeMapper.selectById(id);
        if (result == null) {
            throw exception(ROTA_TYPE_NOT_EXISTS);
        }
        LambdaQueryWrapper<RotaDutyDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,RotaDutyDO::getTypeId,id);
       Long total=dutyMapper.selectCount(lqw);
       if (total>0){
           throw exception(ROTA_DUTY_TYPE_NOT_EXISTS);
       }
        return result;
    }

    @SuppressWarnings("ALL")
    private RotaTypeDO validateUpdateRotaTypeExists(Long id) {
        RotaTypeDO result = rotaTypeMapper.selectById(id);
        if (result == null) {
            throw exception(ROTA_TYPE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchRotaType(Set<Long> ids) {
        // 校验存在
        validateRotaTypeExists(ids);
        // 删除
        rotaTypeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<RotaTypeDO> validateRotaTypeExists(Set<Long> ids) {
        List<RotaTypeDO> resultList = rotaTypeMapper
            .selectList(RotaTypeDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(RotaTypeDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ROTA_TYPE_NOT_EXISTS.getCode(),
            ROTA_TYPE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public RotaTypeDO getRotaType(Long id) {
        return rotaTypeMapper.selectById(id);
    }

    @Override
    public List<RotaTypeDO> getRotaTypeList(Collection<Long> ids) {
        return rotaTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<RotaTypeDO> getRotaTypePage(RotaTypePageReqVO pageReqVO) {
        return rotaTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RotaTypeDO> getRotaTypeList(RotaTypeExportReqVO exportReqVO) {
        return rotaTypeMapper.selectList(exportReqVO);
    }

    @Override
    public List<RotaTypeDO> getAllRotaTypeList() {
        return rotaTypeMapper.selectList(new RotaTypeExportReqVO());
    }

}
