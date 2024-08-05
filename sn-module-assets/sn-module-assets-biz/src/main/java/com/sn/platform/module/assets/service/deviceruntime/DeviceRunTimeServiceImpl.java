package com.sn.platform.module.assets.service.deviceruntime;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.*;
import com.sn.platform.module.assets.convert.deviceruntime.DeviceRunTimeConvert;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import com.sn.platform.module.assets.dal.mysql.deviceruntime.DeviceRunTimeMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.deviceruntime.DeviceRunTimeTypeEnum;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.DEVICE_RUN_TIME_NOT_EXISTS;

/**
 * 设备运行时长记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DeviceRunTimeServiceImpl implements DeviceRunTimeService {

    private final DeviceRunTimeMapper deviceRunTimeMapper;
    private final RedisUtil redisUtil;

    @SuppressWarnings("ALL")
    public DeviceRunTimeServiceImpl(DeviceRunTimeMapper deviceRunTimeMapper, RedisUtil redisUtil) {
        this.deviceRunTimeMapper = deviceRunTimeMapper;
        this.redisUtil = redisUtil;
    }

    @Override
    public Long createDeviceRunTime(DeviceRunTimeCreateReqVO createReqVO) {
        // 插入
        DeviceRunTimeDO deviceRunTime = DeviceRunTimeConvert.INSTANCE.convert(createReqVO);
        deviceRunTimeMapper.insert(deviceRunTime);
        // 返回
        return deviceRunTime.getId();
    }

    @Override
    public void updateDeviceRunTime(DeviceRunTimeUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceRunTimeExists(updateReqVO.getId());
        // 更新
        DeviceRunTimeDO updateObj = DeviceRunTimeConvert.INSTANCE.convert(updateReqVO);
        deviceRunTimeMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceRunTime(Long id) {
        // 校验存在
        validateDeviceRunTimeExists(id);
        // 删除
        deviceRunTimeMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DeviceRunTimeDO validateDeviceRunTimeExists(Long id) {
        DeviceRunTimeDO result = deviceRunTimeMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_RUN_TIME_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceRunTime(Set<Long> ids) {
        // 校验存在
        validateDeviceRunTimeExists(ids);
        // 删除
        deviceRunTimeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DeviceRunTimeDO> validateDeviceRunTimeExists(Set<Long> ids) {
        List<DeviceRunTimeDO> resultList = deviceRunTimeMapper
            .selectList(DeviceRunTimeDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(DeviceRunTimeDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DEVICE_RUN_TIME_NOT_EXISTS.getCode(),
            DEVICE_RUN_TIME_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceRunTimeDO getDeviceRunTime(Long id) {
        return deviceRunTimeMapper.selectById(id);
    }

    @Override
    public List<DeviceRunTimeDO> getDeviceRunTimeList(Collection<Long> ids) {
        return deviceRunTimeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceRunTimeDO> getDeviceRunTimePage(DeviceRunTimePageReqVO pageReqVO) {
        return deviceRunTimeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DeviceRunTimeDO> getDeviceRunTimeList(DeviceRunTimeExportReqVO exportReqVO) {
        return deviceRunTimeMapper.selectList(exportReqVO);
    }

    @Override
    public List<DeviceRunTimeDO> getAllDeviceRunTimeList() {
        return deviceRunTimeMapper.selectList(new DeviceRunTimeExportReqVO());
    }

    /**
     * 公共处理需要处理的数据
     * @param list 待处理数据
     * @param type 处理数据类型
     */
    @Override
    public void handleAllData(List<String> list,String type){
        if(null == list){
            return;
        }
        for (String data: list){
            RunningStateCacheVO vo = JSONUtil.toBean(data, RunningStateCacheVO.class);
            Date startTime = vo.getStartTime();
            Date endTime = vo.getEndTime();

            // 活动的情况，只需要计算开始时间跟当前时间即可
            if(vo.getAction() && ObjectUtil.isNotEmpty(startTime)){
                this.insertRunTimeData(vo.getDeviceCode(), type, startTime, new Date());

            }
            // 非活动情况
            if(!vo.getAction() && ObjectUtil.isNotEmpty(startTime) && ObjectUtil.isNotEmpty(endTime)){
                this.insertRunTimeData(vo.getDeviceCode(), type, startTime, endTime);
            }
            // 处理完后清空redis缓存
            this.clearCache(vo, type);
        }
    }

    private void insertRunTimeData(String deviceCode, String type, Date startTime, Date endTime){
        Date thisTime = startTime;
        do{
            DeviceRunTimeDO deviceRunTimeDO = new DeviceRunTimeDO();
            deviceRunTimeDO.setType(type);
            deviceRunTimeDO.setDeviceCode(deviceCode);
            deviceRunTimeDO.setRunTime(thisTime);
            deviceRunTimeDO.setYear(Integer.parseInt(DateUtil.format(thisTime, "yyyy")));
            deviceRunTimeDO.setMonth(Integer.parseInt(DateUtil.format(thisTime, "MM")));
            deviceRunTimeDO.setDay(Integer.parseInt(DateUtil.format(thisTime, "dd")));
            deviceRunTimeDO.setHour(Integer.parseInt(DateUtil.format(thisTime, "HH")));
            deviceRunTimeDO.setMinute(Integer.parseInt(DateUtil.format(thisTime, "mm")));
            deviceRunTimeMapper.insert(deviceRunTimeDO);

            //加一分钟
            thisTime = DateUtil.offsetMinute(thisTime, 1);
        }while (thisTime.compareTo(endTime) <= 0);
    }

    /**
     * 处理完后清空redis缓存
     * @param vo 数据
     * @param type 类型
     */
    private void clearCache(RunningStateCacheVO vo, String type){
        // 单独处理离线，如果离线是活动的，只更新开始时间，如果不活动直接清理
        if(DeviceRunTimeTypeEnum.offline.name().equals(type) && vo.getAction()){
            vo.setStartTime(new Date());
            redisUtil.set(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + vo.getDeviceCode(), JSONUtil.toJsonStr(vo));
            return;
        }

        vo.setStartTime(null);
        vo.setEndTime(null);
        if(DeviceRunTimeTypeEnum.online.name().equals(type)){
            redisUtil.set(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + vo.getDeviceCode(), JSONUtil.toJsonStr(vo));
        }
        if(DeviceRunTimeTypeEnum.offline.name().equals(type)){
            redisUtil.set(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + vo.getDeviceCode(), JSONUtil.toJsonStr(vo));
        }
        if(DeviceRunTimeTypeEnum.running.name().equals(type)){
            redisUtil.set(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + vo.getDeviceCode(), JSONUtil.toJsonStr(vo));
        }
        if(DeviceRunTimeTypeEnum.fault.name().equals(type)){
            redisUtil.set(RedisKeyConstants.RUN_TIME_DEVICE_FAULT + ":" + vo.getDeviceCode(), JSONUtil.toJsonStr(vo));
        }
    }
}
