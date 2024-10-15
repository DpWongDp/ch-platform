package com.sn.platform.module.visitor.service.appointmentfollow;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowPageReqVO;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.appointmentfollow.AppointmentFollowDO;
import com.sn.platform.module.visitor.dal.mysql.appointmentfollow.AppointmentFollowMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.visitor.enums.ErrorCodeConstants.APPOINTMENT_FOLLOW_NOT_EXISTS;

/**
 * 预约随访人员 Service 实现类
 *
 * @author 系统管理员
 */
@Service
@Validated
public class AppointmentFollowServiceImpl extends ServiceImpl<AppointmentFollowMapper, AppointmentFollowDO> implements AppointmentFollowService {

    @Resource
    private AppointmentFollowMapper appointmentFollowMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAppointmentFollow(AppointmentFollowSaveReqVO createReqVO) {
        // 插入
        AppointmentFollowDO appointmentFollow = BeanUtils.toBean(createReqVO, AppointmentFollowDO.class);
        appointmentFollow.setId(UUID.randomUUID().toString());
        appointmentFollowMapper.insert(appointmentFollow);
        // 返回
        return appointmentFollow.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchCreateAppointmentFollow(List<AppointmentFollowSaveReqVO> createReqVOList,
                                             String appointmentId) {
        // 删除所有在新增
        appointmentFollowMapper.delete(Wrappers.<AppointmentFollowDO>lambdaQuery()
                .eq(AppointmentFollowDO::getAppointmentId, appointmentId));

        // 批量新增
        createReqVOList.forEach(item -> {
            item.setAppointmentId(appointmentId);
            this.createAppointmentFollow(item);
        });
    }

    @Override
    public void updateAppointmentFollow(AppointmentFollowSaveReqVO updateReqVO) {
        // 校验存在
        validateAppointmentFollowExists(updateReqVO.getId());
        // 更新
        AppointmentFollowDO updateObj = BeanUtils.toBean(updateReqVO, AppointmentFollowDO.class);
        appointmentFollowMapper.updateById(updateObj);
    }

    @Override
    public void deleteAppointmentFollow(String id) {
        // 校验存在
        validateAppointmentFollowExists(id);
        // 删除
        appointmentFollowMapper.deleteById(id);
    }

    private void validateAppointmentFollowExists(String id) {
        if (appointmentFollowMapper.selectById(id) == null) {
            throw exception(APPOINTMENT_FOLLOW_NOT_EXISTS);
        }
    }

    @Override
    public AppointmentFollowDO getAppointmentFollow(String id) {
        return appointmentFollowMapper.selectById(id);
    }

    @Override
    public PageResult<AppointmentFollowDO> getAppointmentFollowPage(AppointmentFollowPageReqVO pageReqVO) {
        return appointmentFollowMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AppointmentFollowDO> getAllAppointmentFollowList(AppointmentFollowPageReqVO pageReqVO) {
        return appointmentFollowMapper.selectAllList(pageReqVO);
    }

}