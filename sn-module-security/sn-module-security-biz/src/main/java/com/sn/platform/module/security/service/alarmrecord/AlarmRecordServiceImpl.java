package com.sn.platform.module.security.service.alarmrecord;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordBimDTO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderSaveReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordRespVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.dal.mysql.alarmrecord.AlarmRecordMapper;
import com.sn.platform.module.security.enums.alarmrecord.AlarmHandleResultEnum;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import com.sn.platform.module.security.service.alarmorder.AlarmOrderService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_RECORD_NOT_EXISTS;

/**
 * 告警记录 Service 实现类
 *
 * @author 京广超管
 */
@Service
@Validated
public class AlarmRecordServiceImpl extends ServiceImpl<AlarmRecordMapper, AlarmRecordDO> implements AlarmRecordService {

    private final AlarmRecordMapper alarmRecordMapper;
    private final AlarmOrderService alarmOrderService;
    private final RedisUtil redisUtil;

    public AlarmRecordServiceImpl(AlarmRecordMapper alarmRecordMapper, AlarmOrderService alarmOrderService,
                                  RedisUtil redisUtil){

        this.alarmRecordMapper = alarmRecordMapper;
        this.alarmOrderService = alarmOrderService;
        this.redisUtil = redisUtil;
    }

    @Override
    public String createAlarmRecord(AlarmRecordSaveReqVO createReqVO) {
        // 插入
        AlarmRecordDO alarmRecord = BeanUtils.toBean(createReqVO, AlarmRecordDO.class);
        alarmRecord.setStatus(AlarmRecordStatusEnum.unconfirmed.ordinal());
        alarmRecordMapper.insert(alarmRecord);
        // 返回
        return alarmRecord.getId();
    }

    @Override
    public void updateAlarmRecord(AlarmRecordSaveReqVO updateReqVO) {
        // 校验存在
        AlarmRecordDO alarmRecordDO = validateAlarmRecordExists(updateReqVO.getId());
        // 更新
        AlarmRecordDO updateObj = BeanUtils.toBean(updateReqVO, AlarmRecordDO.class);
        updateObj.setHandleTime(LocalDateTime.now());
        updateObj.setStatus(AlarmRecordStatusEnum.confirmed.ordinal());
        if (AlarmHandleResultEnum.manualDelivery.ordinal() == updateObj.getHandleResult()) {
            if (SecurityFrameworkUtils.getLoginUserId() == null) {
                throw new SecurityException("登录失效，请重新登录！");
            }
            updateObj.setHandlerId(SecurityFrameworkUtils.getLoginUserId().toString());
            updateObj.setHandlerName(SecurityFrameworkUtils.getLoginUserNickname());
        }
        alarmRecordMapper.updateById(updateObj);
        try {
            AlarmRecordDO alarmRecord = alarmRecordMapper.selectById(Long.valueOf(updateReqVO.getId()));
            if (alarmRecord != null) {
                redisUtil.set("alarm_device:" + alarmRecord.getDeviceId(), "1", 60 * 60 * 24);
            }
        } catch (Exception e) {
            log.error("告警设备缓存设置异常",e);
        }

        if(AlarmHandleResultEnum.manualDelivery.ordinal() == updateObj.getHandleResult()){
            // 手动派单则发起告警工单流程
            AlarmOrderSaveReqVO orderSaveReqVO = new AlarmOrderSaveReqVO();
            orderSaveReqVO.setAlarmRecordId(alarmRecordDO.getId());
            orderSaveReqVO.setName(alarmRecordDO.getAlarmName());
            orderSaveReqVO.setContent(alarmRecordDO.getAlarmDesc());
            orderSaveReqVO.setHandlerId(updateReqVO.getHandlerId());
            orderSaveReqVO.setHandlerName(updateReqVO.getHandlerName());
            orderSaveReqVO.setHandlerMobile(updateReqVO.getHandlerMobile());
            alarmOrderService.createAlarmOrder(orderSaveReqVO);
        }
    }

    @Override
    public void batchHandle(AlarmRecordHandleReqVO handleReqVO) {
        if(AlarmHandleResultEnum.manualDelivery.ordinal() == handleReqVO.getHandleResult()){
            throw exception("仅支持手动发起派单，请勿批量发起派单");
        }
        List<AlarmRecordDO> list = new ArrayList<>();
        handleReqVO.getIds().forEach(id -> {
            AlarmRecordDO alarmRecordDO = new AlarmRecordDO();
            alarmRecordDO.setId(id);
            alarmRecordDO.setStatus(AlarmRecordStatusEnum.confirmed.ordinal());
            alarmRecordDO.setHandleResult(handleReqVO.getHandleResult());
            alarmRecordDO.setHandleSuggestion(handleReqVO.getHandleSuggestion());
            alarmRecordDO.setHandleTime(LocalDateTime.now());
            alarmRecordDO.setHandlerId(handleReqVO.getHandlerId());
            alarmRecordDO.setHandlerName(handleReqVO.getHandlerName());
            list.add(alarmRecordDO);
            try {
                AlarmRecordDO alarmRecord = alarmRecordMapper.selectById(Long.valueOf(id));
                if (alarmRecord != null) {
                    redisUtil.set("alarm_device:" + alarmRecord.getDeviceId(), "1", 60 * 60 * 24);
                }
            } catch (Exception e) {
                log.error("告警设备缓存设置异常",e);
            }
        });
        alarmRecordMapper.updateBatch(list);


    }

    @Override
    public void deleteAlarmRecord(String id) {
        // 校验存在
        validateAlarmRecordExists(id);
        // 删除
        alarmRecordMapper.deleteById(id);
    }

    private AlarmRecordDO validateAlarmRecordExists(String id) {
        var entity = alarmRecordMapper.selectById(id);
        if (entity == null) {
            throw exception(ALARM_RECORD_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public AlarmRecordRespVO getAlarmRecord(String id) {
        AlarmRecordDO alarmRecord = alarmRecordMapper.selectById(id);
        return BeanUtils.toBean(alarmRecord, AlarmRecordRespVO.class);
    }

    @Override
    public PageResult<AlarmRecordDO> getAlarmRecordPage(AlarmRecordPageReqVO pageReqVO) {
        return alarmRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmRecordDO> getAllAlarmRecordList(AlarmRecordPageReqVO pageReqVO) {
        return alarmRecordMapper.selectAllList(pageReqVO);
    }

    @Override
    public List<AlarmRecordBimDTO> getAlarmRecordPageForBim(AlarmRecordPageReqVO pageReqVO) {
        return alarmRecordMapper.getRecordListForBim(pageReqVO);
    }

    @Override
    public Long countRecordListForBim(AlarmRecordPageReqVO reqVO) {
        return alarmRecordMapper.countRecordListForBim(reqVO);
    }
}