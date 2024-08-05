package com.sn.platform.module.knowl.service.traininfo;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.ExamineUserBindCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.*;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.dto.TrainUserBindCreateReqDTO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindCreateReqVO;
import com.sn.platform.module.knowl.convert.examineinfo.ExamineInfoConvert;
import com.sn.platform.module.knowl.convert.traininfo.TrainInfoConvert;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import com.sn.platform.module.knowl.dal.dataobject.traininfo.TrainInfoDO;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import com.sn.platform.module.knowl.dal.dataobject.trainuserbind.TrainUserBindDO;
import com.sn.platform.module.knowl.dal.mysql.examineinfo.ExamineInfoMapper;
import com.sn.platform.module.knowl.dal.mysql.examineuserbind.ExamineUserBindMapper;
import com.sn.platform.module.knowl.dal.mysql.traininfo.TrainInfoMapper;
import com.sn.platform.module.knowl.dal.mysql.trainuserbind.TrainUserBindMapper;
import com.sn.platform.module.knowl.enums.examineinfo.ExamineStateEnum;
import com.sn.platform.module.knowl.enums.examineinfo.TrainStateEnum;
import com.sn.platform.module.knowl.enums.traininfo.ExamineEnum;
import com.sn.platform.module.knowl.enums.traininfo.PublishStateEnum;
import com.sn.platform.module.knowl.service.examineinfo.ExamineInfoService;
import com.sn.platform.module.knowl.service.examineuserbind.ExamineUserBindService;
import com.sn.platform.module.knowl.service.trainpapers.TrainPapersService;
import com.sn.platform.module.knowl.service.trainuserbind.TrainUserBindService;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToBatchUserReqDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import com.sn.platform.module.system.enums.notify.NotifyRiskTemplateCodeEnum;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.groovy.util.Maps;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.TRAIN_INFO_NOT_EXISTS;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.TRAIN_USER_BIND_NOT_EXISTS;

/**
 * 培训计划 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TrainInfoServiceImpl implements TrainInfoService {

    @Resource
    private TrainInfoMapper trainInfoMapper;
    @Resource
    private ExamineInfoService examineInfoService;
    @Resource
    private ExamineInfoMapper examineInfoMapper;
    @Resource
    private ExamineUserBindService examineUserBindService;
    @Resource
    private ExamineUserBindMapper examineUserBindMapper;
    @Resource
    private TrainUserBindService trainUserBindService;
    @Resource
    private TrainUserBindMapper trainUserBindMapper;
    @Resource
    private TrainPapersService trainPapersService;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createTrainInfo(TrainInfoCreateReqVO createReqVO) {
        //新增考核计划信息
        if(ExamineEnum.YES.getValue().equals(createReqVO.getExamine())){
            ExamineInfoCreateReqVO reqVO = TrainInfoConvert.INSTANCE.trainToExamine(createReqVO);
            reqVO.setName(createReqVO.getPapersName());
            reqVO.setType(createReqVO.getPapersType());
            reqVO.setEmployee(createReqVO.getEmployee());
            reqVO.setTimeLimit(createReqVO.getTimeLimit());
            reqVO.setStartTime(createReqVO.getPapersStartTime());
            reqVO.setEndTime(createReqVO.getPapersEndTime());
            Long examineInfo = examineInfoService.createExamineInfo(reqVO);
            createReqVO.setExamineInfoId(examineInfo);
        }

        // 插入
        TrainInfoDO trainInfo = TrainInfoConvert.INSTANCE.convert(createReqVO);
        trainInfoMapper.insert(trainInfo);

        //绑定用户培训信息
        TrainUserBindCreateReqDTO reqDTO = new TrainUserBindCreateReqDTO();
        reqDTO.setUserIds(createReqVO.getUserIds());
        reqDTO.setTrainInfoId(trainInfo.getId());
        trainUserBindService.batchBindExamineUser(reqDTO);

        if(PublishStateEnum.PUBLISH.ordinal() == trainInfo.getPublishState()){
            // 已发布 发送站内信给相关培训人员
            this.sendSingleMessageToTrainUser(trainInfo, createReqVO.getUserIds());
        }

        // 返回
        return trainInfo.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    void sendSingleMessageToTrainUser(TrainInfoDO trainInfo, List<Long> userIds){
        if(null == userIds || null == trainInfo || userIds.size() <= 0){
            return;
        }

        NotifySendSingleToBatchUserReqDTO dto = new NotifySendSingleToBatchUserReqDTO();
        dto.setUserIds(userIds);
        dto.setTemplateCode(NotifyRiskTemplateCodeEnum.template_train_info.getId());
        dto.setTemplateParams(Maps.of("time", LocalDateTimeUtil.formatNormal(trainInfo.getStartTime())));
        notifyMessageSendApi.sendSingleMessageToBatchAdmin(dto);
    }

    @Override
    public void updateTrainInfo(TrainInfoUpdateReqVO updateReqVO) {
        //更新考核计划信息
        if(ExamineEnum.YES.getValue().equals(updateReqVO.getExamine())){
            ExamineInfoCreateReqVO reqVO = TrainInfoConvert.INSTANCE.trainToExamine(updateReqVO);
            reqVO.setId(updateReqVO.getExamineInfoId());
            reqVO.setName(updateReqVO.getPapersName());
            reqVO.setType(updateReqVO.getPapersType());
            reqVO.setEmployee(updateReqVO.getEmployee());
            reqVO.setTimeLimit(updateReqVO.getTimeLimit());
            reqVO.setStartTime(updateReqVO.getPapersStartTime());
            reqVO.setEndTime(updateReqVO.getPapersEndTime());
            Long examineInfo = examineInfoService.createExamineInfo(reqVO);
            updateReqVO.setExamineInfoId(examineInfo);
        }else if(ExamineEnum.NO.getValue().equals(updateReqVO.getExamine()) && ObjectUtil.isNotEmpty(updateReqVO.getExamineInfoId())){
            // 如果更新为不新增考试计划,则将原来的考试计划进行删除
            examineInfoService.deleteExamineInfo(updateReqVO.getExamineInfoId());
        }

        // 校验存在
        validateTrainInfoExists(updateReqVO.getId());
        // 更新
        TrainInfoDO updateObj = TrainInfoConvert.INSTANCE.convert(updateReqVO);
        trainInfoMapper.updateById(updateObj);

        //绑定用户培训信息
        TrainUserBindCreateReqDTO reqDTO = new TrainUserBindCreateReqDTO();
        reqDTO.setUserIds(updateReqVO.getUserIds());
        reqDTO.setTrainInfoId(updateObj.getId());
        trainUserBindService.batchBindExamineUser(reqDTO);

        if(PublishStateEnum.PUBLISH.ordinal() == updateObj.getPublishState()){
            // 已发布 发送站内信给相关培训人员
            this.sendSingleMessageToTrainUser(updateObj, updateReqVO.getUserIds());
        }
    }

    @Override
    public void deleteTrainInfo(Long id) {
        TrainInfoDO trainInfoDO = trainInfoMapper.selectById(id);
        // 校验存在
        if (trainInfoDO == null) {
            throw exception(TRAIN_INFO_NOT_EXISTS);
        }
        // 删除
        trainInfoMapper.deleteById(id);
        //删除绑定关系
        trainUserBindMapper.delete(new LambdaQueryWrapper<TrainUserBindDO>()
                .eq(TrainUserBindDO::getTrainInfoId, trainInfoDO.getId()));
    }

    private void validateTrainInfoExists(Long id) {
        if (trainInfoMapper.selectById(id) == null) {
            throw exception(TRAIN_INFO_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTrainInfo(Set<Long> ids) {
        // 校验存在
        validateTrainInfoExists(ids);
        // 删除
        trainInfoMapper.deleteBatchIds(ids);
    }

    private void validateTrainInfoExists(Set<Long> ids) {
        Set<Long> idResult = trainInfoMapper
            .selectList(TrainInfoDO::getId, ids)
            .stream()
            .map(TrainInfoDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TRAIN_INFO_NOT_EXISTS.getCode(),
            TRAIN_INFO_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TrainInfoRespVO getTrainInfo(Long id) {
        TrainInfoDO trainInfo = trainInfoMapper.selectById(id);
        TrainInfoRespVO convert = TrainInfoConvert.INSTANCE.convert(trainInfo);
        if(ObjectUtil.isNotEmpty(trainInfo.getExamineInfoId())){
            convert.setExamineInfo(ExamineInfoConvert.INSTANCE.convert(examineInfoService.getExamineInfo(trainInfo.getExamineInfoId())));
        }

        return convert;
    }

    @Override
    public List<TrainInfoDO> getTrainInfoList(Collection<Long> ids) {
        return trainInfoMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TrainInfoRespVO> getTrainInfoPage(TrainInfoPageReqVO pageReqVO) {
        PageResult<TrainInfoDO> infoPage = trainInfoMapper.selectPage(pageReqVO);
        PageResult<TrainInfoRespVO> infoVoPage = TrainInfoConvert.INSTANCE.convertPage(infoPage);
        for(TrainInfoRespVO vo: infoVoPage.getList()){
            vo.setUserNumber(trainUserBindMapper.selectCount("train_info_id", vo.getId()));
        }
        return infoVoPage;
    }

    @Override
    public TrainInfoCountVO getTrainInfoCount(TrainInfoPageReqVO pageVO) {
        return trainInfoMapper.getTrainInfoCount(pageVO);
    }

    @Override
    public List<TrainInfoExcelVO> getTrainInfoList(TrainInfoExportReqVO exportReqVO) {
        List<TrainInfoExcelVO> result = new ArrayList<>();
        // 培训信息
        TrainInfoDO trainInfo = trainInfoMapper.selectById(exportReqVO.getId());
        Assert.notNull(trainInfo, () -> {throw exception(TRAIN_INFO_NOT_EXISTS);});
        // 培训人员信息
        List<TrainUserBindDO> userList = trainUserBindMapper.selectList(Wrappers.<TrainUserBindDO>lambdaQuery()
                .eq(TrainUserBindDO::getTrainInfoId, exportReqVO.getId()));
        if(null == userList || userList.size() <= 0){
            throw exception(TRAIN_USER_BIND_NOT_EXISTS);
        }
        userList.forEach(item -> {
            TrainInfoExcelVO vo = new TrainInfoExcelVO();
            vo.setName(trainInfo.getName());
            vo.setType(trainInfo.getType());
            vo.setLevel(trainInfo.getLevel());
            vo.setDeptName(trainInfo.getDeptName());
            vo.setLearnTime(trainInfo.getLearnTime());
            vo.setIntroduce(trainInfo.getIntroduce());
            vo.setTrainForm(trainInfo.getTrainForm());
            vo.setTrainAddr(trainInfo.getTrainAddr());
            vo.setUserName(item.getUserName());
            vo.setFinished(null == item.getFinished() || 0 == item.getFinished() ? "未完成" : "已完成");
            result.add(vo);
        });
        return result;
    }

    @Override
    public void batchTrainState() {
        //将未开始的更新成进行中
        List<TrainInfoDO> notStart = trainInfoMapper.selectList(new LambdaQueryWrapper<TrainInfoDO>()
                .eq(TrainInfoDO::getTrainState, TrainStateEnum.NOT_START.getValue())
                .le(TrainInfoDO::getStartTime, LocalDateTime.now()));
        if(null != notStart && notStart.size() > 0){
            notStart.forEach(i -> i.setTrainState(TrainStateEnum.START.getValue()));
            trainInfoMapper.updateBatch(notStart);
        }


        //将进行中的更新成已结束
        List<TrainInfoDO> start = trainInfoMapper.selectList(new LambdaQueryWrapper<TrainInfoDO>()
                .eq(TrainInfoDO::getTrainState, TrainStateEnum.START.getValue())
                .le(TrainInfoDO::getEndTime, LocalDateTime.now()));
        if(null != start && start.size() > 0){
            start.forEach(i -> i.setTrainState(ExamineStateEnum.END.getValue()));
            trainInfoMapper.updateBatch(start);
        }
    }

    @Override
    public void syncTrainToFerry() {
    }

    @Override
    public void syncFerryToTrain() {
    }

    @Override
    public void syncTrainUser() {
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean issueExamineAndTrain(Long userId) {
        AdminUserRespDTO user = adminUserApi.getUser(userId).getCheckedData();
        if(!StringUtils.hasText(user.getOpenId())){
            //不是非员工直接通过
            return true;
        }
        // 下发培训计划(已发布，进行中，非员工)
        List<TrainInfoDO> trainInfoList = trainInfoMapper.selectList(new LambdaQueryWrapper<TrainInfoDO>().eq(TrainInfoDO::getPublishState, 1)
                .eq(TrainInfoDO::getTrainState, 1).eq(TrainInfoDO::getEmployee, 0));
        for(TrainInfoDO info: trainInfoList){
            Long count = trainUserBindMapper.selectCount(new LambdaQueryWrapper<TrainUserBindDO>()
                    .eq(TrainUserBindDO::getTrainInfoId, info.getId())
                    .eq(TrainUserBindDO::getUserId, userId));
            if(count.compareTo(0L) <= 0){
                TrainUserBindCreateReqVO vo = new TrainUserBindCreateReqVO();
                vo.setTrainInfoId(info.getId());
                vo.setUserId(user.getId());
                vo.setUserName(user.getNickname());
                vo.setTrainContent(info.getContent());
                trainUserBindService.createTrainUserBind(vo);
            }
        }

        // 下发考核计划(已发布，进行中，非员工)
        List<ExamineInfoDO> examineInfoList = examineInfoMapper.selectList(new LambdaQueryWrapper<ExamineInfoDO>().eq(ExamineInfoDO::getPublishState, 1)
                .eq(ExamineInfoDO::getExamineState, 1).eq(ExamineInfoDO::getEmployee, 0));
        for(ExamineInfoDO info: examineInfoList){
            Long count = examineUserBindMapper.selectCount(new LambdaQueryWrapper<ExamineUserBindDO>()
                    .eq(ExamineUserBindDO::getExamineInfoId, info.getId())
                    .eq(ExamineUserBindDO::getUserId, userId));
            if(count.compareTo(0L) <= 0){
                TrainPapersDO trainPapers = trainPapersService.getTrainPapers(info.getPapersId());
                if(null != trainPapers){
                    ExamineUserBindCreateReqVO vo = new ExamineUserBindCreateReqVO();
                    vo.setExamineInfoId(info.getId());
                    vo.setPapersId(info.getPapersId());
                    vo.setUserId(user.getId());
                    vo.setUserName(user.getNickname());
                    vo.setPapersContent(trainPapers.getContent());
                    examineUserBindService.createExamineUserBind(vo);
                }
            }
        }

        return true;
    }

}
