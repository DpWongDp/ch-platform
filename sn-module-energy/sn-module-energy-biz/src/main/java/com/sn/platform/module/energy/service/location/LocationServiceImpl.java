package com.sn.platform.module.energy.service.location;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationListReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationPageReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationSaveReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationTreeReqVO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.enums.location.LocationIdEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.*;

/**
 * 能源区域维度 Service 实现类
 *
 * @author laona
 */
@Service
@Validated
public class LocationServiceImpl extends ServiceImpl<LocationMapper, LocationDO> implements LocationService {
    
    @Resource
    private LocationMapper locationMapper;
    
    @Override
    public String createLocation(LocationSaveReqVO createReqVO) {
        // 校验父id的有效性
        validateParentLocation(null, createReqVO.getParentId());
        // 校验区域名称的唯一性
        validateLocationNameUnique(null, createReqVO.getParentId(), createReqVO.getName());
        
        // 插入
        LocationDO location = BeanUtils.toBean(createReqVO, LocationDO.class);
        // location.setId(UUID.randomUUID().toString());
        locationMapper.insert(location);
        // 返回
        return location.getId();
    }
    
    @Override
    public void updateLocation(LocationSaveReqVO updateReqVO) {
        // 校验存在
        validateLocationExists(updateReqVO.getId());
        // 校验父id的有效性
        validateParentLocation(updateReqVO.getId(), updateReqVO.getParentId());
        // 校验区域名称的唯一性
        validateLocationNameUnique(updateReqVO.getId(), updateReqVO.getParentId(), updateReqVO.getName());
        
        // 更新
        LocationDO updateObj = BeanUtils.toBean(updateReqVO, LocationDO.class);
        locationMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteLocation(String id) {
        // 校验存在
        validateLocationExists(id);
        // 校验是否有子能源区域维度
        if (locationMapper.selectCountByParentId(id) > 0) {
            throw exception(LOCATION_EXITS_CHILDREN);
        }
        // 删除
        locationMapper.deleteById(id);
    }
    
    private LocationDO validateLocationExists(String id) {
        var entity = locationMapper.selectById(id);
        if (entity == null) {
            throw exception(LOCATION_NOT_EXISTS);
        }
        return entity;
    }
    
    private void validateParentLocation(String id, String parentId) {
        if (parentId == null || LocationDO.PARENT_ID_ROOT.equals(parentId)) {
            return;
        }
        // 1. 不能设置自己为父能源区域维度
        if (Objects.equals(id, parentId)) {
            throw exception(LOCATION_PARENT_ERROR);
        }
        // 2. 父能源区域维度不存在
        LocationDO parentLocation = locationMapper.selectById(parentId);
        if (parentLocation == null) {
            throw exception(LOCATION_PARENT_NOT_EXITS);
        }
        // 3. 递归校验父能源区域维度，如果父能源区域维度是自己的子能源区域维度，则报错，避免形成环路
        if (id == null) { // id 为空，说明新增，不需要考虑环路
            return;
        }
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 3.1 校验环路
            parentId = parentLocation.getParentId();
            if (Objects.equals(id, parentId)) {
                throw exception(LOCATION_PARENT_IS_CHILD);
            }
            // 3.2 继续递归下一级父能源区域维度
            if (parentId == null || LocationDO.PARENT_ID_ROOT.equals(parentId)) {
                break;
            }
            parentLocation = locationMapper.selectById(parentId);
            if (parentLocation == null) {
                break;
            }
        }
    }
    
    private void validateLocationNameUnique(String id, String parentId, String name) {
        LocationDO location = locationMapper.selectByParentIdAndName(parentId, name);
        if (location == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的能源区域维度
        if (id == null) {
            throw exception(LOCATION_NAME_DUPLICATE);
        }
        if (!Objects.equals(location.getId(), id)) {
            throw exception(LOCATION_NAME_DUPLICATE);
        }
    }
    
    @Override
    public LocationDO getLocation(String id) {
        return locationMapper.selectById(id);
    }
    
    @Override
    public List<LocationDO> getLocationList(LocationListReqVO listReqVO) {
        return locationMapper.selectList(listReqVO);
    }
    
    @Override
    public PageResult<LocationDO> getLocationPage(LocationPageReqVO pageReqVO) {
        return locationMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<LocationTreeReqVO> getLocationTree(LocationTreeReqVO treeReqVO) {
        // 返回结果
        List<LocationDO> targetLocationList = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .select(LocationDO::getId)
                        .eq(StrUtil.isNotBlank(treeReqVO.getId()), LocationDO::getId, treeReqVO.getId())
                        .like(StrUtil.isNotBlank(treeReqVO.getName()), LocationDO::getName, treeReqVO.getName())
        );
        if (CollectionUtil.isEmpty(targetLocationList)) {
            return List.of();
        }
        List<LocationDO> locationDOList = locationMapper.selectList();
        if (CollectionUtil.isEmpty(locationDOList)) {
            return List.of();
        }
        Map<String, LocationTreeReqVO> locationMap = locationDOList
                .stream()
                .map(loca -> BeanUtils.toBean(loca, LocationTreeReqVO.class))
                .collect(Collectors.toMap(LocationTreeReqVO::getId, Function.identity()));
        if (CollectionUtil.isEmpty(locationDOList)) {
            return List.of();
        }
        Iterator<LocationDO> iterator = locationDOList.iterator();
        while (iterator.hasNext()) {
            LocationDO loca = iterator.next();
            // 根节点
            if (StrUtil.equals(LocationIdEnum.ROOT.getId(), loca.getParentId())) {
                continue;
            }
            // 异常节点
            LocationTreeReqVO locationTreeReqVO = locationMap.get(loca.getParentId());
            if (Objects.isNull(locationTreeReqVO)) {
                continue;
            }
            if (CollectionUtil.isEmpty(locationTreeReqVO.getChildren())) {
                locationTreeReqVO.setChildren(Collections.emptyList());
            }
            locationTreeReqVO.getChildren().add(BeanUtils.toBean(loca, LocationTreeReqVO.class));
            iterator.remove();
        }
        // 返回结果
        return targetLocationList.stream()
                .map(tar -> locationMap.get(tar.getId()))
                .toList();
    }
    
    @Override
    public List<LocationDO> getAllLocationList(LocationPageReqVO pageReqVO) {
        return locationMapper.selectAllList(pageReqVO);
    }
    
}