package com.sn.platform.module.security.service.alarmhandler;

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
        // 插入
        AlarmHandlerDO alarmHandler = BeanUtils.toBean(createReqVO, AlarmHandlerDO.class);
        alarmHandler.setId(UUID.randomUUID().toString());
        alarmHandlerMapper.insert(alarmHandler);
        // 返回
        return alarmHandler.getId();
    }

    @Override
    public void updateAlarmHandler(AlarmHandlerSaveReqVO updateReqVO) {
        // 校验存在
        validateAlarmHandlerExists(updateReqVO.getId());
        // 更新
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