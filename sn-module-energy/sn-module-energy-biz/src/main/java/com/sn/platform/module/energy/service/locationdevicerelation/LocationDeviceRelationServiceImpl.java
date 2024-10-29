package com.sn.platform.module.energy.service.locationdevicerelation;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationPageReqVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.*;
import com.sn.platform.module.energy.convert.locationdevicerelation.LocationDeviceRelationConvert;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.enums.location.LocationIdEnum;
import com.sn.platform.module.energy.service.location.LocationService;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.LOCATION_DEVICE_RELATION_NOT_EXISTS;

/**
 * 区域用能配置和设备关联 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class LocationDeviceRelationServiceImpl implements LocationDeviceRelationService {
    
    @Resource
    private LocationDeviceRelationMapper locationDeviceRelationMapper;
    @Resource
    private LocationService locationService;
    
    @Override
    public Boolean createLocationDeviceRelation(LocationDeviceCreateReqVO createReqVO) {
        LambdaQueryWrapper<LocationDeviceRelationDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, LocationDeviceRelationDO::getLocationId, createReqVO.getLocationId());
        lqw.eq(true, LocationDeviceRelationDO::getType, createReqVO.getType());
        locationDeviceRelationMapper.delete(lqw);
        // 插入
        if (CollectionUtil.isNotEmpty(createReqVO.getList())) {
            List<LocationDeviceRelationDO> locationDeviceRelation = LocationDeviceRelationConvert.INSTANCE.convertCreateList(createReqVO.getList());
            for (LocationDeviceRelationDO relationDO : locationDeviceRelation) {
                relationDO.setLocationId(createReqVO.getLocationId());
                relationDO.setType(createReqVO.getType());
                locationDeviceRelationMapper.insert(relationDO);
            }
        }
        
        // 返回
        return true;
    }
    
    @Override
    public void updateLocationDeviceRelation(LocationDeviceRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateLocationDeviceRelationExists(updateReqVO.getId());
        // 更新
        LocationDeviceRelationDO updateObj = LocationDeviceRelationConvert.INSTANCE.convert(updateReqVO);
        locationDeviceRelationMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteLocationDeviceRelation(Long id) {
        // 校验存在
        validateLocationDeviceRelationExists(id);
        // 删除
        locationDeviceRelationMapper.deleteById(id);
    }
    
    private LocationDeviceRelationDO validateLocationDeviceRelationExists(Long id) {
        LocationDeviceRelationDO result = locationDeviceRelationMapper.selectById(id);
        if (result == null) {
            throw exception(LOCATION_DEVICE_RELATION_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchLocationDeviceRelation(Set<Long> ids) {
        // 校验存在
        validateLocationDeviceRelationExists(ids);
        // 删除
        locationDeviceRelationMapper.deleteByIds(ids);
    }
    
    private List<LocationDeviceRelationDO> validateLocationDeviceRelationExists(Set<Long> ids) {
        List<LocationDeviceRelationDO> resultList = locationDeviceRelationMapper
                .selectList(LocationDeviceRelationDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(LocationDeviceRelationDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    LOCATION_DEVICE_RELATION_NOT_EXISTS.getCode(),
                    LOCATION_DEVICE_RELATION_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public LocationDeviceRelationDO getLocationDeviceRelation(Long id) {
        return locationDeviceRelationMapper.selectById(id);
    }
    
    @Override
    public List<LocationDeviceRelationDO> getLocationDeviceRelationList(Collection<Long> ids) {
        return locationDeviceRelationMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<LocationRelationRespVO> getLocationDeviceRelationPage(LocationDeviceRelationPageReqVO pageReqVO) {
        PageResult<LocationRelationRespVO> pageResult = new PageResult<>();
        List<LocationRelationRespVO> list = new ArrayList<>();
        LocationPageReqVO reqDTO = new LocationPageReqVO();
        reqDTO.setParentId(LocationIdEnum.ROOT.getId());
        if (pageReqVO.getLocationId() != null) {
            reqDTO.setParentId(pageReqVO.getLocationId());
        }
        if (pageReqVO.getSpaceName() != null) {
            reqDTO.setName(pageReqVO.getSpaceName());
        }
        reqDTO.setPageNo(pageReqVO.getPageNo());
        reqDTO.setPageSize(pageReqVO.getPageSize());
        CommonResult<PageResult<LocationDO>> result = this.getEnergyTreePage(reqDTO);
        PageResult<LocationDO> page = result.getData();
        if (CollectionUtil.isNotEmpty(page.getList())) {
            page.getList().forEach(e -> {
                LocationRelationRespVO locationDeviceRelationRespVO = new LocationRelationRespVO();
                locationDeviceRelationRespVO.setSpaceName(e.getName());
                locationDeviceRelationRespVO.setSpaceId(Long.valueOf(e.getId()));
                LambdaQueryWrapper<LocationDeviceRelationDO> lqw = Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                        .eq(LocationDeviceRelationDO::getLocationId, e.getId())
                        .eq(LocationDeviceRelationDO::getType, pageReqVO.getType());
                locationDeviceRelationRespVO.setDeviceNum(locationDeviceRelationMapper.selectCount(lqw));
                list.add(locationDeviceRelationRespVO);
            });
            pageResult.setTotal(page.getTotal());
            pageResult.setList(list);
        }
        return pageResult;
    }
    
    public CommonResult<PageResult<LocationDO>> getEnergyTreePage(LocationPageReqVO locationPageReqVO) {
        LambdaQueryWrapper<LocationDO> lqw = Wrappers.<LocationDO>lambdaQuery()
                .eq(LocationDO::getParentId, locationPageReqVO.getParentId());
        if (StringUtils.isNotBlank(locationPageReqVO.getName())) {
            lqw.like(LocationDO::getName, locationPageReqVO.getName());
        }
        PageResult<LocationDO> pageResult = locationService.getLocationPage(locationPageReqVO);
        return success(pageResult);
    }
    
    @Override
    public List<LocationDeviceRelationDO> getLocationDeviceRelationList(LocationDeviceRelationExportReqVO exportReqVO) {
        return locationDeviceRelationMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<LocationDeviceRelationDO> getAllLocationDeviceRelationList(Long id, Integer type) {
        return locationDeviceRelationMapper.selectList(
                Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                        .eq(LocationDeviceRelationDO::getLocationId, id)
                        .eq(LocationDeviceRelationDO::getType, type)
        );
    }
    
    @Override
    public List<LocationDeviceRelationDO> getAllLocationDeviceRelationList(Collection<Long> ids, Integer type) {
        return locationDeviceRelationMapper.selectList(
                Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                .in(LocationDeviceRelationDO::getLocationId, ids)
                .eq(LocationDeviceRelationDO::getType, type)
        );
    }
    
    @Override
    public List<LocationDeviceRelationDO> getAllEnergyLocationDeviceRelationList(String id, Integer type) {
        return locationDeviceRelationMapper.selectList(
                Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                        .eq(LocationDeviceRelationDO::getLocationId, id)
                        .eq(LocationDeviceRelationDO::getType, type)
        );
    }
    
    @Override
    public List<LocationDeviceRelationDO> getAllEnergyLocationDeviceRelationList(Collection<String> ids, Integer type) {
        return locationDeviceRelationMapper.selectList(
                Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                        .in(LocationDeviceRelationDO::getLocationId, ids)
                        .eq(LocationDeviceRelationDO::getType, type)
        );
    }
}
