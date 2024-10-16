package com.sn.platform.module.visitor.service.visitrecord;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordPageReqVO;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.appointment.AppointmentDO;
import com.sn.platform.module.visitor.dal.dataobject.visitrecord.VisitRecordDO;
import com.sn.platform.module.visitor.dal.mysql.appointment.AppointmentMapper;
import com.sn.platform.module.visitor.dal.mysql.visitrecord.VisitRecordMapper;
import com.sn.platform.module.visitor.enums.appointment.AppointmentStateEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.visitor.enums.ErrorCodeConstants.VISIT_RECORD_NOT_EXISTS;

/**
 * 访客到访记录 Service 实现类
 *
 * @author 系统管理员
 */
@Service
@Validated
public class VisitRecordServiceImpl extends ServiceImpl<VisitRecordMapper, VisitRecordDO> implements VisitRecordService {

    private final VisitRecordMapper visitRecordMapper;
    private final AppointmentMapper appointmentMapper;

    public VisitRecordServiceImpl(VisitRecordMapper visitRecordMapper, AppointmentMapper appointmentMapper) {
        this.visitRecordMapper = visitRecordMapper;
        this.appointmentMapper = appointmentMapper;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createVisitRecord(VisitRecordSaveReqVO createReqVO) {
        // 插入
        VisitRecordDO visitRecord = BeanUtils.toBean(createReqVO, VisitRecordDO.class);
        visitRecord.setId(UUID.randomUUID().toString());
        visitRecordMapper.insert(visitRecord);

        // 更新访客预约状态
        AppointmentDO appointmentDO = appointmentMapper.selectById(visitRecord.getAppointmentId());
        if(ObjectUtil.isNotNull(appointmentDO)){
            appointmentDO.setState(AppointmentStateEnum.SUCCEED.getCode());
            appointmentMapper.updateById(appointmentDO);
        }
        // 返回
        return visitRecord.getId();
    }

    @Override
    public void updateVisitRecord(VisitRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitRecordExists(updateReqVO.getId());
        // 更新
        VisitRecordDO updateObj = BeanUtils.toBean(updateReqVO, VisitRecordDO.class);
        visitRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteVisitRecord(String id) {
        // 校验存在
        validateVisitRecordExists(id);
        // 删除
        visitRecordMapper.deleteById(id);
    }

    private void validateVisitRecordExists(String id) {
        if (visitRecordMapper.selectById(id) == null) {
            throw exception(VISIT_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public VisitRecordDO getVisitRecord(String id) {
        return visitRecordMapper.selectById(id);
    }

    @Override
    public PageResult<VisitRecordDO> getVisitRecordPage(VisitRecordPageReqVO pageReqVO) {
        return visitRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<VisitRecordDO> getAllVisitRecordList(VisitRecordPageReqVO pageReqVO) {
        return visitRecordMapper.selectAllList(pageReqVO);
    }

}