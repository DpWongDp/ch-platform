package com.sn.platform.module.building.service.eventalarm;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.eventalarm.EventAlarmMapper;
import com.sn.platform.module.building.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.building.dal.mysql.patrolorderdevice.PatrolOrderDeviceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.EVENT_ALARM_NOT_EXISTS;

/**
 * 资产类型信息管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class EventAlarmServiceImpl implements EventAlarmService {

    @Resource
    private EventAlarmMapper eventAlarmMapper;
    @Resource
    private AccountService accountService;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private PatrolOrderMapper patrolOrderMapper;
    @Resource
    private PatrolOrderDeviceMapper patrolOrderDeviceMapper;
    @Override
    public Long createEventAlarm(EventAlarmSaveReqVO createReqVO) {
        // 插入
        LambdaQueryWrapper<AccountDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,AccountDO::getPropertyCode,createReqVO.getAssetNumber());
        AccountDO accountDO=accountMapper.selectOne(lqw);
        EventAlarmDO eventAlarm = BeanUtils.toBean(createReqVO, EventAlarmDO.class);
        eventAlarm.setStatus("0");
        eventAlarm.setKeepWatchTime(LocalDateTime.now());
        eventAlarm.setSnapTime(LocalDateTime.now());
        eventAlarm.setAlarmCode("GJ"+System.currentTimeMillis());
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        eventAlarm.setReportUser(loginUser.getId().toString());
        if (ObjectUtil.isNotEmpty(accountDO)){
            eventAlarm.setAssetId(accountDO.getId());
        }
        eventAlarmMapper.insert(eventAlarm);
        //更改巡更设备状态

        LambdaQueryWrapper<PatrolOrderDO> order=Wrappers.lambdaQuery();
        order.eq(true,PatrolOrderDO::getOrderNumber,createReqVO.getOrderCode());
        PatrolOrderDO patrolOrderDO=patrolOrderMapper.selectOne(order);
        if (ObjectUtil.isNotEmpty(accountDO)&&ObjectUtil.isNotEmpty(patrolOrderDO)){
            PatrolOrderDeviceDO patrolOrderDeviceDO=new PatrolOrderDeviceDO();
            patrolOrderDeviceDO.setStatus(2);
            patrolOrderDeviceDO.setStartTime(LocalDateTime.now());
            patrolOrderDeviceDO.setEndTime(LocalDateTime.now());
            LambdaQueryWrapper<PatrolOrderDeviceDO> wrapper=Wrappers.lambdaQuery();
            wrapper.eq(true,PatrolOrderDeviceDO::getOrderId,patrolOrderDO.getId());
            wrapper.eq(true,PatrolOrderDeviceDO::getPropertyId,accountDO.getId());
            patrolOrderDeviceMapper.update(patrolOrderDeviceDO,wrapper);
        }
        // 返回
        return eventAlarm.getId();

    }

    @Override
    public void updateEventAlarm(EventAlarmSaveReqVO updateReqVO) {
        // 校验存在
        validateEventAlarmExists(updateReqVO.getId());
        // 更新
        EventAlarmDO updateObj = BeanUtils.toBean(updateReqVO, EventAlarmDO.class);
        eventAlarmMapper.updateById(updateObj);
    }

    @Override
    public void deleteEventAlarm(Long id) {
        // 校验存在
        validateEventAlarmExists(id);
        // 删除
        eventAlarmMapper.deleteById(id);
    }

    private void validateEventAlarmExists(Long id) {
        if (eventAlarmMapper.selectById(id) == null) {
            throw exception(EVENT_ALARM_NOT_EXISTS);
        }
    }

    @Override
    public EventAlarmDO getEventAlarm(Long id) {
        EventAlarmDO eventAlarmDO = eventAlarmMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(eventAlarmDO)){
            if (ObjectUtil.isNotEmpty(eventAlarmDO.getReportUser())){
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(eventAlarmDO.getReportUser()));
                if (ObjectUtil.isNotEmpty(user.getData())){
                    eventAlarmDO.setReportUserName(user.getData().getNickname());
                }
            }
            if (ObjectUtil.isNotEmpty(eventAlarmDO.getHandleUser())){
                CommonResult<AdminUserRespDTO> handleUser = adminUserApi.getUser(Long.valueOf(eventAlarmDO.getHandleUser()));
                if (ObjectUtil.isNotEmpty(handleUser.getData())){
                    eventAlarmDO.setHandleUserName(handleUser.getData().getNickname());
                    eventAlarmDO.setHandlePhone(handleUser.getData().getMobile());
                }
            }
        }
        return eventAlarmDO;
    }

    @Override
    public PageResult<EventAlarmDO> getEventAlarmPage(EventAlarmPageReqVO pageReqVO) {
        return eventAlarmMapper.selectPage(pageReqVO);
    }

    @Override
    public EventAlarmDO getDeviceEventAlarm(Long id) {
        EventAlarmDO eventAlarm = this.getEventAlarm(id);
        List<DeviceRespDTO> list=new ArrayList<>();
        if (ObjectUtil.isNotEmpty(eventAlarm)){
            if (eventAlarm.getAssetId()!=null){
                AccountDO account = accountService.getAccount(eventAlarm.getAssetId());
                if (ObjectUtil.isNotEmpty(account)){
                    String[] split = account.getCameraIds().split(",");
                    if (ObjectUtil.isNotEmpty(split)&&split.length>0){
                        for (String data: split) {
                            CommonResult<DeviceRespDTO> device = deviceApi.getDevice(data);
                            if (device.isSuccess()){
                                list.add(device.getData());
                            }
                        }
                }
                }
            }
            eventAlarm.setList(list);
        }

        return eventAlarm;
    }
    @Override
    public void updateEventAlarmStatus(EventAlarmSaveReqVO updateReqVO) {
        //获取当前登录人信息
        LoginUser loginUser= SecurityFrameworkUtils.getLoginUser();
        EventAlarmDO eventAlarmDO=new EventAlarmDO();
        eventAlarmDO.setHandleUser(loginUser.getId().toString());
        eventAlarmDO.setHandleRemarks(updateReqVO.getHandleRemarks());
        eventAlarmDO.setHandleUrl(updateReqVO.getHandleUrl());
        eventAlarmDO.setStatus(DictTypeConstants.ALARM_HANDLE_STATUS.toString());
        LambdaQueryWrapper<EventAlarmDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,EventAlarmDO::getId,updateReqVO.getId());
        eventAlarmMapper.update(eventAlarmDO,lqw);
    }
}