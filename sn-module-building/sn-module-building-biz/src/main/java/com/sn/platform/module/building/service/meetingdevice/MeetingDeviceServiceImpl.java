package com.sn.platform.module.building.service.meetingdevice;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDeviceRespVO;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.meetingdevice.MeetingDeviceDO;
import com.sn.platform.module.building.dal.mysql.meetingdevice.MeetingDeviceMapper;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEVICE_NOT_EXISTS;

/**
 * 会议室设备绑定关系 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class MeetingDeviceServiceImpl implements MeetingDeviceService {

    @Resource
    private MeetingDeviceMapper deviceMapper;

    @Resource
    private DeviceApi deviceApi;

    @Override
    public Long createDevice(MeetingDeviceSaveReqVO createReqVO) {
        // 插入
        MeetingDeviceDO device = BeanUtils.toBean(createReqVO, MeetingDeviceDO.class);
        deviceMapper.delete(MeetingDeviceDO::getMeetingId, createReqVO.getMeetingId());
        if (StringUtils.isNotBlank(createReqVO.getDeviceIds())) {
            String[] deviceIdList = createReqVO.getDeviceIds().split(",");
            for (String deviceId : deviceIdList) {
                device.setDeviceId(deviceId);
                deviceMapper.insert(device);
                device.setId(null);
            }
        }
        // 返回
        return 0L;
    }

    @Override
    public void updateDevice(MeetingDeviceSaveReqVO updateReqVO) {
        // 校验存在
        validateDeviceExists(updateReqVO.getId());
        // 更新
        MeetingDeviceDO updateObj = BeanUtils.toBean(updateReqVO, MeetingDeviceDO.class);
        deviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteDevice(MeetingDeviceSaveReqVO delete) {
        if (StringUtils.isNotBlank(delete.getDeviceIds())) {
            String[] deviceIdList = delete.getDeviceIds().split(",");
            for (String deviceId : deviceIdList) {
                LambdaQueryWrapper<MeetingDeviceDO> lqw= Wrappers.lambdaQuery();
                lqw.eq(true, MeetingDeviceDO::getMeetingId, delete.getMeetingId());
                lqw.eq(true, MeetingDeviceDO::getDeviceId, deviceId);
                deviceMapper.delete(MeetingDeviceDO::getDeviceId, deviceId);
            }
        }
    }

    private void validateDeviceExists(Long id) {
        if (deviceMapper.selectById(id) == null) {
            throw exception(DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public MeetingDeviceDO getDevice(Long id) {
        return deviceMapper.selectById(id);
    }

    @Override
    public PageResult<MeetingDeviceRespVO> getDevicePage(MeetingDevicePageReqVO pageReqVO) {
        PageResult<MeetingDeviceRespVO> result = new PageResult<>();
        PageResult<MeetingDeviceDO> meetingDeviceDOPageResult = deviceMapper.selectPage(pageReqVO);
        result = BeanUtils.toBean(meetingDeviceDOPageResult, MeetingDeviceRespVO.class);
        List<MeetingDeviceRespVO> list = result.getList();
        List<MeetingDeviceRespVO> respVOS = new ArrayList<>();
        if (list.size() > 0) {
            for (MeetingDeviceRespVO meetingDeviceDO : list) {
                DeviceRespDTO device = deviceApi.getDevice(meetingDeviceDO.getDeviceId()).getCheckedData();
                if (device != null) {
                    meetingDeviceDO.setDeviceCode(device.getDeviceCode());
                    meetingDeviceDO.setDeviceName(device.getDeviceName());
                    meetingDeviceDO.setDevicePlace(device.getDevicePlace());
                    meetingDeviceDO.setProductName(device.getProductName());
                    meetingDeviceDO.setId(Long.valueOf(meetingDeviceDO.getDeviceId()));
                    respVOS.add(meetingDeviceDO);
                }
            }
        }
        result.setList(respVOS);
        result.setTotal((long) respVOS.size());
        return result;
    }

}