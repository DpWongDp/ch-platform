package com.sn.platform.module.rules.service.techniquedevice;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDevicePageReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceUpdateReqVO;
import com.sn.platform.module.rules.convert.techniquedevice.TechniqueDeviceConvert;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import com.sn.platform.module.rules.dal.mysql.techniquedevice.TechniqueDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.TECHNIQUE_DEVICE_NOT_EXISTS;

/**
 * 生产工艺设备 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class TechniqueDeviceServiceImpl implements TechniqueDeviceService {
    
    @Resource
    private TechniqueDeviceMapper techniqueDeviceMapper;
    
    @Override
    public String createTechniqueDevice(TechniqueDeviceCreateReqVO createReqVO) {
        // 插入
        TechniqueDeviceDO techniqueDevice = TechniqueDeviceConvert.INSTANCE.convert(createReqVO);
        techniqueDeviceMapper.insert(techniqueDevice);
        // 返回
        return techniqueDevice.getId();
    }
    
    @Override
    public void updateTechniqueDevice(TechniqueDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validateTechniqueDeviceExists(updateReqVO.getId());
        // 更新
        TechniqueDeviceDO updateObj = TechniqueDeviceConvert.INSTANCE.convert(updateReqVO);
        techniqueDeviceMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteTechniqueDevice(String id) {
        // 校验存在
        validateTechniqueDeviceExists(id);
        // 删除
        techniqueDeviceMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private TechniqueDeviceDO validateTechniqueDeviceExists(String id) {
        TechniqueDeviceDO result = techniqueDeviceMapper.selectById(id);
        if (result == null) {
            throw exception(TECHNIQUE_DEVICE_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchTechniqueDevice(Set<String> ids) {
        // 校验存在
        validateTechniqueDeviceExists(ids);
        // 删除
        techniqueDeviceMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<TechniqueDeviceDO> validateTechniqueDeviceExists(Set<String> ids) {
        List<TechniqueDeviceDO> resultList = techniqueDeviceMapper
                .selectList(TechniqueDeviceDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(TechniqueDeviceDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    TECHNIQUE_DEVICE_NOT_EXISTS.getCode(),
                    TECHNIQUE_DEVICE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public TechniqueDeviceDO getTechniqueDevice(String id) {
        return techniqueDeviceMapper.selectById(id);
    }
    
    @Override
    public List<TechniqueDeviceDO> getTechniqueDeviceList(Collection<String> ids) {
        return techniqueDeviceMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<TechniqueDeviceDO> getTechniqueDevicePage(TechniqueDevicePageReqVO pageReqVO) {
        return techniqueDeviceMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<TechniqueDeviceDO> getTechniqueDeviceList(TechniqueDeviceExportReqVO exportReqVO) {
        return techniqueDeviceMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<TechniqueDeviceDO> getAllTechniqueDeviceList() {
        return techniqueDeviceMapper.selectList(new TechniqueDeviceExportReqVO());
    }
    
    @Override
    public BaseMapperX<TechniqueDeviceDO> getBaseMapper() {
        return techniqueDeviceMapper;
    }
    
    @Override
    public void deleteByCode(String planDetailCode) {
        if (StrUtil.isBlankIfStr(planDetailCode)) {
            throw exception(TECHNIQUE_DEVICE_NOT_EXISTS);
        }
        techniqueDeviceMapper.delete(
                Wrappers.lambdaQuery(TechniqueDeviceDO.class)
                        .eq(TechniqueDeviceDO::getPlanDetailCode, planDetailCode)
        );
    }
    
}
