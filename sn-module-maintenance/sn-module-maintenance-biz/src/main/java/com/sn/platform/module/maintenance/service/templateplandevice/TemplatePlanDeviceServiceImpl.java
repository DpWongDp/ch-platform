package com.sn.platform.module.maintenance.service.templateplandevice;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.convert.templateplandevice.TemplatePlanDeviceConvert;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.templateplandevice.TemplatePlanDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.TEMPLATE_PLAN_DEVICE_NOT_EXISTS;

/**
 * 保养计划关联设备 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TemplatePlanDeviceServiceImpl implements TemplatePlanDeviceService {

    @Resource
    private TemplatePlanDeviceMapper templatePlanDeviceMapper;

    @Override
    public Long createTemplatePlanDevice(TemplatePlanDeviceCreateReqVO createReqVO) {
        // 插入
        TemplatePlanDeviceDO templatePlanDevice = TemplatePlanDeviceConvert.INSTANCE.convert(createReqVO);
        templatePlanDeviceMapper.insert(templatePlanDevice);
        // 返回
        return templatePlanDevice.getId();
    }

    @Override
    public void updateTemplatePlanDevice(TemplatePlanDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplatePlanDeviceExists(updateReqVO.getId());
        // 更新
        TemplatePlanDeviceDO updateObj = TemplatePlanDeviceConvert.INSTANCE.convert(updateReqVO);
        templatePlanDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplatePlanDevice(Long id) {
        // 校验存在
        validateTemplatePlanDeviceExists(id);
        // 删除
        templatePlanDeviceMapper.deleteById(id);
    }

    private void validateTemplatePlanDeviceExists(Long id) {
        if (templatePlanDeviceMapper.selectById(id) == null) {
            throw exception(TEMPLATE_PLAN_DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTemplatePlanDevice(Set<Long> ids) {
        // 校验存在
        validateTemplatePlanDeviceExists(ids);
        // 删除
        templatePlanDeviceMapper.deleteBatchIds(ids);
    }

    private void validateTemplatePlanDeviceExists(Set<Long> ids) {
        Set<Long> idResult = templatePlanDeviceMapper
            .selectList(TemplatePlanDeviceDO::getId, ids)
            .stream()
            .map(TemplatePlanDeviceDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TEMPLATE_PLAN_DEVICE_NOT_EXISTS.getCode(),
            TEMPLATE_PLAN_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TemplatePlanDeviceDO getTemplatePlanDevice(Long id) {
        return templatePlanDeviceMapper.selectById(id);
    }

    @Override
    public List<TemplatePlanDeviceDO> getTemplatePlanDeviceList(Collection<Long> ids) {
        return templatePlanDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplatePlanDeviceDO> getTemplatePlanDevicePage(TemplatePlanDevicePageReqVO pageReqVO) {
        return templatePlanDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TemplatePlanDeviceDO> getTemplatePlanDeviceList(TemplatePlanDeviceExportReqVO exportReqVO) {
        return templatePlanDeviceMapper.selectList(exportReqVO);
    }

}
