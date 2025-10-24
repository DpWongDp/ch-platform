package com.sn.platform.module.security.service.visitrecord;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitRecordRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordDetailVOVisitor;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.dal.dataobject.visitrecord.VisitorVisitRecordDO;
import com.sn.platform.module.security.dal.mysql.appointment.VisitorAppointmentMapper;
import com.sn.platform.module.security.dal.mysql.visitrecord.VisitorVisitRecordMapper;
import com.sn.platform.module.security.enums.appointment.VisitorAppointmentStateEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.*;

/**
 * 访客到访记录 Service 实现类
 *
 * @author 系统管理员
 */
@Service
@Validated
public class VisitorVisitRecordServiceImpl extends ServiceImpl<VisitorVisitRecordMapper, VisitorVisitRecordDO> implements VisitorVisitRecordService {

    private final VisitorVisitRecordMapper visitorVisitRecordMapper;
    private final VisitorAppointmentMapper visitorAppointmentMapper;

    public VisitorVisitRecordServiceImpl(VisitorVisitRecordMapper visitorVisitRecordMapper, VisitorAppointmentMapper visitorAppointmentMapper) {
        this.visitorVisitRecordMapper = visitorVisitRecordMapper;
        this.visitorAppointmentMapper = visitorAppointmentMapper;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createVisitRecord(VisitorVisitRecordSaveReqVO createReqVO) {
        VisitorAppointmentDO visitorAppointmentDO = visitorAppointmentMapper.selectById(createReqVO.getAppointmentId());
        if(ObjectUtil.isNull(visitorAppointmentDO)){
            throw exception(APPOINTMENT_NOT_EXISTS);
        }
        if(ObjectUtil.isNull(visitorAppointmentDO.getState()) || !VisitorAppointmentStateEnum.APPOINTMENT.getCode().equals(visitorAppointmentDO.getState())){
            throw exception(APPOINTMENT_NOT_AUDIT);

        }
        // 插入
        VisitorVisitRecordDO visitRecord = visitorVisitRecordMapper.selectOne(Wrappers.<VisitorVisitRecordDO>lambdaQuery()
                .eq(VisitorVisitRecordDO::getAppointmentId, createReqVO.getAppointmentId()));
        if(ObjectUtil.isNotNull(visitRecord)){
            throw exception(VISIT_RECORD_EXISTS);
        }
        visitRecord = BeanUtils.toBean(createReqVO, VisitorVisitRecordDO.class);
        visitRecord.setId(UUID.randomUUID().toString());
        visitRecord.setPassTime(LocalDateTime.now());
        visitorVisitRecordMapper.insert(visitRecord);

        // 更新访客预约状态
        if(ObjectUtil.isNotNull(visitorAppointmentDO)){
            visitorAppointmentDO.setState(VisitorAppointmentStateEnum.SUCCEED.getCode());
            visitorAppointmentMapper.updateById(visitorAppointmentDO);
        }
        // 返回
        return visitRecord.getId();
    }

    @Override
    public void updateVisitRecord(VisitorVisitRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitRecordExists(updateReqVO.getId());
        // 更新
        VisitorVisitRecordDO updateObj = BeanUtils.toBean(updateReqVO, VisitorVisitRecordDO.class);
        visitorVisitRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteVisitRecord(String id) {
        // 校验存在
        validateVisitRecordExists(id);
        // 删除
        visitorVisitRecordMapper.deleteById(id);
    }

    private void validateVisitRecordExists(String id) {
        if (visitorVisitRecordMapper.selectById(id) == null) {
            throw exception(VISIT_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public VisitorVisitRecordDetailVOVisitor getVisitRecord(String id) {
        VisitorVisitRecordDO visitRecord = visitorVisitRecordMapper.selectById(id);
        if (ObjectUtil.isNull(visitRecord)) {
            throw exception(VISIT_RECORD_NOT_EXISTS);
        }
        VisitorAppointmentDO appointment = visitorAppointmentMapper.selectById(visitRecord.getAppointmentId());
        if (ObjectUtil.isNull(appointment)) {
            throw exception(APPOINTMENT_NOT_EXISTS);
        }
        VisitorVisitRecordDetailVOVisitor result = BeanUtils.toBean(appointment, VisitorVisitRecordDetailVOVisitor.class);
        result.setId(visitRecord.getId());
        result.setAppointmentId(visitRecord.getAppointmentId());
        result.setPassAddress(visitRecord.getPassAddress());
        result.setPassTime(visitRecord.getPassTime());
        result.setType(visitRecord.getType());
        return result;
    }

    @Override
    public PageResult<VisitorVisitRecordRespVO> getVisitRecordPage(VisitorVisitRecordPageReqVO pageReqVO) {
        Page<VisitorVisitRecordRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<VisitorVisitRecordRespVO> iPage = visitorVisitRecordMapper.findByPage(page, pageReqVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<VisitorVisitRecordDO> getAllVisitRecordList(VisitorVisitRecordPageReqVO pageReqVO) {
        return visitorVisitRecordMapper.selectAllList(pageReqVO);
    }

    @Override
    public List<VisitRecordRespVO> getTodayVisitRecord() {
        List<VisitRecordRespVO> list = new ArrayList<>();
        //今日
        Date now = new Date();
        List<VisitorVisitRecordDO> visitRecords = visitorVisitRecordMapper.selectList(Wrappers.<VisitorVisitRecordDO>lambdaQuery()
                .between(VisitorVisitRecordDO::getPassTime, DateUtil.beginOfDay(now), DateUtil.endOfDay(now)));
        if(CollectionUtil.isEmpty(visitRecords)){
            // 记录为空则直接返回
            return list;
        }
        List<VisitorAppointmentDO> visitorAppointments = visitorAppointmentMapper.selectList(Wrappers.<VisitorAppointmentDO>lambdaQuery()
                .in(VisitorAppointmentDO::getId, visitRecords.stream().map(VisitorVisitRecordDO::getAppointmentId)
                                .collect(Collectors.toSet())));
        visitRecords.forEach(visitRecord -> {
            VisitorAppointmentDO visitorAppointment = visitorAppointments.stream()
                    .filter(i -> i.getId().equals(visitRecord.getAppointmentId())).findFirst()
                    .orElse(null);
            if(ObjectUtil.isNotNull(visitorAppointment)){
                VisitRecordRespVO visitRecordRespVO = VisitRecordRespVO.of();
                visitRecordRespVO.setName(visitorAppointment.getName());
                visitRecordRespVO.setAddress(visitorAppointment.getAddress());
                visitRecordRespVO.setPassivityName(visitorAppointment.getPassivityName());
                visitRecordRespVO.setPassTime(visitorAppointment.getPassivityTime());
                list.add(visitRecordRespVO);
            }
        });
        // 根据passivityTime倒序排序
        list.sort(Comparator.comparing(VisitRecordRespVO::getPassTime).reversed());
        return list;
    }
}