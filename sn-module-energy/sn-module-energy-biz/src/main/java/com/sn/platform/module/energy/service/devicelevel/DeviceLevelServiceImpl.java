package com.sn.platform.module.energy.service.devicelevel;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.*;
import com.sn.platform.module.energy.convert.devicelevel.DeviceLevelConvert;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.service.locationdevicerelation.LocationDeviceRelationService;
import com.sn.platform.module.energy.service.subitemdevicerelation.SubitemDeviceRelationService;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.DEVICE_LEVEL_NOT_EXISTS;

/**
 * 仪表层级配置管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class DeviceLevelServiceImpl implements DeviceLevelService {

    @Resource
    private DeviceLevelMapper deviceLevelMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private LocationDeviceRelationService locationDeviceRelationService;
    @Resource
    private SubitemDeviceRelationService subitemDeviceRelationService;

    @Override
    public Long createDeviceLevel(DeviceLevelCreateReqVO createReqVO) {
        // 插入
        DeviceLevelDO deviceLevel = DeviceLevelConvert.INSTANCE.convert(createReqVO);
        deviceLevelMapper.insert(deviceLevel);
        // 返回
        return deviceLevel.getId();
    }

    @Override
    public void updateDeviceLevel(DeviceLevelUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceLevelExists(updateReqVO.getId());
        // 更新
        DeviceLevelDO updateObj = DeviceLevelConvert.INSTANCE.convert(updateReqVO);
        deviceLevelMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceLevel(Long id) {
        // 校验存在
        validateDeviceLevelExists(id);
        // 删除
        deviceLevelMapper.deleteById(id);
        // 递归删除子类
        deleteSubDeviceLevelDOS(Collections.singleton(id));
    }

    @SuppressWarnings("ALL")
    private DeviceLevelDO validateDeviceLevelExists(Long id) {
        DeviceLevelDO result = deviceLevelMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_LEVEL_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceLevel(Set<Long> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return;
        }
        // 校验存在
        List<DeviceLevelDO> deviceLevelDOS = validateDeviceLevelExists(ids);
        if (CollectionUtils.isEmpty(deviceLevelDOS)) {
            return;
        }
        // 递归删除子类
        deleteSubDeviceLevelDOS(ids);
        // 删除
        deviceLevelMapper.deleteByIds(ids);
    }

    private void deleteSubDeviceLevelDOS(Set<Long> ids) {
        List<DeviceLevelDO> subDeviceLevelDOS = deviceLevelMapper.selectList(
                Wrappers.<DeviceLevelDO>lambdaQuery()
                        .in(DeviceLevelDO::getParentId, ids)
                        .eq(DeviceLevelDO::getDeleted, 0)
        );
        //如果没有返回则停止递归
        if (CollectionUtils.isEmpty(subDeviceLevelDOS)) {
            return;
        }
        Set<Long> subDeviceLevelIds = subDeviceLevelDOS.stream().map(DeviceLevelDO::getId).collect(Collectors.toSet());
        // 递归删除子类
        deleteSubDeviceLevelDOS(subDeviceLevelIds);
        // 删除
        deviceLevelMapper.deleteByIds(subDeviceLevelIds);

    }

    @SuppressWarnings("ALL")
    private List<DeviceLevelDO> validateDeviceLevelExists(Set<Long> ids) {
        List<DeviceLevelDO> resultList = deviceLevelMapper
                .selectList(DeviceLevelDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(DeviceLevelDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    DEVICE_LEVEL_NOT_EXISTS.getCode(),
                    DEVICE_LEVEL_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceLevelDO getDeviceLevel(Long id) {
        return deviceLevelMapper.selectById(id);
    }

    @Override
    public List<DeviceLevelDO> getDeviceLevelList(Collection<Long> ids) {
        return deviceLevelMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceLevelDO> getDeviceLevelPage(DeviceLevelPageReqVO pageReqVO) {
        return deviceLevelMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DeviceLevelDO> getDeviceLevelList(DeviceLevelExportReqVO exportReqVO) {
        return deviceLevelMapper.selectList(exportReqVO);
    }

    @Override
    public List<DeviceLevelDO> getAllDeviceLevelList() {
        return deviceLevelMapper.selectList(new DeviceLevelExportReqVO());
    }

    @Override
    public List<DeviceLevelTreeRepVO> deviceLevelListByTree(Integer type) {
        // 根目录ID都是0
        final Long rootParentId = 0L;
        List<DeviceLevelTreeRepVO> allTree = deviceLevelMapper.getAllTree(type);
        return getSubDeviceLevelList(allTree, rootParentId);
    }

    @Override
    public Boolean createDeviceLevelList(List<DeviceLevelCreateReqVO> createReqVO) {
        for (DeviceLevelCreateReqVO create : createReqVO) {
            DeviceLevelDO deviceLevelDO = deviceLevelMapper.selectById(create.getParentId());
            if (ObjectUtil.isNotEmpty(deviceLevelDO)) {
                create.setParentName(deviceLevelDO.getDeviceName());
            }
            this.createDeviceLevel(create);
        }
        return true;
    }

    @Override
    public PageResult<DeviceRespDTO> getDevicePage(DevicePageReqVO pageVO) {
        PageResult<DeviceRespDTO> pageResult = new PageResult<>();
        SpaceDevicePageReqDTO spaceDevicePageReqDTO = new SpaceDevicePageReqDTO();
        Optional.ofNullable(pageVO.getProductCodes())
                .filter(StrUtil::isNotBlank)
                .ifPresent(spaceDevicePageReqDTO::setProductCodes);
        // 修改这部分：手动添加 electricitySystem 来验证
        String productCategoryCode = pageVO.getProductCategoryCode();
        if (StrUtil.isNotBlank(productCategoryCode)) {
            // 检查是否已包含 electricitySystem，如果没有则添加
            if (!productCategoryCode.contains("electricitySystem")) {
                productCategoryCode = productCategoryCode + ",electricitySystem";
            }
            spaceDevicePageReqDTO.setProductCategory(productCategoryCode);
        } else {
            // 如果前端没传，直接设置为完整的类别
            spaceDevicePageReqDTO.setProductCategory("electricityMeter,energySystem,electricitySystem");
        }
        spaceDevicePageReqDTO.setDeviceName(pageVO.getDeviceName());
        spaceDevicePageReqDTO.setSpaceName(pageVO.getSpaceName());
        List<DeviceRespDTO> deviceTreeList = deviceApi.getDeviceTreeList(spaceDevicePageReqDTO).getUncheckedData();
        // 只查询未删除的设备等级配置
        List<DeviceLevelDO> allDeviceLevel = deviceLevelMapper.selectList(
                Wrappers.<DeviceLevelDO>lambdaQuery()
                        .eq(DeviceLevelDO::getDeleted, 0) // 假设0表示未删除
        );
        List<DeviceRespDTO> removeList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(deviceTreeList)) {
            deviceTreeList.stream()
                    .filter(e -> allDeviceLevel.stream()
                            .anyMatch(level -> StrUtil.isNotBlank(level.getDeviceId())
                                    && level.getDeviceId().equals(e.getId()))
                    ).forEach(removeList::add);
        }
        deviceTreeList.removeAll(removeList);
        pageResult.setTotal((long) CollectionUtils.size(deviceTreeList));
        pageResult.setList(
                deviceTreeList.stream()
                        .skip((long) pageVO.getPageSize() * (pageVO.getPageNo() - 1))
                        .limit(pageVO.getPageSize()).toList()
        );
        return pageResult;
    }

    @Override
    public List<DeviceRespDTO> getListBySpaceId(DevicePageReqVO pageVO) {
        List<DeviceRespDTO> respDTOList = new ArrayList<>();
        //如果区域为根目录.则查询全部
        List<DeviceLevelDO> list = deviceLevelMapper.getListBySpaceId(pageVO.getType(), pageVO.getSpaceId());
        if (CollectionUtils.isNotEmpty(list)) {
            list.forEach(e -> {
                DeviceRespDTO data = deviceApi.getDevice(e.getDeviceId()).getData();
                if (ObjectUtil.isNotEmpty(data)) {
                    respDTOList.add(data);
                }
            });
        }
        return respDTOList;
    }

    @Override
    public BaseMapperX<DeviceLevelDO> getBaseMapper() {
        return deviceLevelMapper;
    }

    @Override
    public List<DeviceLevelDO> getAllDeviceLevelFilterLocationRelation(Long parentId, Integer type, String spaceId) {
        List<DeviceLevelDO> resultList = deviceLevelMapper.selectList(
                Wrappers.<DeviceLevelDO>lambdaQuery()
                        .eq(DeviceLevelDO::getParentId, parentId)
                        .eq(DeviceLevelDO::getType, type)
        );
        if (CollectionUtils.isEmpty(resultList)) {
            return List.of();
        }
        List<LocationDeviceRelationDO> filterList
                = locationDeviceRelationService.getAllEnergyLocationDeviceRelationList(spaceId, type);
        if (CollectionUtils.isNotEmpty(filterList)) {
            Set<String> wasUsedDeviceIds = filterList.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toSet());
            return resultList.stream()
                    .filter(e -> !wasUsedDeviceIds.contains(e.getDeviceId()))
                    .toList();
        }
        return resultList;
    }

    @Override
    public List<DeviceLevelDO> getAllDeviceLevelFilterSubitemRelation(Long parentId, Integer type, Long subitemId) {
        List<DeviceLevelDO> resultList = deviceLevelMapper.selectList(
                Wrappers.<DeviceLevelDO>lambdaQuery()
                        .eq(DeviceLevelDO::getParentId, parentId)
                        .eq(DeviceLevelDO::getType, type)
        );
        if (CollectionUtils.isEmpty(resultList)) {
            return List.of();
        }

        List<SubitemDeviceRelationDO> filterList
                = subitemDeviceRelationService.getAllSubitemDeviceRelationListBySubitemId(subitemId, type);
        if (CollectionUtils.isNotEmpty(filterList)) {
            Set<String> wasUsedDeviceIds = filterList.stream()
                    .map(SubitemDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toSet());
            return resultList.stream()
                    .filter(e -> !wasUsedDeviceIds.contains(e.getDeviceId()))
                    .toList();
        }
        return resultList;
    }

    private List<DeviceLevelTreeRepVO> getSubDeviceLevelList(List<DeviceLevelTreeRepVO> list, Long pantId) {
        List<DeviceLevelTreeRepVO> result = new ArrayList<>();
        if (ArrayUtil.isNotEmpty(list)) {
            for (DeviceLevelTreeRepVO vo : list) {
                if (null != pantId && pantId.equals(vo.getParentId())) {
//                    vo.setDeviceRespDTO(deviceApi.getDevice(vo.getDeviceId()).getData());
                    if (vo.getTreeCount() > 0) {
                        vo.setSubList(getSubDeviceLevelList(list, vo.getId()));
                    } else {
                        vo.setSubList(new ArrayList<>());
                    }
                    result.add(vo);
                }
            }
        }
        return result;
    }
}
