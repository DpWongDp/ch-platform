package com.sn.platform.module.knowl.service.examineinfo;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.*;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.dto.ExamineUserBindCreateReqDTO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoCountVO;
import com.sn.platform.module.knowl.convert.examineinfo.ExamineInfoConvert;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import com.sn.platform.module.knowl.dal.mysql.examineinfo.ExamineInfoMapper;
import com.sn.platform.module.knowl.dal.mysql.examineuserbind.ExamineUserBindMapper;
import com.sn.platform.module.knowl.enums.examineinfo.ExamineStateEnum;
import com.sn.platform.module.knowl.enums.traininfo.PublishStateEnum;
import com.sn.platform.module.knowl.service.examineuserbind.ExamineUserBindService;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToBatchUserReqDTO;
import com.sn.platform.module.system.enums.notify.NotifyRiskTemplateCodeEnum;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.groovy.util.Maps;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.EXAMINE_INFO_NOT_EXISTS;

/**
 * 培训考试计划 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ExamineInfoServiceImpl implements ExamineInfoService {

    @Resource
    private ExamineInfoMapper examineInfoMapper;
    @Resource
    private ExamineUserBindService examineUserBindService;
    @Resource
    private ExamineUserBindMapper examineUserBindMapper;
    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;

    @Override
    public void batchExamineState() {
        //将未开始的更新成进行中
        List<ExamineInfoDO> notStart = examineInfoMapper.selectList(new LambdaQueryWrapper<ExamineInfoDO>()
                .eq(ExamineInfoDO::getExamineState, ExamineStateEnum.NOT_START.getValue())
                .le(ExamineInfoDO::getStartTime, LocalDateTime.now()));
        if(null != notStart && notStart.size() > 0){
            notStart.forEach(i -> i.setExamineState(ExamineStateEnum.START.getValue()));
            examineInfoMapper.updateBatch(notStart);
        }


        //将进行中的更新成已结束
        List<ExamineInfoDO> start = examineInfoMapper.selectList(new LambdaQueryWrapper<ExamineInfoDO>()
                .eq(ExamineInfoDO::getExamineState, ExamineStateEnum.START.getValue())
                .le(ExamineInfoDO::getEndTime, LocalDateTime.now()));
        if(null != start && start.size() > 0){
            start.forEach(i -> i.setExamineState(ExamineStateEnum.END.getValue()));
            examineInfoMapper.updateBatch(start);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createExamineInfo(ExamineInfoCreateReqVO createReqVO) {
        // 插入
        ExamineInfoDO examineInfo = ExamineInfoConvert.INSTANCE.convert(createReqVO);
        if(examineInfo.getId() == null){
            examineInfoMapper.insert(examineInfo);
        }else {
            examineInfoMapper.updateById(examineInfo);
        }

        // 用户绑定试卷以及题库生成
        ExamineUserBindCreateReqDTO bindCreateReqDTO = new ExamineUserBindCreateReqDTO();
        bindCreateReqDTO.setExamineInfoId(examineInfo.getId());
        bindCreateReqDTO.setPapersId(examineInfo.getPapersId());
        bindCreateReqDTO.setUserIds(createReqVO.getUserIds());
        examineUserBindService.batchBindExamineUser(bindCreateReqDTO);

        if(PublishStateEnum.PUBLISH.ordinal() == examineInfo.getPublishState()){
            // 已发布 则发送站内消息通知考核人员
            this.sendSingleMessageToExamineUser(examineInfo, createReqVO.getUserIds());
        }
        // 返回
        return examineInfo.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    void sendSingleMessageToExamineUser(ExamineInfoDO examineInfo, List<Long> userIds){
        if(null == userIds || null == examineInfo || userIds.size() <= 0){
            return;
        }

        NotifySendSingleToBatchUserReqDTO dto = new NotifySendSingleToBatchUserReqDTO();
        dto.setUserIds(userIds);
        dto.setTemplateCode(NotifyRiskTemplateCodeEnum.template_examine_info.getId());
        dto.setTemplateParams(Maps.of("time", LocalDateTimeUtil.formatNormal(examineInfo.getStartTime())));
        notifyMessageSendApi.sendSingleMessageToBatchAdmin(dto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateExamineInfo(ExamineInfoUpdateReqVO updateReqVO) {
        // 校验存在
        validateExamineInfoExists(updateReqVO.getId());
        // 更新
        ExamineInfoDO updateObj = ExamineInfoConvert.INSTANCE.convert(updateReqVO);
        examineInfoMapper.updateById(updateObj);

        // 用户绑定试卷以及题库生成
        ExamineUserBindCreateReqDTO bindCreateReqDTO = new ExamineUserBindCreateReqDTO();
        bindCreateReqDTO.setExamineInfoId(updateObj.getId());
        bindCreateReqDTO.setPapersId(updateObj.getPapersId());
        bindCreateReqDTO.setUserIds(updateReqVO.getUserIds());
        examineUserBindService.batchBindExamineUser(bindCreateReqDTO);

        if(PublishStateEnum.PUBLISH.ordinal() == updateObj.getPublishState()){
            // 已发布 则发送站内消息通知考核人员
            this.sendSingleMessageToExamineUser(updateObj, updateReqVO.getUserIds());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteExamineInfo(Long id) {
        ExamineInfoDO examineInfoDO = examineInfoMapper.selectById(id);
        // 校验存在
        if (examineInfoDO == null) {
            throw exception(EXAMINE_INFO_NOT_EXISTS);
        }
        //先删除用户考试绑定关系
        examineUserBindMapper.delete(new LambdaQueryWrapper<ExamineUserBindDO>()
                .eq(ExamineUserBindDO::getExamineInfoId, id));

        // 删除
        examineInfoMapper.deleteById(id);
    }

    private void validateExamineInfoExists(Long id) {
        if (examineInfoMapper.selectById(id) == null) {
            throw exception(EXAMINE_INFO_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchExamineInfo(Set<Long> ids) {
        // 校验存在
        validateExamineInfoExists(ids);
        // 删除
        examineInfoMapper.deleteBatchIds(ids);
    }

    private void validateExamineInfoExists(Set<Long> ids) {
        Set<Long> idResult = examineInfoMapper
            .selectList(ExamineInfoDO::getId, ids)
            .stream()
            .map(ExamineInfoDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            EXAMINE_INFO_NOT_EXISTS.getCode(),
            EXAMINE_INFO_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public ExamineInfoDO getExamineInfo(Long id) {
        return examineInfoMapper.selectById(id);
    }

    @Override
    public List<ExamineInfoDO> getExamineInfoList(Collection<Long> ids) {
        return examineInfoMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ExamineInfoRespVO> getExamineInfoPage(ExamineInfoPageReqVO pageReqVO) {
        PageResult<ExamineInfoDO> pageResult = examineInfoMapper.selectPage(pageReqVO);
        PageResult<ExamineInfoRespVO> infoPage = ExamineInfoConvert.INSTANCE.convertPage(pageResult);
        for(ExamineInfoRespVO vo: infoPage.getList()){
            vo.setUserNumber(examineUserBindMapper.selectCount("examine_info_id", vo.getId()));
            //获取平均分情况
            ExamineInfoRespVO avgCount = examineUserBindMapper.getAvgCount(vo.getId());
            vo.setAvgNumber(avgCount.getAvgNumber());
            vo.setQualifiedTotal(avgCount.getQualifiedTotal());
            vo.setRealityTotal(avgCount.getRealityTotal());
        }
        return infoPage;
    }

    @Override
    public TrainInfoCountVO getExamineInfoCount(ExamineInfoPageReqVO pageVO) {
        return examineInfoMapper.getExamineInfoCount(pageVO);
    }

    @Override
    public List<ExamineInfoDO> getExamineInfoList(ExamineInfoExportReqVO exportReqVO) {
        return examineInfoMapper.selectList(exportReqVO);
    }

    @Override
    public void syncExamineToFerry() {
    }

    @Override
    public void syncFerryToExamine() {
    }

    @Override
    public void syncExamineUser() {
    }
}
