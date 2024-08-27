package com.sn.platform.module.maintenance.service.templateorderdevice;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.convert.templateorderdevice.TemplateOrderDeviceConvert;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.templateorderdeitems.TemplateOrderDeitemsMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorderdevice.TemplateOrderDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.TEMPLATE_ORDER_DEVICE_NOT_EXISTS;

/**
 * 工单关联设备管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TemplateOrderDeviceServiceImpl implements TemplateOrderDeviceService {

    @Resource
    private TemplateOrderDeviceMapper templateOrderDeviceMapper;
    @Resource
    private TemplateOrderDeitemsMapper templateOrderDeitemsMapper;

    @Override
    public Long createTemplateOrderDevice(TemplateOrderDeviceCreateReqVO createReqVO) {
        // 插入
        TemplateOrderDeviceDO templateOrderDevice = TemplateOrderDeviceConvert.INSTANCE.convert(createReqVO);
        templateOrderDeviceMapper.insert(templateOrderDevice);
        // 返回
        return templateOrderDevice.getId();
    }

    @Override
    public void updateTemplateOrderDevice(TemplateOrderDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateOrderDeviceExists(updateReqVO.getId());
        // 更新
        TemplateOrderDeviceDO updateObj = TemplateOrderDeviceConvert.INSTANCE.convert(updateReqVO);
        templateOrderDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplateOrderDevice(Long id) {
        // 校验存在
        validateTemplateOrderDeviceExists(id);
        // 删除
        templateOrderDeviceMapper.deleteById(id);
    }

    private void validateTemplateOrderDeviceExists(Long id) {
        if (templateOrderDeviceMapper.selectById(id) == null) {
            throw exception(TEMPLATE_ORDER_DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTemplateOrderDevice(Set<Long> ids) {
        // 校验存在
        validateTemplateOrderDeviceExists(ids);
        // 删除
        templateOrderDeviceMapper.deleteBatchIds(ids);
    }

    private void validateTemplateOrderDeviceExists(Set<Long> ids) {
        Set<Long> idResult = templateOrderDeviceMapper
            .selectList(TemplateOrderDeviceDO::getId, ids)
            .stream()
            .map(TemplateOrderDeviceDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TEMPLATE_ORDER_DEVICE_NOT_EXISTS.getCode(),
            TEMPLATE_ORDER_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TemplateOrderDeviceDO getTemplateOrderDevice(Long id) {
        return templateOrderDeviceMapper.selectById(id);
    }

    @Override
    public List<TemplateOrderDeviceDO> getTemplateOrderDeviceList(Collection<Long> ids) {
        return templateOrderDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplateOrderDeviceDO> getTemplateOrderDevicePage(TemplateOrderDevicePageReqVO pageReqVO) {
        return templateOrderDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TemplateOrderDeviceDO> getTemplateOrderDeviceList(TemplateOrderDeviceExportReqVO exportReqVO) {
        return templateOrderDeviceMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<TemplateOrderDeitemsDO> getDeviceItems(Long id) {
        LambdaQueryWrapper<TemplateOrderDeitemsDO> lqw = Wrappers.<TemplateOrderDeitemsDO>lambdaQuery()
                .eq(TemplateOrderDeitemsDO::getDeviceInfId, id)
                .eq(TemplateOrderDeitemsDO::getItemsType, 3);
        return templateOrderDeitemsMapper.selectList(lqw);
    }

}
