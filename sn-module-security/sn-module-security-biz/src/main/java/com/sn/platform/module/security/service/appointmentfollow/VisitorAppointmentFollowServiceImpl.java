package com.sn.platform.module.security.service.appointmentfollow;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowPageReqVO;
import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.appointmentfollow.VisitorAppointmentFollowDO;
import com.sn.platform.module.security.dal.mysql.appointmentfollow.VisitorAppointmentFollowMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.APPOINTMENT_FOLLOW_NOT_EXISTS;

/**
 * 预约随访人员 Service 实现类
 *
 * @author 系统管理员
 */
@Service
@Validated
public class VisitorAppointmentFollowServiceImpl extends ServiceImpl<VisitorAppointmentFollowMapper, VisitorAppointmentFollowDO> implements VisitorAppointmentFollowService {

    @Resource
    private VisitorAppointmentFollowMapper visitorAppointmentFollowMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAppointmentFollow(VisitorAppointmentFollowSaveReqVO createReqVO) {
        // 插入
        VisitorAppointmentFollowDO appointmentFollow = BeanUtils.toBean(createReqVO, VisitorAppointmentFollowDO.class);
        appointmentFollow.setId(UUID.randomUUID().toString());
        visitorAppointmentFollowMapper.insert(appointmentFollow);
        // 返回
        return appointmentFollow.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchCreateAppointmentFollow(List<VisitorAppointmentFollowSaveReqVO> createReqVOList,
                                             String appointmentId) {
        // 删除所有在新增
        visitorAppointmentFollowMapper.delete(Wrappers.<VisitorAppointmentFollowDO>lambdaQuery()
                .eq(VisitorAppointmentFollowDO::getAppointmentId, appointmentId));

        // 批量新增
        createReqVOList.forEach(item -> {
            item.setAppointmentId(appointmentId);
            this.createAppointmentFollow(item);
        });
    }

    @Override
    public void updateAppointmentFollow(VisitorAppointmentFollowSaveReqVO updateReqVO) {
        // 校验存在
        validateAppointmentFollowExists(updateReqVO.getId());
        // 更新
        VisitorAppointmentFollowDO updateObj = BeanUtils.toBean(updateReqVO, VisitorAppointmentFollowDO.class);
        visitorAppointmentFollowMapper.updateById(updateObj);
    }

    @Override
    public void deleteAppointmentFollow(String id) {
        // 校验存在
        validateAppointmentFollowExists(id);
        // 删除
        visitorAppointmentFollowMapper.deleteById(id);
    }

    private void validateAppointmentFollowExists(String id) {
        if (visitorAppointmentFollowMapper.selectById(id) == null) {
            throw exception(APPOINTMENT_FOLLOW_NOT_EXISTS);
        }
    }

    @Override
    public VisitorAppointmentFollowDO getAppointmentFollow(String id) {
        return visitorAppointmentFollowMapper.selectById(id);
    }

    @Override
    public PageResult<VisitorAppointmentFollowDO> getAppointmentFollowPage(VisitorAppointmentFollowPageReqVO pageReqVO) {
        return visitorAppointmentFollowMapper.selectPage(pageReqVO);
    }

    @Override
    public List<VisitorAppointmentFollowDO> getAllAppointmentFollowList(VisitorAppointmentFollowPageReqVO pageReqVO) {
        return visitorAppointmentFollowMapper.selectAllList(pageReqVO);
    }

}