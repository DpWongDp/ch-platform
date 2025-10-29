package com.sn.platform.module.security.service.appointment;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.security.controller.admin.appointment.vo.AppointmentSaveReqVO;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentHandleReqVO;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentPageReqVO;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorConditionRespVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.dal.mysql.appointment.VisitorAppointmentMapper;
import com.sn.platform.module.security.enums.appointment.VisitorAppointmentSourceTypeEnum;
import com.sn.platform.module.security.enums.appointment.VisitorAppointmentStateEnum;
import com.sn.platform.module.security.service.appointmentfollow.VisitorAppointmentFollowService;
import com.sn.platform.module.security.utils.IdGenerateUtil;
import com.sn.platform.module.security.utils.QRCodeUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.APPOINTMENT_NOT_EXISTS;

/**
 * 访客预约 Service 实现类
 *
 * @author 系统管理员
 */
@Slf4j
@Service
@Validated
public class VisitorAppointmentServiceImpl extends ServiceImpl<VisitorAppointmentMapper, VisitorAppointmentDO> implements VisitorAppointmentService {

    private final VisitorAppointmentMapper visitorAppointmentMapper;
    private final BpmInstanceBizApi bpmInstanceBizApi;
    private final FileApi fileApi;
    private final VisitorAppointmentFollowService visitorAppointmentFollowService;
    private final BpmTaskApi bpmTaskApi;

    public VisitorAppointmentServiceImpl(VisitorAppointmentMapper visitorAppointmentMapper, BpmInstanceBizApi bpmInstanceBizApi,
                                         FileApi fileApi, VisitorAppointmentFollowService visitorAppointmentFollowService,
                                         BpmTaskApi bpmTaskApi){
        this.visitorAppointmentMapper = visitorAppointmentMapper;
        this.bpmInstanceBizApi = bpmInstanceBizApi;
        this.fileApi = fileApi;
        this.visitorAppointmentFollowService = visitorAppointmentFollowService;
        this.bpmTaskApi = bpmTaskApi;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAppointment(AppointmentSaveReqVO createReqVO) {
        // 插入
        VisitorAppointmentDO appointment = BeanUtils.toBean(createReqVO, VisitorAppointmentDO.class);
        appointment.setId(UUID.randomUUID().toString());
        appointment.setState(VisitorAppointmentStateEnum.WAITING_AUDIT.getCode());
        // 数据来源为“系统新增”
        appointment.setSourceType(VisitorAppointmentSourceTypeEnum.SYSTEM_NEW.getCode());
        // 生成二维码、生成预约编号
        appointment.setCode(IdGenerateUtil.generateVisitorCode());
        String uuid = IdUtil.simpleUUID();
        BufferedImage qrImage = QRCodeUtils.getBufferedImage(appointment.getCode());
        InputStream inputStream = null;
        try(
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ){
            if(ObjectUtil.isNotNull(qrImage)){
                ImageIO.write(qrImage, "png", outputStream);
                inputStream = new ByteArrayInputStream(outputStream.toByteArray());
                FileCreateReqDTO createReqDTO = new FileCreateReqDTO();
                createReqDTO.setName(uuid + ".png");
                createReqDTO.setPath(uuid + ".png");
                createReqDTO.setContent(IOUtils.toByteArray(inputStream));
                FileResultRespVO fileResult = fileApi.createFilesOrigin(createReqDTO).getCheckedData();
                appointment.setQrcodeUrl(fileResult.getUrl());
            }
        }catch (Exception e){
            log.error("[createAppointment] 访客预约生产二维码失败：[{}]", e.getMessage());
        }finally {
            IOUtils.closeQuietly(inputStream);
        }
        if(CollectionUtil.isNotEmpty(createReqVO.getFollows())){
            appointment.setFollowQuality(createReqVO.getFollows().size());
        }
        visitorAppointmentMapper.insert(appointment);

        // 生成随访人员记录
        if(CollectionUtil.isNotEmpty(createReqVO.getFollows())){
            visitorAppointmentFollowService.batchCreateAppointmentFollow(createReqVO.getFollows(), appointment.getId());
        }

        // 生成工作流
        String instanceId = bpmInstanceBizApi.createProcessInstance(
                        new BpmProcessInstanceCreateReqDTO()
                                .setProcessDefinitionKey(ProcessKeyEnum.VISITOR_APPOINTMENT_FLOW.getKey())
                                .setBusinessKey(String.valueOf(appointment.getId())))
                .getCheckedData();
        appointment.setInstanceId(instanceId);
        visitorAppointmentMapper.updateById(appointment);
        // 返回
        return appointment.getId();
    }

    @Override
    public void updateAppointment(AppointmentSaveReqVO updateReqVO) {
        // 校验存在
        validateAppointmentExists(updateReqVO.getId());
        // 更新
        VisitorAppointmentDO updateObj = BeanUtils.toBean(updateReqVO, VisitorAppointmentDO.class);
        if(CollectionUtil.isNotEmpty(updateReqVO.getFollows())){
            updateObj.setFollowQuality(updateReqVO.getFollows().size());
            visitorAppointmentFollowService.batchCreateAppointmentFollow(updateReqVO.getFollows(), updateObj.getId());
        }
        visitorAppointmentMapper.updateById(updateObj);
    }

    @Override
    public Boolean approve(VisitorAppointmentHandleReqVO reqVO) {
        // 处理流程
        TaskRespResultDTO taskResult = bpmTaskApi.approveResult(reqVO).getCheckedData();
        // 更新业务状态
        VisitorAppointmentDO visitorAppointmentDO = visitorAppointmentMapper.selectById(reqVO.getBusinessId());
        VisitorAppointmentStateEnum appointmentState = VisitorAppointmentStateEnum.valueOf(visitorAppointmentDO.getState());

        VisitorAppointmentDO updateObj = new VisitorAppointmentDO().setId(reqVO.getBusinessId())
                .setState(taskResult.isSuccess() ? appointmentState.getApproveType().getCode() :
                        appointmentState.getRejectType().getCode());
        visitorAppointmentMapper.updateById(updateObj);
        return true;
    }

    @Override
    public void deleteAppointment(String id) {
        // 校验存在
        validateAppointmentExists(id);
        // 删除
        visitorAppointmentMapper.deleteById(id);
    }

    private void validateAppointmentExists(String id) {
        if (visitorAppointmentMapper.selectById(id) == null) {
            throw exception(APPOINTMENT_NOT_EXISTS);
        }
    }

    @Override
    public VisitorAppointmentDO getAppointment(String id) {
        return visitorAppointmentMapper.selectById(id);
    }

    @Override
    public PageResult<VisitorAppointmentDO> getAppointmentPage(VisitorAppointmentPageReqVO pageReqVO) {
        return visitorAppointmentMapper.selectPage(pageReqVO);
    }

    @Override
    public List<VisitorAppointmentDO> getAllAppointmentList(VisitorAppointmentPageReqVO pageReqVO) {
        return visitorAppointmentMapper.selectAllList(pageReqVO);
    }

    @Override
    public VisitorConditionRespVO getVisitorCondition() {
        //今日
        Date now = new Date();
        VisitorConditionRespVO vo = VisitorConditionRespVO.of();
        vo.setTodaySubscribeTotal(Math.toIntExact(visitorAppointmentMapper.selectCount(Wrappers.<VisitorAppointmentDO>lambdaQuery()
                .between(VisitorAppointmentDO::getPassivityTime, DateUtil.beginOfDay(now), DateUtil.endOfDay(now))
                .eq(VisitorAppointmentDO::getState, VisitorAppointmentStateEnum.APPOINTMENT.getCode()))));

        vo.setVisitTotal(Math.toIntExact(visitorAppointmentMapper.selectCount(Wrappers.<VisitorAppointmentDO>lambdaQuery()
                .between(VisitorAppointmentDO::getPassivityTime, DateUtil.beginOfDay(now), DateUtil.endOfDay(now))
                .eq(VisitorAppointmentDO::getState, VisitorAppointmentStateEnum.SUCCEED.getCode()))));

        vo.setNoVisitTotal(Math.toIntExact(visitorAppointmentMapper.selectCount(Wrappers.<VisitorAppointmentDO>lambdaQuery()
                .between(VisitorAppointmentDO::getPassivityTime, DateUtil.beginOfDay(now), DateUtil.endOfDay(now))
                .eq(VisitorAppointmentDO::getState, VisitorAppointmentStateEnum.NOT_VISITED.getCode()))));
        return vo;
    }

}