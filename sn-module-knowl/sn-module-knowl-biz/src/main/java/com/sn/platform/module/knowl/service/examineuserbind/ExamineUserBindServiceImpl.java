package com.sn.platform.module.knowl.service.examineuserbind;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.dto.ExamineUserBindCreateReqDTO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.*;
import com.sn.platform.module.knowl.convert.examineuserbind.ExamineUserBindConvert;
import com.sn.platform.module.knowl.convert.trainpapers.TrainPapersConvert;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import com.sn.platform.module.knowl.dal.mysql.examineinfo.ExamineInfoMapper;
import com.sn.platform.module.knowl.dal.mysql.examineuserbind.ExamineUserBindMapper;
import com.sn.platform.module.knowl.dal.mysql.trainpapers.TrainPapersMapper;
import com.sn.platform.module.knowl.enums.examineinfo.PapersStateEnum;
import com.sn.platform.module.knowl.event.examineinfo.ExamineInfoEvent;
import com.sn.platform.module.knowl.service.examineinfo.ExamineInfoService;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dept.dto.PostRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.*;

/**
 * 考试用户绑定 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
@Slf4j
public class ExamineUserBindServiceImpl implements ExamineUserBindService {

    private final ExamineUserBindMapper examineUserBindMapper;
    private final TrainPapersMapper trainPapersMapper;
    private final AdminUserApi adminUserApi;
    private final DeptApi deptApi;
    private final ExamineInfoService examineInfoService;
    private final ApplicationEventPublisher eventPublisher;
    private final ExamineInfoMapper examineInfoMapper;
    private final PostApi postApi;

    public ExamineUserBindServiceImpl(ExamineUserBindMapper examineUserBindMapper, TrainPapersMapper trainPapersMapper,
                                      AdminUserApi adminUserApi, DeptApi deptApi,
                                      @Lazy ExamineInfoService examineInfoService, ApplicationEventPublisher eventPublisher,
                                      ExamineInfoMapper examineInfoMapper, PostApi postApi){
        this.examineUserBindMapper = examineUserBindMapper;
        this.trainPapersMapper = trainPapersMapper;
        this.adminUserApi = adminUserApi;
        this.deptApi = deptApi;
        this.examineInfoService= examineInfoService;
        this.eventPublisher = eventPublisher;
        this.examineInfoMapper = examineInfoMapper;
        this.postApi = postApi;
    }

    @Override
    public void batchPapersState() {
        //将未开始的更新成进行中
        List<ExamineUserBindDO> notStart = examineUserBindMapper.selectJoinList(ExamineUserBindDO.class,
                new MPJLambdaWrapper<ExamineUserBindDO>()
                        .selectAll(ExamineUserBindDO.class)
                        .eq(ExamineUserBindDO::getExamineState, PapersStateEnum.WAIT_START.getValue())
                        .leftJoin(ExamineInfoDO.class, ExamineInfoDO::getId, ExamineUserBindDO::getExamineInfoId)
                        .le(ExamineInfoDO::getEndTime, LocalDateTime.now()));
        if(null != notStart && notStart.size() > 0){
            notStart.forEach(i -> i.setExamineState(PapersStateEnum.NOT_PAPERS.getValue()));
            examineUserBindMapper.updateBatch(notStart);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchBindExamineUser(ExamineUserBindCreateReqDTO createReqDTO) {
        //查询试卷试题，将试题拷贝一份
        TrainPapersDO trainPapersDO = trainPapersMapper.selectById(createReqDTO.getPapersId());
        if(ObjectUtil.isEmpty(trainPapersDO)){
            throw exception(TRAIN_PAPERS_NOT_EXISTS);
        }

        List<ExamineUserBindDO> bindDOS = new ArrayList<>();
        if(null != createReqDTO.getUserIds()){
            for(Long userId: createReqDTO.getUserIds()){
                //获取用户信息
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(userId);
                user.checkError();

                ExamineUserBindDO userBindDO = ExamineUserBindDO.builder()
                        .userId(userId)
                        .userName(user.getData().getNickname())
                        .examineInfoId(createReqDTO.getExamineInfoId())
                        .papersId(createReqDTO.getPapersId())
                        .papersContent(trainPapersDO.getContent())
                        .build();
                bindDOS.add(userBindDO);
            }
        }
        //先删除用户考试绑定关系
        examineUserBindMapper.delete(new LambdaQueryWrapper<ExamineUserBindDO>()
                .eq(ExamineUserBindDO::getExamineInfoId, createReqDTO.getExamineInfoId()));

        if(ArrayUtil.isNotEmpty(bindDOS)){
            examineUserBindMapper.insertBatch(bindDOS);

            //推送到事件中心
            bindDOS.forEach(this::publishToEvent);
        }
    }

    @Override
    public Long createExamineUserBind(ExamineUserBindCreateReqVO createReqVO) {
        ExamineUserBindDO examineUserBind = examineUserBindMapper.selectOne(Wrappers.<ExamineUserBindDO>lambdaQuery()
                .eq(ExamineUserBindDO::getUserId, createReqVO.getUserId())
                .eq(ExamineUserBindDO::getExamineInfoId, createReqVO.getExamineInfoId()));
        if(null != examineUserBind){
            return examineUserBind.getId();
        }
        // 插入
        examineUserBind = ExamineUserBindConvert.INSTANCE.convert(createReqVO);
        examineUserBindMapper.insert(examineUserBind);
        // 返回
        return examineUserBind.getId();
    }

    @Override
    public void updateExamineUserBind(ExamineUserBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateExamineUserBindExists(updateReqVO.getId());
        // 更新
        ExamineUserBindDO updateObj = ExamineUserBindConvert.INSTANCE.convert(updateReqVO);
        examineUserBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteExamineUserBind(Long id) {
        // 校验存在
        validateExamineUserBindExists(id);
        // 删除
        examineUserBindMapper.deleteById(id);
    }

    private void validateExamineUserBindExists(Long id) {
        if (examineUserBindMapper.selectById(id) == null) {
            throw exception(EXAMINE_USER_BIND_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchExamineUserBind(Set<Long> ids) {
        // 校验存在
        validateExamineUserBindExists(ids);
        // 删除
        examineUserBindMapper.deleteBatchIds(ids);
    }

    private void validateExamineUserBindExists(Set<Long> ids) {
        Set<Long> idResult = examineUserBindMapper
            .selectList(ExamineUserBindDO::getId, ids)
            .stream()
            .map(ExamineUserBindDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            EXAMINE_USER_BIND_NOT_EXISTS.getCode(),
            EXAMINE_USER_BIND_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public ExamineUserBindRespVO getExamineUserBind(Long id) {
        ExamineUserBindDO userBindDO = examineUserBindMapper.selectById(id);
        ExamineUserBindRespVO result = ExamineUserBindConvert.INSTANCE.convert(userBindDO);
        if(ObjectUtil.isNotEmpty(result.getExamineInfoId())){
            ExamineInfoDO examineInfo = examineInfoService.getExamineInfo(result.getExamineInfoId());
            if(ObjectUtil.isNotEmpty(examineInfo)){
                result.setExamineInfoName(examineInfo.getName());
                result.setExamineInfoType(examineInfo.getType());
                result.setDeptId(examineInfo.getDeptId());
                result.setDeptName(examineInfo.getDeptName());
                result.setExamineStartTime(examineInfo.getStartTime());
                result.setExamineEndTime(examineInfo.getEndTime());
                result.setTimeLimit(examineInfo.getTimeLimit());
                result.setPapersInfo(TrainPapersConvert.INSTANCE.convert(trainPapersMapper.selectById(examineInfo.getPapersId())));
            }
        }
        return result;
    }

    @Override
    public List<ExamineUserBindRespVO> getExamineById(Long id) {
        List<ExamineUserBindDO> list = examineUserBindMapper.selectList(new LambdaQueryWrapper<ExamineUserBindDO>()
                .eq(ExamineUserBindDO::getExamineInfoId, id));
        List<ExamineUserBindRespVO> result = ExamineUserBindConvert.INSTANCE.convertList(list);
        for(ExamineUserBindRespVO vo: result){
            try{
                AdminUserRespDTO user = adminUserApi.getUser(vo.getUserId()).getCheckedData();
                DeptRespDTO dept = deptApi.getDept(user.getDeptId()).getCheckedData();
                vo.setUserDeptName(dept.getName());
                vo.setUserMobile(user.getMobile());
            }catch (Exception e){
                log.warn("安全知识库-远程调用获取用户信息和用户部门信息失败,用户Id:{}", vo.getUserId());
            }
        }
        return result;
    }

    @Override
    public List<ExamineUserBindDO> getExamineUserBindList(Collection<Long> ids) {
        return examineUserBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ExamineUserBindRespVO> getExamineUserBindPage(ExamineUserBindPageReqVO pageReqVO) {
        Page<ExamineUserBindRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<ExamineUserBindRespVO> iPage = examineUserBindMapper.selectPage(page, pageReqVO);
        for(ExamineUserBindRespVO i: iPage.getRecords()){
            i.setUserNumber(examineUserBindMapper.selectCount("examine_info_id", i.getExamineInfoId()));
        }
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<ExamineUserBindDO> getExamineUserBindList(ExamineUserBindExportReqVO exportReqVO) {
        return examineUserBindMapper.selectList(exportReqVO);
    }

    @Override
    public ExamineInfoCountVO getExamineInfoCount(Long userId) {
        ExamineInfoCountVO vo = new ExamineInfoCountVO();
        //所有考试数
        Long examineTotal = examineUserBindMapper.getExamineInfoCount(userId, null, null);
        //本年考试数
        String dateTime1 = DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String dateTime2 = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        BigDecimal theYearTotal = new BigDecimal(examineUserBindMapper.getExamineInfoCount(userId, dateTime1, dateTime2));
        //去年考试数
        String dateTime3 = DateUtil.beginOfYear(DateUtil.offsetMonth(new Date(), -12)).toString("yyyy-MM-dd HH:mm:ss");
        String dateTime4 = DateUtil.endOfYear(DateUtil.offsetMonth(new Date(), -12)).toString("yyyy-MM-dd HH:mm:ss");
        BigDecimal lastYearTotal = new BigDecimal(examineUserBindMapper.getExamineInfoCount(userId, dateTime3, dateTime4));

        vo.setExamineTotal(examineTotal);
        vo.setYearTotal(theYearTotal.longValue());
        vo.setYearYoy(lastYearTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : (theYearTotal.subtract(lastYearTotal)).divide(lastYearTotal, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));

        return vo;
    }

    @Override
    public ExamineTypeCountVO getExamineTypeCount(Long userId, Integer countType) {
        ExamineTypeCountVO vo;
        if(countType.equals(1)){
            //本年
            String dateTime = DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            String dateTime1 = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            vo = examineUserBindMapper.getExamineTypeCount(userId, dateTime, dateTime1);
        }else {
            //累计
            vo = examineUserBindMapper.getExamineTypeCount(userId, null, null);
        }
        return vo;
    }

    @Override
    public ExaminePassRateCountVO getPassRateCount(Long userId, Integer countType) {
        ExaminePassRateCountVO vo;
        if(countType.equals(1)){
            //本年
            String dateTime = DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            String dateTime1 = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            vo = examineUserBindMapper.getPassRateCount(userId, dateTime, dateTime1);
        }else {
            //累计
            vo = examineUserBindMapper.getPassRateCount(userId, null, null);
        }
        //计算百分比
        BigDecimal total = new BigDecimal(vo.getTotal());
        BigDecimal passNumber = new BigDecimal(vo.getPassNumber());
        BigDecimal failureNumber = new BigDecimal(vo.getFailureNumber());
        vo.setPassPercent(total.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : passNumber.divide(total, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)));
        vo.setFailurePercent(total.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : failureNumber.divide(total, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)));
        return vo;
    }

    @Override
    public Boolean pushToFerry(Long id, Long userId) {
        return true;
    }

    /**
     * 事件推送方法
     * 对于考核而言。只需要在创建和提交的时候通知到事件中心即可
     * @param data 数据(VO/DO/DTO)
     */
    private void publishToEvent(Object data) {
        // 推送事件
        ExamineInfoEvent event = ExamineInfoEvent.of(data);
        BeanUtil.copyProperties(data, event);
        event.setState(1);
        eventPublisher.publishEvent(event);
    }

    @Override
    public ExamineUserBindResultVO getUserExamineResult(Long examineUserBindId) {
        ExamineUserBindResultVO vo = new ExamineUserBindResultVO();
        ExamineUserBindDO examineUserBindInfo = examineUserBindMapper.selectOne(Wrappers
                .<ExamineUserBindDO>lambdaQuery().eq(ExamineUserBindDO::getId, examineUserBindId)
                .eq(ExamineUserBindDO::getExamineState, PapersStateEnum.OVER_PAPERS.getValue()));
        Assert.notNull(examineUserBindInfo, () -> {throw exception(EXAMINE_USER_BIND_NOT_EXISTS_OR_NOT_EXAMINE);});

        // 获取用户题目信息
        ExamineQuestionConvertVO questionInfo = JSONUtil.toBean(JSONUtil
                .toJsonStr(examineUserBindInfo.getPapersContent()), ExamineQuestionConvertVO.class);
        // 获取考核计划
        ExamineInfoDO examineInfo = examineInfoMapper.selectById(examineUserBindInfo.getExamineInfoId());
        // 获取试卷信息
        TrainPapersDO trainPapersInfo = trainPapersMapper.selectById(examineUserBindInfo.getPapersId());

        vo.setExamineInfoName(examineInfo.getName());
        vo.setTimeLimit(examineInfo.getTimeLimit() == null ? 0 : examineInfo.getTimeLimit());
        vo.setScoreTotal(trainPapersInfo.getTotal());
        vo.setPassTotal(trainPapersInfo.getPassTotal());
        vo.setResultScore(examineUserBindInfo.getResultNum());

        // 获取人员岗位信息、单位信息、用户信息
        AdminUserRespDTO userInfo = adminUserApi.getUser(examineUserBindInfo.getUserId()).getCheckedData();
        if(null != userInfo){
            vo.setUserName(userInfo.getNickname());
            // 不是外部员工都用重工的企业名称
            vo.setUnitName(StrUtil.isNotEmpty(userInfo.getOpenId()) ? userInfo.getUnitName() : "广西文船重工有限公司");
            if(userInfo.getPostIds() != null && userInfo.getPostIds().size() > 0){
                List<PostRespDTO> postList = postApi.getPostList(userInfo.getPostIds()).getCheckedData();
                vo.setUserPost(ArrayUtil.join(postList.stream().map(PostRespDTO::getName).toArray(), ","));
            }
        }
        // 设置单选题
        List<ExamineUserBindResultVO.QuestionInfo> radioList = new ArrayList<>();
        vo.setRadioScoreOne(questionInfo.getRedioScores());
        vo.setRadioScoreTotal(null == questionInfo.getRedio() ? 0 : questionInfo.getRedioScores() * questionInfo.getRedio().size());
        if(questionInfo.getRedio() != null && questionInfo.getRedio().size() > 0){
            for(ExamineQuestionConvertVO.QuestionInfo radio: questionInfo.getRedio()){
                ExamineUserBindResultVO.QuestionInfo info = new ExamineUserBindResultVO.QuestionInfo();
                info.setSelectedAnswer(radio.getSelectAnswer());
                info.setCorrectAnswer(radio.getCorrectAnswer());
                info.setQuestionName(radio.getName());
                // 填充选项
                StringBuilder options = new StringBuilder();
                for(Map.Entry<String, Object> content: radio.getContent().entrySet()){
                    options.append(content.getKey()).append(".").append(content.getValue()).append("    ");
                }
                info.setOptions(options.toString());
                radioList.add(info);
            }
        }
        vo.setRadioList(radioList);

        // 设置多选题
        List<ExamineUserBindResultVO.QuestionInfo> checkBoxList = new ArrayList<>();
        vo.setCheckBoxScoreOne(questionInfo.getBoxScores());
        vo.setCheckBoxScoreTotal(null == questionInfo.getCheckbox() ? 0 : questionInfo.getBoxScores() * questionInfo.getCheckbox().size());
        if(questionInfo.getCheckbox() != null && questionInfo.getCheckbox().size() > 0){
            for(ExamineQuestionConvertVO.QuestionInfo checkbox: questionInfo.getCheckbox()){
                ExamineUserBindResultVO.QuestionInfo info = new ExamineUserBindResultVO.QuestionInfo();
                info.setSelectedAnswer(checkbox.getSelectAnswer());
                info.setCorrectAnswer(checkbox.getCorrectAnswer());
                info.setQuestionName(checkbox.getName());
                // 填充选项
                StringBuilder options = new StringBuilder();
                for(Map.Entry<String, Object> content: checkbox.getContent().entrySet()){
                    options.append(content.getKey()).append(".").append(content.getValue()).append("    ");
                }
                info.setOptions(options.toString());
                checkBoxList.add(info);
            }
        }
        vo.setCheckBoxList(checkBoxList);

        // 判断题
        List<ExamineUserBindResultVO.QuestionInfo> estimateList = new ArrayList<>();
        vo.setEstimateScoreOne(questionInfo.getEstimateScores());
        vo.setEstimateScoreTotal(null == questionInfo.getEstimateScores() ? 0 : questionInfo.getEstimateScores() * questionInfo.getEstimate().size());
        if(questionInfo.getEstimate() != null && questionInfo.getEstimate().size() > 0){
            for(ExamineQuestionConvertVO.QuestionInfo estimate: questionInfo.getEstimate()){
                ExamineUserBindResultVO.QuestionInfo info = new ExamineUserBindResultVO.QuestionInfo();
                info.setSelectedAnswer(estimate.getSelectAnswer());
                info.setCorrectAnswer(estimate.getCorrectAnswer());
                info.setQuestionName(estimate.getName());
                // 填充选项
                StringBuilder options = new StringBuilder();
                for(Map.Entry<String, Object> content: estimate.getContent().entrySet()){
                    options.append(content.getKey()).append(".").append(content.getValue()).append("    ");
                }
                info.setOptions(options.toString());
                estimateList.add(info);
            }
        }
        vo.setEstimateList(estimateList);
        return vo;
    }
}
