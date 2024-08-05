package com.sn.platform.module.assets.service.devicerunlogs;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsPageReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsUpdateReqVO;
import com.sn.platform.module.assets.convert.devicerunlogs.DeviceRunLogsConvert;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import com.sn.platform.module.assets.dal.dataobject.devicerunlogs.DeviceRunLogsDO;
import com.sn.platform.module.assets.dal.mysql.devicerunlogs.DeviceRunLogsMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.devicerunlogs.DeviceRunLogsEnum;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.DEVICE_RUN_LOGS_NOT_EXISTS;

/**
 * 设备运行时长日志记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DeviceRunLogsServiceImpl implements DeviceRunLogsService {

    @Resource
    private DeviceRunLogsMapper deviceRunLogsMapper;
    @Resource
    private PropertyDocumentMapper propertyDocumentMapper;
    @Resource
    private  RedisUtil redisUtil;
    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public Long createDeviceRunLogs(DeviceRunLogsCreateReqVO createReqVO) {
        // 插入
        DeviceRunLogsDO deviceRunLogs = DeviceRunLogsConvert.INSTANCE.convert(createReqVO);
        deviceRunLogsMapper.insert(deviceRunLogs);
        // 返回
        return deviceRunLogs.getId();
    }

    @Override
    public void updateDeviceRunLogs(DeviceRunLogsUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceRunLogsExists(updateReqVO.getId());
        // 更新
        DeviceRunLogsDO updateObj = DeviceRunLogsConvert.INSTANCE.convert(updateReqVO);
        deviceRunLogsMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceRunLogs(Long id) {
        // 校验存在
        validateDeviceRunLogsExists(id);
        // 删除
        deviceRunLogsMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DeviceRunLogsDO validateDeviceRunLogsExists(Long id) {
        DeviceRunLogsDO result = deviceRunLogsMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_RUN_LOGS_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceRunLogs(Set<Long> ids) {
        // 校验存在
        validateDeviceRunLogsExists(ids);
        // 删除
        deviceRunLogsMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DeviceRunLogsDO> validateDeviceRunLogsExists(Set<Long> ids) {
        List<DeviceRunLogsDO> resultList = deviceRunLogsMapper
            .selectList(DeviceRunLogsDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(DeviceRunLogsDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DEVICE_RUN_LOGS_NOT_EXISTS.getCode(),
            DEVICE_RUN_LOGS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceRunLogsDO getDeviceRunLogs(Long id) {
        return deviceRunLogsMapper.selectById(id);
    }

    @Override
    public List<DeviceRunLogsDO> getDeviceRunLogsList(Collection<Long> ids) {
        return deviceRunLogsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceRunLogsDO> getDeviceRunLogsPage(DeviceRunLogsPageReqVO pageReqVO) {
        LambdaQueryWrapper<DeviceRunLogsDO> lqw= Wrappers.lambdaQuery();
        if (pageReqVO.getStartUpTime()!=null&&pageReqVO.getStartUpTime().length>0){
            lqw.ge(true,DeviceRunLogsDO::getCollectionTime,pageReqVO.getStartUpTime()[0]);
            lqw.lt(true,DeviceRunLogsDO::getLastCollectionTime,pageReqVO.getStartUpTime()[1]);
        }
        lqw.eq(true,DeviceRunLogsDO::getDeviceId,pageReqVO.getDeviceId());
        return deviceRunLogsMapper.selectPage(pageReqVO,lqw);
    }

    @Override
    public List<DeviceRunLogsDO> getDeviceRunLogsList(DeviceRunLogsExportReqVO exportReqVO) {
        LambdaQueryWrapper<DeviceRunLogsDO> lqw= Wrappers.lambdaQuery();
        if (exportReqVO.getStartUpTime()!=null&&exportReqVO.getStartUpTime().length>0){
            lqw.ge(true,DeviceRunLogsDO::getCollectionTime,exportReqVO.getStartUpTime()[0]);
            lqw.lt(true,DeviceRunLogsDO::getLastCollectionTime,exportReqVO.getStartUpTime()[1]);
        }
        lqw.eq(true,DeviceRunLogsDO::getDeviceId,exportReqVO.getDeviceId());
        return deviceRunLogsMapper.selectList(lqw);
    }

    @Override
    public List<DeviceRunLogsDO> getAllDeviceRunLogsList() {
        return deviceRunLogsMapper.selectList(new DeviceRunLogsExportReqVO());
    }
    @Override
    public void createDeviceRunLogs(DeviceModelHisDO deviceDO,Long deviceId) {
        String onlineList = redisUtil.getStr(RedisKeyConstants.RUN_LOGS_DEVICE_ONLINE_TIME + ":" + deviceDO.getDeviceCode());
        if (DeviceRunLogsEnum.ONLINE.getValue().equals(deviceDO.getValue())||Boolean.TRUE.toString().equals(deviceDO.getValue())) {
            if (StringUtils.isEmpty(onlineList)) {
                //传的对象
                redisUtil.set(RedisKeyConstants.RUN_LOGS_DEVICE_ONLINE_TIME + ":" + deviceDO.getDeviceCode(), JSONUtil.toJsonStr(deviceDO));
            }
        }
        LocalDateTime startTime = LocalDateTime.now();
        if (StringUtils.isNotEmpty(onlineList)) {
            DeviceModelHisDO property = JSONUtil.toBean(onlineList, DeviceModelHisDO.class);
            if (ObjectUtil.isNotEmpty(property)) {
                startTime = property.getCreateTime();
            }

        }
        if (DeviceRunLogsEnum.OFFLINE.getValue().equals(deviceDO.getValue())||Boolean.FALSE.toString().equals(deviceDO.getValue())) {
            LocalDateTime endTime =deviceDO.getCreateTime();
            //入库
            DeviceRunLogsDO deviceRunLogsDO = new DeviceRunLogsDO();
            deviceRunLogsDO.setDeviceId(deviceId);
            convert(startTime, endTime, deviceRunLogsDO);
            Duration duration = Duration.between(startTime, endTime);
            if (duration.toMinutes()>0){
                deviceRunLogsMapper.insert(deviceRunLogsDO);
                redisUtil.deleteObject(RedisKeyConstants.RUN_LOGS_DEVICE_ONLINE_TIME + ":" + deviceDO.getDeviceCode());
            }
        }
    }

    public static void convert(LocalDateTime startTime, LocalDateTime endTime, DeviceRunLogsDO deviceRunLogsDO) {
        deviceRunLogsDO.setCollectionTime(startTime);
        deviceRunLogsDO.setLastCollectionTime(endTime);
        Duration duration = Duration.between(startTime, endTime);
        deviceRunLogsDO.setRunTime(String.valueOf(duration.toMinutes()));
        if (startTime!=null){
            deviceRunLogsDO.setYear(Integer.parseInt(DateUtil.format(startTime, "yyyy")));
            deviceRunLogsDO.setMonth(Integer.parseInt(DateUtil.format(startTime, "MM")));
            deviceRunLogsDO.setDay(Integer.parseInt(DateUtil.format(startTime, "dd")));
            deviceRunLogsDO.setHour(Integer.parseInt(DateUtil.format(startTime, "HH")));
            deviceRunLogsDO.setMinute(Integer.parseInt(DateUtil.format(startTime, "mm")));
        }
    }
}
