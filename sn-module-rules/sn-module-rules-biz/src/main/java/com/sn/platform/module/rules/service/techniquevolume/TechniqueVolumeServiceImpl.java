package com.sn.platform.module.rules.service.techniquevolume;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumePageReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeUpdateReqVO;
import com.sn.platform.module.rules.convert.techniquevolume.TechniqueVolumeConvert;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import com.sn.platform.module.rules.dal.mysql.techniquevolume.TechniqueVolumeMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.TECHNIQUE_VOLUME_NOT_EXISTS;

/**
 * 生产工艺物量 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class TechniqueVolumeServiceImpl implements TechniqueVolumeService {
    
    @Resource
    private TechniqueVolumeMapper techniqueVolumeMapper;
    
    @Override
    public String createTechniqueVolume(TechniqueVolumeCreateReqVO createReqVO) {
        // 插入
        TechniqueVolumeDO techniqueVolume = TechniqueVolumeConvert.INSTANCE.convert(createReqVO);
        techniqueVolumeMapper.insert(techniqueVolume);
        // 返回
        return techniqueVolume.getId();
    }
    
    @Override
    public void updateTechniqueVolume(TechniqueVolumeUpdateReqVO updateReqVO) {
        // 校验存在
        validateTechniqueVolumeExists(updateReqVO.getId());
        // 更新
        TechniqueVolumeDO updateObj = TechniqueVolumeConvert.INSTANCE.convert(updateReqVO);
        techniqueVolumeMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteTechniqueVolume(String id) {
        // 校验存在
        validateTechniqueVolumeExists(id);
        // 删除
        techniqueVolumeMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private TechniqueVolumeDO validateTechniqueVolumeExists(String id) {
        TechniqueVolumeDO result = techniqueVolumeMapper.selectById(id);
        if (result == null) {
            throw exception(TECHNIQUE_VOLUME_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchTechniqueVolume(Set<String> ids) {
        // 校验存在
        validateTechniqueVolumeExists(ids);
        // 删除
        techniqueVolumeMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<TechniqueVolumeDO> validateTechniqueVolumeExists(Set<String> ids) {
        List<TechniqueVolumeDO> resultList = techniqueVolumeMapper
                .selectList(TechniqueVolumeDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(TechniqueVolumeDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    TECHNIQUE_VOLUME_NOT_EXISTS.getCode(),
                    TECHNIQUE_VOLUME_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public TechniqueVolumeDO getTechniqueVolume(String id) {
        return techniqueVolumeMapper.selectById(id);
    }
    
    @Override
    public List<TechniqueVolumeDO> getTechniqueVolumeList(Collection<String> ids) {
        return techniqueVolumeMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<TechniqueVolumeDO> getTechniqueVolumePage(TechniqueVolumePageReqVO pageReqVO) {
        return techniqueVolumeMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<TechniqueVolumeDO> getTechniqueVolumeList(TechniqueVolumeExportReqVO exportReqVO) {
        return techniqueVolumeMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<TechniqueVolumeDO> getAllTechniqueVolumeList() {
        return techniqueVolumeMapper.selectList(new TechniqueVolumeExportReqVO());
    }
    
    @Override
    public BaseMapperX<TechniqueVolumeDO> getBaseMapper() {
        return techniqueVolumeMapper;
    }
    
    @Override
    public void deleteByCode(String planDetailCode) {
        if (StrUtil.isBlankIfStr(planDetailCode)) {
            throw exception(TECHNIQUE_VOLUME_NOT_EXISTS);
        }
        techniqueVolumeMapper.delete(
                Wrappers.lambdaQuery(TechniqueVolumeDO.class)
                        .eq(TechniqueVolumeDO::getPlanDetailCode, planDetailCode)
        );
    }
    
}
