package com.sn.platform.module.visitor.service.appointment;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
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
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentHandleReqVO;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentPageReqVO;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.appointment.AppointmentDO;
import com.sn.platform.module.visitor.dal.mysql.appointment.AppointmentMapper;
import com.sn.platform.module.visitor.enums.appointment.AppointmentStateEnum;
import com.sn.platform.module.visitor.service.appointmentfollow.AppointmentFollowService;
import com.sn.platform.module.visitor.utils.IdGenerateUtil;
import com.sn.platform.module.visitor.utils.qrcode.QRCodeUtils;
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
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.visitor.enums.ErrorCodeConstants.APPOINTMENT_NOT_EXISTS;

/**
 * 访客预约 Service 实现类
 *
 * @author 系统管理员
 */
@Slf4j
@Service
@Validated
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, AppointmentDO> implements AppointmentService {

    private final AppointmentMapper appointmentMapper;
    private final BpmInstanceBizApi bpmInstanceBizApi;
    private final FileApi fileApi;
    private final AppointmentFollowService appointmentFollowService;
    private final BpmTaskApi bpmTaskApi;

    public AppointmentServiceImpl(AppointmentMapper appointmentMapper, BpmInstanceBizApi bpmInstanceBizApi, FileApi fileApi, AppointmentFollowService appointmentFollowService, BpmTaskApi bpmTaskApi){
        this.appointmentMapper = appointmentMapper;
        this.bpmInstanceBizApi = bpmInstanceBizApi;
        this.fileApi = fileApi;
        this.appointmentFollowService = appointmentFollowService;
        this.bpmTaskApi = bpmTaskApi;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAppointment(AppointmentSaveReqVO createReqVO) {
        // 插入
        AppointmentDO appointment = BeanUtils.toBean(createReqVO, AppointmentDO.class);
        appointment.setId(UUID.randomUUID().toString());
        appointment.setState(AppointmentStateEnum.WAITING_AUDIT.getCode());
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
        appointmentMapper.insert(appointment);

        // 生成随访人员记录
        if(CollectionUtil.isNotEmpty(createReqVO.getFollows())){
            appointmentFollowService.batchCreateAppointmentFollow(createReqVO.getFollows(), appointment.getId());
        }

        // 生成工作流
        String instanceId = bpmInstanceBizApi.createProcessInstance(
                        new BpmProcessInstanceCreateReqDTO()
                                .setProcessDefinitionKey(ProcessKeyEnum.VISITOR_APPOINTMENT_FLOW.getKey())
                                .setBusinessKey(String.valueOf(appointment.getId())))
                .getCheckedData();
        appointment.setInstanceId(instanceId);
        appointmentMapper.updateById(appointment);
        // 返回
        return appointment.getId();
    }

    @Override
    public void updateAppointment(AppointmentSaveReqVO updateReqVO) {
        // 校验存在
        validateAppointmentExists(updateReqVO.getId());
        // 更新
        AppointmentDO updateObj = BeanUtils.toBean(updateReqVO, AppointmentDO.class);
        if(CollectionUtil.isNotEmpty(updateReqVO.getFollows())){
            updateObj.setFollowQuality(updateReqVO.getFollows().size());
            appointmentFollowService.batchCreateAppointmentFollow(updateReqVO.getFollows(), updateObj.getId());
        }
        appointmentMapper.updateById(updateObj);
    }

    @Override
    public Boolean approve(AppointmentHandleReqVO reqVO) {
        // 处理流程
        TaskRespResultDTO taskResult = bpmTaskApi.approveResult(reqVO).getCheckedData();
        // 更新业务状态
        AppointmentDO appointmentDO = appointmentMapper.selectById(reqVO.getBusinessId());
        AppointmentStateEnum appointmentState = AppointmentStateEnum.valueOf(appointmentDO.getState());

        AppointmentDO updateObj = new AppointmentDO().setId(reqVO.getBusinessId())
                .setState(taskResult.isSuccess() ? appointmentState.getApproveType().getCode() :
                        appointmentState.getRejectType().getCode());
        appointmentMapper.updateById(updateObj);
        return true;
    }

    @Override
    public void deleteAppointment(String id) {
        // 校验存在
        validateAppointmentExists(id);
        // 删除
        appointmentMapper.deleteById(id);
    }

    private void validateAppointmentExists(String id) {
        if (appointmentMapper.selectById(id) == null) {
            throw exception(APPOINTMENT_NOT_EXISTS);
        }
    }

    @Override
    public AppointmentDO getAppointment(String id) {
        return appointmentMapper.selectById(id);
    }

    @Override
    public PageResult<AppointmentDO> getAppointmentPage(AppointmentPageReqVO pageReqVO) {
        return appointmentMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AppointmentDO> getAllAppointmentList(AppointmentPageReqVO pageReqVO) {
        return appointmentMapper.selectAllList(pageReqVO);
    }

}