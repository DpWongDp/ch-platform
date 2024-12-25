package com.sn.platform.module.building.service.checkplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplandevice.CheckPlanDeviceDO;
import com.sn.platform.module.building.dal.mysql.checkplandevice.CheckPlanDeviceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.CHECK_PLAN_DEVICE_NOT_EXISTS;


/**
 * 盘点计划设备 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class CheckPlanDeviceServiceImpl implements CheckPlanDeviceService {

    @Resource
    private CheckPlanDeviceMapper checkPlanDeviceMapper;

    @Override
    public Long createCheckPlanDevice(CheckPlanDeviceSaveReqVO createReqVO) {
        // 插入
        CheckPlanDeviceDO checkPlanDevice = BeanUtils.toBean(createReqVO, CheckPlanDeviceDO.class);
        checkPlanDeviceMapper.insert(checkPlanDevice);
        // 返回
        return checkPlanDevice.getId();
    }

    @Override
    public void updateCheckPlanDevice(CheckPlanDeviceSaveReqVO updateReqVO) {
        // 校验存在
        validateCheckPlanDeviceExists(updateReqVO.getId());
        // 更新
        CheckPlanDeviceDO updateObj = BeanUtils.toBean(updateReqVO, CheckPlanDeviceDO.class);
        checkPlanDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteCheckPlanDevice(Long id) {
        // 校验存在
        validateCheckPlanDeviceExists(id);
        // 删除
        checkPlanDeviceMapper.deleteById(id);
    }

    private void validateCheckPlanDeviceExists(Long id) {
        if (checkPlanDeviceMapper.selectById(id) == null) {
            throw exception(CHECK_PLAN_DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public CheckPlanDeviceDO getCheckPlanDevice(Long id) {
        return checkPlanDeviceMapper.selectById(id);
    }

    @Override
    public PageResult<CheckPlanDeviceDO> getCheckPlanDevicePage(CheckPlanDevicePageReqVO pageReqVO) {
        return checkPlanDeviceMapper.selectPage(pageReqVO);
    }

}