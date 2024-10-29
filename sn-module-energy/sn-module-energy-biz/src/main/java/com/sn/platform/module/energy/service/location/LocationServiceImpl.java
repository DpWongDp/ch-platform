package com.sn.platform.module.energy.service.location;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationPageReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationSaveReqVO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.LOCATION_NOT_EXISTS;

/**
 * 能源区域维度 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class LocationServiceImpl extends ServiceImpl<LocationMapper, LocationDO> implements LocationService {

    @Resource
    private LocationMapper locationMapper;

    @Override
    public String createLocation(LocationSaveReqVO createReqVO) {
        // 插入
        LocationDO location = BeanUtils.toBean(createReqVO, LocationDO.class);
        location.setId(UUID.randomUUID().toString());
        locationMapper.insert(location);
        // 返回
        return location.getId();
    }

    @Override
    public void updateLocation(LocationSaveReqVO updateReqVO) {
        // 校验存在
        validateLocationExists(updateReqVO.getId());
        // 更新
        LocationDO updateObj = BeanUtils.toBean(updateReqVO, LocationDO.class);
        locationMapper.updateById(updateObj);
    }

    @Override
    public void deleteLocation(String id) {
        // 校验存在
        validateLocationExists(id);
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

    @Override
    public LocationDO getLocation(String id) {
        return locationMapper.selectById(id);
    }

    @Override
    public PageResult<LocationDO> getLocationPage(LocationPageReqVO pageReqVO) {
        return locationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<LocationDO> getAllLocationList(LocationPageReqVO pageReqVO) {
        return locationMapper.selectAllList(pageReqVO);
    }

}