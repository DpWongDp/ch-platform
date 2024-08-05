package com.sn.platform.module.energy.service.warningconfigdevice;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.*;
import com.sn.platform.module.energy.convert.warningconfigdevice.WarningConfigDeviceConvert;
import com.sn.platform.module.energy.dal.dataobject.warningconfigdevice.WarningConfigDeviceDO;
import com.sn.platform.module.energy.dal.mysql.warningconfigdevice.WarningConfigDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.WARNING_CONFIG_DEVICE_NOT_EXISTS;

/**
 * 用能预警配置设备关联 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class WarningConfigDeviceServiceImpl implements WarningConfigDeviceService {

    @Resource
    private WarningConfigDeviceMapper warningConfigDeviceMapper;

    @Override
    public Long createWarningConfigDevice(WarningConfigDeviceCreateReqVO createReqVO) {
        // 插入
        WarningConfigDeviceDO warningConfigDevice = WarningConfigDeviceConvert.INSTANCE.convert(createReqVO);
        warningConfigDeviceMapper.insert(warningConfigDevice);
        // 返回
        return warningConfigDevice.getId();
    }

    @Override
    public Long createWarningDeviceByList(WarningCreateReqVO createReqVO) {
         LambdaQueryWrapper<WarningConfigDeviceDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,WarningConfigDeviceDO::getWarningConfigId,createReqVO.getWarningConfigId());
        warningConfigDeviceMapper.delete(lqw);
        if (createReqVO.getList().size()>0){

            // 插入
            List<WarningConfigDeviceDO> warningConfigDevice = WarningConfigDeviceConvert.INSTANCE.convertLists(createReqVO.getList());
            for (WarningConfigDeviceDO reqVO: warningConfigDevice) {
                reqVO.setWarningConfigId(createReqVO.getWarningConfigId());
            }
            warningConfigDeviceMapper.insertBatch(warningConfigDevice);
        }


        return null;
    }

    @Override
    public void updateWarningConfigDevice(WarningConfigDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validateWarningConfigDeviceExists(updateReqVO.getId());
        // 更新
        WarningConfigDeviceDO updateObj = WarningConfigDeviceConvert.INSTANCE.convert(updateReqVO);
        warningConfigDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarningConfigDevice(Long id) {
        // 校验存在
        validateWarningConfigDeviceExists(id);
        // 删除
        warningConfigDeviceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private WarningConfigDeviceDO validateWarningConfigDeviceExists(Long id) {
        WarningConfigDeviceDO result = warningConfigDeviceMapper.selectById(id);
        if (result == null) {
            throw exception(WARNING_CONFIG_DEVICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchWarningConfigDevice(Set<Long> ids) {
        // 校验存在
        validateWarningConfigDeviceExists(ids);
        // 删除
        warningConfigDeviceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<WarningConfigDeviceDO> validateWarningConfigDeviceExists(Set<Long> ids) {
        List<WarningConfigDeviceDO> resultList = warningConfigDeviceMapper
            .selectList(WarningConfigDeviceDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(WarningConfigDeviceDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            WARNING_CONFIG_DEVICE_NOT_EXISTS.getCode(),
            WARNING_CONFIG_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public WarningConfigDeviceDO getWarningConfigDevice(Long id) {
        return warningConfigDeviceMapper.selectById(id);
    }

    @Override
    public List<WarningConfigDeviceDO> getWarningConfigDeviceList(Collection<Long> ids) {
        return warningConfigDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<WarningConfigDeviceDO> getWarningConfigDevicePage(WarningConfigDevicePageReqVO pageReqVO) {
        return warningConfigDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<WarningConfigDeviceDO> getWarningConfigDeviceList(WarningConfigDeviceExportReqVO exportReqVO) {
        return warningConfigDeviceMapper.selectList(exportReqVO);
    }

    @Override
    public List<WarningConfigDeviceDO> getAllWarningConfigDeviceList() {
        return warningConfigDeviceMapper.selectList(new WarningConfigDeviceExportReqVO());
    }

    @Override
    public List<WarningConfigDeviceDO> getWarningDeviceList(Long warnConfigId) {
        LambdaQueryWrapper<WarningConfigDeviceDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,WarningConfigDeviceDO::getWarningConfigId,warnConfigId);
        return warningConfigDeviceMapper.selectList(lqw);
    }

}
