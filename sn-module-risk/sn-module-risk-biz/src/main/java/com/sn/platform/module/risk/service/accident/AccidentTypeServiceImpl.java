package com.sn.platform.module.risk.service.accident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypePageReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeUpdateReqVO;
import com.sn.platform.module.risk.convert.accident.AccidentTypeConvert;
import com.sn.platform.module.risk.dal.dataobject.accident.AccidentTypeDO;
import com.sn.platform.module.risk.dal.mysql.accident.AccidentTypeMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ACCIDENT_TYPE_NOT_EXISTS;

/**
 * 安全风险管理-事故类型 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class AccidentTypeServiceImpl implements AccidentTypeService {

    @Resource
    private AccidentTypeMapper accidentTypeMapper;

    @Override
    public Long createAccidentType(AccidentTypeCreateReqVO createReqVO) {
        // 插入
        AccidentTypeDO accidentType = AccidentTypeConvert.INSTANCE.convert(createReqVO);
        accidentTypeMapper.insert(accidentType);
        // 返回
        return accidentType.getId();
    }

    @Override
    public void updateAccidentType(AccidentTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateAccidentTypeExists(updateReqVO.getId());
        // 更新
        AccidentTypeDO updateObj = AccidentTypeConvert.INSTANCE.convert(updateReqVO);
        accidentTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteAccidentType(Long id) {
        // 校验存在
        validateAccidentTypeExists(id);
        // 删除
        accidentTypeMapper.deleteById(id);
    }

    private void validateAccidentTypeExists(Long id) {
        if (accidentTypeMapper.selectById(id) == null) {
            throw exception(ACCIDENT_TYPE_NOT_EXISTS);
        }
    }

    @Override
    public AccidentTypeDO getAccidentType(Long id) {
        return accidentTypeMapper.selectById(id);
    }

    @Override
    public List<AccidentTypeDO> getAccidentTypeList(Collection<Long> ids) {
        return accidentTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AccidentTypeDO> getAccidentTypePage(AccidentTypePageReqVO pageReqVO) {
        return accidentTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AccidentTypeDO> getAccidentTypeList(AccidentTypeExportReqVO exportReqVO) {
        return accidentTypeMapper.selectList(exportReqVO);
    }

}
