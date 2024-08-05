package com.sn.platform.module.assets.service.devicespacerelation;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationPageReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationUpdateReqVO;
import com.sn.platform.module.assets.convert.devicespacerelation.DeviceSpaceRelationConvert;
import com.sn.platform.module.assets.dal.dataobject.devicespacerelation.DeviceSpaceRelationDO;
import com.sn.platform.module.assets.dal.mysql.devicespacerelation.DeviceSpaceRelationMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.DEVICE_SPACE_RELATION_NOT_EXISTS;

/**
 * 设备空间关系 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class DeviceSpaceRelationServiceImpl implements DeviceSpaceRelationService {

    @Resource
    private DeviceSpaceRelationMapper deviceSpaceRelationMapper;

    @Override
    public Long createDeviceSpaceRelation(DeviceSpaceRelationCreateReqVO createReqVO) {
        // 插入
        DeviceSpaceRelationDO deviceSpaceRelation = DeviceSpaceRelationConvert.INSTANCE.convert(createReqVO);
        deviceSpaceRelationMapper.insert(deviceSpaceRelation);
        // 返回
        return deviceSpaceRelation.getId();
    }

    @Override
    public void updateDeviceSpaceRelation(DeviceSpaceRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceSpaceRelationExists(updateReqVO.getId());
        // 更新
        DeviceSpaceRelationDO updateObj = DeviceSpaceRelationConvert.INSTANCE.convert(updateReqVO);
        deviceSpaceRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceSpaceRelation(Long id) {
        // 校验存在
        validateDeviceSpaceRelationExists(id);
        // 删除
        deviceSpaceRelationMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DeviceSpaceRelationDO validateDeviceSpaceRelationExists(Long id) {
        DeviceSpaceRelationDO result = deviceSpaceRelationMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_SPACE_RELATION_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceSpaceRelation(Set<Long> ids) {
        // 校验存在
        validateDeviceSpaceRelationExists(ids);
        // 删除
        deviceSpaceRelationMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DeviceSpaceRelationDO> validateDeviceSpaceRelationExists(Set<Long> ids) {
        List<DeviceSpaceRelationDO> resultList = deviceSpaceRelationMapper
            .selectList(DeviceSpaceRelationDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(DeviceSpaceRelationDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DEVICE_SPACE_RELATION_NOT_EXISTS.getCode(),
            DEVICE_SPACE_RELATION_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceSpaceRelationDO getDeviceSpaceRelation(Long id) {
        return deviceSpaceRelationMapper.selectById(id);
    }

    @Override
    public List<DeviceSpaceRelationDO> getDeviceSpaceRelationList(Collection<Long> ids) {
        return deviceSpaceRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceSpaceRelationDO> getDeviceSpaceRelationPage(DeviceSpaceRelationPageReqVO pageReqVO) {
        return deviceSpaceRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DeviceSpaceRelationDO> getDeviceSpaceRelationList(DeviceSpaceRelationExportReqVO exportReqVO) {
        return deviceSpaceRelationMapper.selectList(exportReqVO);
    }

}
