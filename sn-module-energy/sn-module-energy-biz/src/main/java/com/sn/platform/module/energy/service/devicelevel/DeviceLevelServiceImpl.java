package com.sn.platform.module.energy.service.devicelevel;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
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
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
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
        // 校验存在
        validateDeviceLevelExists(ids);
        // 删除
        deviceLevelMapper.deleteBatchIds(ids);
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
        for (DeviceLevelCreateReqVO create: createReqVO ) {
            DeviceLevelDO deviceLevelDO = deviceLevelMapper.selectById(create.getParentId());
            if (ObjectUtil.isNotEmpty(deviceLevelDO)){
                create.setParentName(deviceLevelDO.getDeviceName());
            }

            this.createDeviceLevel(create);
        }
        return true;
    }

    @Override
    public PageResult<DeviceRespDTO> getDevicePage(DevicePageReqVO pageVO) {
        PageResult<DeviceRespDTO> pageResult=new PageResult<>();
        SpaceDevicePageReqDTO spaceDevicePageReqDTO=new SpaceDevicePageReqDTO();
        spaceDevicePageReqDTO.setProductCodes(pageVO.getProductCodes());
        spaceDevicePageReqDTO.setDeviceName(pageVO.getDeviceName());
        spaceDevicePageReqDTO.setSpaceName(pageVO.getSpaceName());
        List<DeviceRespDTO> deviceTreeList = deviceApi.getDeviceTreeList(spaceDevicePageReqDTO).getData();
        List<DeviceRespDTO> removeList=new ArrayList<>();
        deviceTreeList.forEach(e->{
            LambdaQueryWrapper<DeviceLevelDO> lqw=Wrappers.lambdaQuery();
            lqw.eq(true,DeviceLevelDO::getDeviceCode,e.getDeviceCode());
            Long aLong = deviceLevelMapper.selectCount(lqw);
            if (aLong>0){
                removeList.add(e);
            }
        });
        deviceTreeList.removeAll(removeList);
        if (StringUtils.isNotEmpty(pageVO.getDeviceName())){

        }
        if (StringUtils.isNotEmpty(pageVO.getSpaceName())){

        }
        pageResult.setTotal(Long.valueOf(deviceTreeList.size()));
        pageResult.setList(deviceTreeList.stream().skip(pageVO.getPageSize()*(pageVO.getPageNo()-1)).limit(pageVO.getPageSize()).collect(Collectors.toList()));
        return pageResult;
    }

    @Override
    public List<DeviceRespDTO> getListBySpaceId(DevicePageReqVO pageVO) {
        List<DeviceRespDTO> respDTOList=new ArrayList<>();
        //如果区域为根目录.则查询全部
         List<DeviceLevelDO> list=deviceLevelMapper.getListBySpaceId(pageVO.getType(),pageVO.getSpaceId());
        if (list!=null&&list.size()>0){
            list.stream().forEach(e-> {
                DeviceRespDTO data = deviceApi.getDevice(e.getDeviceId()).getData();
               if (ObjectUtil.isNotEmpty(data)){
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
    
    private List<DeviceLevelTreeRepVO> getSubDeviceLevelList(List<DeviceLevelTreeRepVO> list, Long pantId){
        List<DeviceLevelTreeRepVO> result = new ArrayList<>();
        if(ArrayUtil.isNotEmpty(list)){
            for (DeviceLevelTreeRepVO vo: list){
                if(null != pantId && pantId.equals(vo.getParentId())){
                    vo.setDeviceRespDTO(deviceApi.getDevice(vo.getDeviceId()).getData());
                    if(vo.getTreeCount() > 0 ){
                        vo.setSubList(getSubDeviceLevelList(list, vo.getId()));
                    }else {
                        vo.setSubList(new ArrayList<>());
                    }
                    result.add(vo);
                }
            }
        }
        return result;
    }
}
