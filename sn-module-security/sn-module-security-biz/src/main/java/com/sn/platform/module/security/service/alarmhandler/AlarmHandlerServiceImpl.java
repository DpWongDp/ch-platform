package com.sn.platform.module.security.service.alarmhandler;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmhandler.AlarmHandlerDO;
import com.sn.platform.module.security.dal.mysql.alarmhandler.AlarmHandlerMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_HANDLER_NOT_EXISTS;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_HANDLER_EXISTS;


/**
 * 告警处理人 Service 实现类
 *
 * @author 系统管理员
 */
@Service
@Validated
public class AlarmHandlerServiceImpl extends ServiceImpl<AlarmHandlerMapper, AlarmHandlerDO> implements AlarmHandlerService {

    @Resource
    private AlarmHandlerMapper alarmHandlerMapper;

    @Override
    public String createAlarmHandler(AlarmHandlerSaveReqVO createReqVO) {
        // 1.校验该告警处理人是否新增过
        validateAlarmHandlerIsNew(createReqVO.getUserId(), null, false);
        // 2.插入
        AlarmHandlerDO alarmHandler = BeanUtils.toBean(createReqVO, AlarmHandlerDO.class);
        alarmHandler.setId(UUID.randomUUID().toString());
        alarmHandlerMapper.insert(alarmHandler);
        // 3.返回
        return alarmHandler.getId();
    }

    @Override
    public void updateAlarmHandler(AlarmHandlerSaveReqVO updateReqVO) {
        // 1.校验告警处理人这条信息是否存在
        validateAlarmHandlerExists(updateReqVO.getId());
        // 2.校验该告警处理人是否新增过,除了当前本身这条
        validateAlarmHandlerIsNew(updateReqVO.getUserId(), updateReqVO.getId(), true);
        // 3.更新
        AlarmHandlerDO updateObj = BeanUtils.toBean(updateReqVO, AlarmHandlerDO.class);
        alarmHandlerMapper.updateById(updateObj);
    }

    @Override
    public void deleteAlarmHandler(String id) {
        // 校验存在
        validateAlarmHandlerExists(id);
        // 删除
        alarmHandlerMapper.deleteById(id);
    }

    /**
     * 校验该告警处理人是否新增过，除了当前本身这条
     * @param userId 人员Id
     * @param id 主键（新增时为 null，更新时为当前记录的ID）
     * @param isUpdate 是否为更新操作
     */
    private void validateAlarmHandlerIsNew(Long userId, String id, boolean isUpdate) {
        List<AlarmHandlerDO> alarmHandlerDOList = alarmHandlerMapper.selectList(AlarmHandlerDO::getUserId, userId);

        // 如果列表不为空，且是更新操作，则排除当前 ID
        if (CollUtil.isNotEmpty(alarmHandlerDOList) && alarmHandlerDOList.stream()
                .anyMatch(alarmHandlerDO -> isUpdate ? !alarmHandlerDO.getId().equals(id) : true)) {
            throw exception(ALARM_HANDLER_EXISTS);
        }
    }
    /**
     * 校验告警处理人这条信息是否存在
     * @param id
     */
    private void validateAlarmHandlerExists(String id) {
        if (alarmHandlerMapper.selectById(id) == null) {
            throw exception(ALARM_HANDLER_NOT_EXISTS);
        }
    }

    @Override
    public AlarmHandlerDO getAlarmHandler(String id) {
        return alarmHandlerMapper.selectById(id);
    }

    @Override
    public PageResult<AlarmHandlerDO> getAlarmHandlerPage(AlarmHandlerPageReqVO pageReqVO) {
        return alarmHandlerMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmHandlerDO> getAllAlarmHandlerList(AlarmHandlerPageReqVO pageReqVO) {
        return alarmHandlerMapper.selectAllList(pageReqVO);
    }

}