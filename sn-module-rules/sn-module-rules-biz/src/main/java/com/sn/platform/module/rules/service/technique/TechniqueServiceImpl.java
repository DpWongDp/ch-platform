package com.sn.platform.module.rules.service.technique;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniquePageReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueUpdateReqVO;
import com.sn.platform.module.rules.convert.technique.TechniqueConvert;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import com.sn.platform.module.rules.dal.mysql.technique.TechniqueMapper;
import com.sn.platform.module.rules.service.techniquedevice.TechniqueDeviceService;
import com.sn.platform.module.rules.service.techniquevolume.TechniqueVolumeService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.TECHNIQUE_NOT_EXISTS;

/**
 * 生产工艺 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class TechniqueServiceImpl implements TechniqueService {
    
    @Resource
    private TechniqueMapper techniqueMapper;
    @Resource
    private TechniqueDeviceService techniqueDeviceService;
    @Resource
    private TechniqueVolumeService techniqueVolumeService;
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public String createTechnique(TechniqueCreateReqVO createReqVO) {
        // 插入
        TechniqueDO technique = TechniqueConvert.INSTANCE.convert(createReqVO);
        techniqueMapper.insert(technique);
        
        String planDetailCode = createReqVO.getPlanDetailCode();
        String planDetailName = createReqVO.getPlanDetailName();
        
        // 删除工艺设备 + 工艺物量信息
        techniqueDeviceService.deleteByCode(planDetailCode);
        techniqueVolumeService.deleteByCode(planDetailCode);
        
        // 填充工艺设备参数，并保存
        if (!CollectionUtils.isEmpty(createReqVO.getDeviceList())) {
            createReqVO.getDeviceList()
                    .stream().peek(dev -> {
                        dev.setPlanDetailCode(planDetailCode);
                        dev.setPlanDetailName(planDetailName);
                    })
                    .forEach(techniqueDeviceService::createTechniqueDevice);
        }
        
        // 填充工艺物量参数，并保存
        if (!CollectionUtils.isEmpty(createReqVO.getVolumeList())) {
            createReqVO.getVolumeList()
                    .parallelStream()
                    .peek(vol -> {
                        vol.setPlanDetailCode(planDetailCode);
                        vol.setPlanDetailName(planDetailName);
                    })
                    .forEach(techniqueVolumeService::createTechniqueVolume);
        }
        
        // 返回
        return technique.getId();
    }
    
    @Override
    public void updateTechnique(TechniqueUpdateReqVO updateReqVO) {
        // 校验存在
        validateTechniqueExists(updateReqVO.getId());
        // 更新
        TechniqueDO updateObj = TechniqueConvert.INSTANCE.convert(updateReqVO);
        techniqueMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteTechnique(String id) {
        // 校验存在
        validateTechniqueExists(id);
        // 删除
        techniqueMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private TechniqueDO validateTechniqueExists(String id) {
        TechniqueDO result = techniqueMapper.selectById(id);
        if (result == null) {
            throw exception(TECHNIQUE_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchTechnique(Set<String> ids) {
        // 校验存在
        validateTechniqueExists(ids);
        // 删除
        techniqueMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<TechniqueDO> validateTechniqueExists(Set<String> ids) {
        List<TechniqueDO> resultList = techniqueMapper
                .selectList(TechniqueDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(TechniqueDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    TECHNIQUE_NOT_EXISTS.getCode(),
                    TECHNIQUE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public TechniqueDO getTechnique(String id) {
        return techniqueMapper.selectById(id);
    }
    
    @Override
    public List<TechniqueDO> getTechniqueList(Collection<String> ids) {
        return techniqueMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<TechniqueDO> getTechniquePage(TechniquePageReqVO pageReqVO) {
        return techniqueMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<TechniqueDO> getTechniqueList(TechniqueExportReqVO exportReqVO) {
        return techniqueMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<TechniqueDO> getAllTechniqueList() {
        return techniqueMapper.selectList(new TechniqueExportReqVO());
    }
    
    @Override
    public BaseMapperX<TechniqueDO> getBaseMapper() {
        return techniqueMapper;
    }
    
}
