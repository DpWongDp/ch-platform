package com.sn.platform.module.assets.api.space;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDeviceReqDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDeviceRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpacePageReqDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.convert.space.SpaceConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import com.sn.platform.module.assets.service.space.SpaceService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class SpaceApiImpl implements SpaceApi {

    @Resource
    private SpaceService spaceService;
    @Resource
    private SpaceMapper spaceMapper;

    @Override
    public CommonResult<List<SpaceRespDTO>> getTree(String id) {
        List<SpaceDO> list = spaceService.getSpaceList(id);
        return success(
                SpaceConvert.INSTANCE.
                        convertList04(
                                SpaceConvert.INSTANCE.buildSpaceTree(id, list)
                        )
        );
    }

    @Override
    public CommonResult<List<SpaceDeviceRespDTO>> getDeviceTree(SpaceDeviceReqDTO deviceReqDTO) {
        List<SpaceDeviceRespDTO> result = new ArrayList<>();
        List<SpaceDeviceDO> spaceList = spaceService.getSpaceDeviceTree(deviceReqDTO.getId(), deviceReqDTO.getProductCategory());
        //设备空间构造
        spaceList.forEach(spaceDO -> {
            SpaceDeviceRespDTO te = new SpaceDeviceRespDTO();
            List<DeviceRespDTO> deviceRespDTOS = new ArrayList<>();
            BeanUtils.copyProperties(spaceDO, te);
            List<DeviceDO> spaceDeviceTemp = spaceDO.getDeviceDOList();
            deviceRespDTOS = DeviceConvert.INSTANCE.convertDtoList(spaceDeviceTemp);
            if (deviceRespDTOS.size() > 0) {
                deviceRespDTOS.forEach(deviceRespDTO -> {
                    deviceRespDTO.setLabel(deviceRespDTO.getLabel());
                });
            }
            te.setDevices(deviceRespDTOS);
            te.setLabel(spaceDO.getSpaceName());
            result.add(te);
        });
        return success(result);
    }

    @Override
    public CommonResult<PageResult<SpaceRespDTO>> getTreePage(SpacePageReqDTO spacePageReqDTO) {
        SpacePageReqVO spacePageReqVO = new SpacePageReqVO();
        BeanUtils.copyProperties(spacePageReqDTO, spacePageReqVO);
        LambdaQueryWrapper<SpaceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, SpaceDO::getParentId, spacePageReqDTO.getParentId());
        if (StringUtils.isNotBlank(spacePageReqDTO.getSpaceName())) {
            lqw.like(true, SpaceDO::getSpaceName, spacePageReqDTO.getSpaceName());
        }
        PageResult<SpaceDO> pageResult = spaceService.getSpacePage(spacePageReqVO);
        return success(DeviceConvert.INSTANCE.convertSpaceDTO(pageResult));
    }

    @Override
    public CommonResult<SpaceRespDTO> getSpaceById(String id) {
        return success(SpaceConvert.INSTANCE.convert03(spaceService.getSpace(id)));
    }

    @Override
    public CommonResult<SpaceRespDTO> getSpaceByCode(String code) {
        return success(SpaceConvert.INSTANCE.convert03(spaceService.getSpaceByCode(code)));
    }

    @Override
    public CommonResult<List<SpaceRespDTO>> getSpacesByParentId(Long parentId) {
        List<SpaceDO> subSpaceList = spaceMapper.selectList(
                Wrappers.<SpaceDO>lambdaQuery()
                        .eq(SpaceDO::getParentId, parentId));
        if (CollectionUtil.isEmpty(subSpaceList)) {
            return CommonResult.success(Collections.emptyList());
        }
        List<SpaceRespDTO> speceRespDTOList = subSpaceList.stream()
                .map(SpaceConvert.INSTANCE::convert03)
                .collect(Collectors.toList());
        return success(speceRespDTOList);
    }

    @Override
    @TenantIgnore
    public CommonResult<SpaceRespDTO> getSpaceByCodeIgnoreTenant(String code) {
        return getSpaceByCode(code);
    }
}
