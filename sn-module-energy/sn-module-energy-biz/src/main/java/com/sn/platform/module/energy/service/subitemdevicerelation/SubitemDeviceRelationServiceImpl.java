package com.sn.platform.module.energy.service.subitemdevicerelation;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.*;
import com.sn.platform.module.energy.convert.subitemdevicerelation.SubitemDeviceRelationConvert;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.dal.mysql.subitemdevicerelation.SubitemDeviceRelationMapper;
import com.sn.platform.module.energy.service.subitemlevel.SubitemLevelService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.SUBITEM_DEVICE_RELATION_NOT_EXISTS;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.SUBITEM_LEVEL_NOT_EXISTS;

/**
 * 分项用能配置 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class SubitemDeviceRelationServiceImpl implements SubitemDeviceRelationService {
    
    @Resource
    private SubitemDeviceRelationMapper subitemDeviceRelationMapper;
    @Resource
    private SubitemLevelService levelService;
    
    @Override
    public Long createSubitemDeviceRelation(SubitemDeviceRelationCreateReqVO createReqVO) {
        // 校验父级是否存在
        validateSubitemExists(createReqVO.getSubitemId());
        // 插入
        SubitemDeviceRelationDO subitemDeviceRelation = SubitemDeviceRelationConvert.INSTANCE.convert(createReqVO);
        subitemDeviceRelationMapper.insert(subitemDeviceRelation);
        // 返回
        return subitemDeviceRelation.getId();
    }
    
    @SuppressWarnings("ALL")
    private SubitemLevelDO validateSubitemExists(Long subitemId) {
        SubitemLevelDO subitemLevel = levelService.getSubitemLevel(subitemId);
        if (null == subitemLevel) {
            throw exception(SUBITEM_LEVEL_NOT_EXISTS);
        }
        return subitemLevel;
    }
    
    @Override
    public void updateSubitemDeviceRelation(SubitemDeviceRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateSubitemDeviceRelationExists(updateReqVO.getId());
        // 更新
        SubitemDeviceRelationDO updateObj = SubitemDeviceRelationConvert.INSTANCE.convert(updateReqVO);
        subitemDeviceRelationMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteSubitemDeviceRelation(Long id) {
        // 校验存在
        validateSubitemDeviceRelationExists(id);
        // 删除
        subitemDeviceRelationMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private SubitemDeviceRelationDO validateSubitemDeviceRelationExists(Long id) {
        SubitemDeviceRelationDO result = subitemDeviceRelationMapper.selectById(id);
        if (result == null) {
            throw exception(SUBITEM_DEVICE_RELATION_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchSubitemDeviceRelation(Set<Long> ids) {
        // 校验存在
        validateSubitemDeviceRelationExists(ids);
        // 删除
        subitemDeviceRelationMapper.deleteByIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<SubitemDeviceRelationDO> validateSubitemDeviceRelationExists(Set<Long> ids) {
        List<SubitemDeviceRelationDO> resultList = subitemDeviceRelationMapper
                .selectList(SubitemDeviceRelationDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(SubitemDeviceRelationDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    SUBITEM_DEVICE_RELATION_NOT_EXISTS.getCode(),
                    SUBITEM_DEVICE_RELATION_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public SubitemDeviceRelationDO getSubitemDeviceRelation(Long id) {
        return subitemDeviceRelationMapper.selectById(id);
    }
    
    @Override
    public List<SubitemDeviceRelationDO> getSubitemDeviceRelationList(Collection<Long> ids) {
        return subitemDeviceRelationMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<SubitemDeviceRelationDO> getSubitemDeviceRelationPage(SubitemDeviceRelationPageReqVO pageReqVO) {
        return subitemDeviceRelationMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<SubitemDeviceRelationDO> getSubitemDeviceRelationList(SubitemDeviceRelationExportReqVO exportReqVO) {
        return subitemDeviceRelationMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<SubitemDeviceRelationDO> getAllSubitemDeviceRelationList(SubitemDeviceRelationExportReqVO reqVO) {
        return subitemDeviceRelationMapper.selectList(reqVO);
    }
    
    @Override
    public BaseMapperX<SubitemDeviceRelationDO> getBaseMapper() {
        return subitemDeviceRelationMapper;
    }
    
    @Override
    public List<SubitemDeviceRelationDO> getAllSubitemDeviceRelationListBySubitemId(Long subitemId, Integer type) {
        return subitemDeviceRelationMapper
                .selectList(
                        Wrappers.<SubitemDeviceRelationDO>lambdaQuery()
                                .in(SubitemDeviceRelationDO::getSubitemId, subitemId)
                                .eq(SubitemDeviceRelationDO::getType, type)
                );
    }
    
    @Override
    public List<SubitemDeviceRelationDO> getAllSubitemDeviceRelationListBySubitemIds(Set<Long> subitemIds, Integer type) {
        return subitemDeviceRelationMapper
                .selectList(
                        Wrappers.<SubitemDeviceRelationDO>lambdaQuery()
                                .in(SubitemDeviceRelationDO::getSubitemId, subitemIds)
                                .eq(SubitemDeviceRelationDO::getType, type)
                );
    }
    
    @Override
    public PageResult<SubitemDeviceRelationWithDeviceRespVO> getSubitemDeviceRelationWithDevicePage(
            SubitemDeviceRelationPageReqVO pageVO) {
        
        PageResult<SubitemLevelDO> pageResult = levelService.getBaseMapper()
                .selectPage(
                        pageVO,
                        Wrappers.<SubitemLevelDO>lambdaQuery()
                                .eq(SubitemLevelDO::getParentId, pageVO.getSubitemId())
                );
        if (ObjectUtil.isNull(pageResult) || CollectionUtil.isEmpty(pageResult.getList())) {
            return PageResult.empty();
        }
        List<SubitemDeviceRelationWithDeviceRespVO> dataList = pageResult.getList()
                .stream()
                .map(levelDO -> {
                    Long count = subitemDeviceRelationMapper
                            .selectCount(Wrappers.<SubitemDeviceRelationDO>lambdaQuery()
                                    .in(SubitemDeviceRelationDO::getSubitemId, levelDO.getId())
                                    .eq(SubitemDeviceRelationDO::getType, pageVO.getType()));
                    return SubitemDeviceRelationWithDeviceRespVO.of(null, levelDO.getId(), levelDO.getName(), count);
                })
                .collect(Collectors.toList());
        return new PageResult<>(dataList, pageResult.getTotal());
    }
    
    @Override
    public Boolean createBatchSubitemDeviceRelation(SubitemDeviceRelationCreateBatchReqVO batchReqVO) {
        // 校验父级分项是否存在
        validateSubitemExists(batchReqVO.getSubitemId());
        // 删除当前已经存在的关系
        subitemDeviceRelationMapper.delete(
                Wrappers.<SubitemDeviceRelationDO>lambdaQuery()
                        .eq(SubitemDeviceRelationDO::getSubitemId, batchReqVO.getSubitemId())
                        .eq(SubitemDeviceRelationDO::getType, batchReqVO.getType())
        );
        if (CollectionUtil.isEmpty(batchReqVO.getDeviceList())) {
           return true;
        }
        // 插入
        Set<SubitemDeviceRelationDO> createList = batchReqVO.getDeviceList()
                .stream()
                .map(device -> {
                    SubitemDeviceRelationDO result = new SubitemDeviceRelationDO();
                    result.setSubitemId(batchReqVO.getSubitemId());
                    result.setType(batchReqVO.getType());
                    result.setDeviceId(device.getDeviceId());
                    result.setDeviceName(device.getDeviceName());
                    return result;
                })
                .collect(Collectors.toSet());
        subitemDeviceRelationMapper.insertBatch(createList);
        // 返回
        return true;
    }

    @Override
    public List<SubitemDeviceRelationDO> selectAllRelatedDevices(Long subItemId) {
        return subitemDeviceRelationMapper.selectAllRelatedDevices(subItemId);
    }
}
