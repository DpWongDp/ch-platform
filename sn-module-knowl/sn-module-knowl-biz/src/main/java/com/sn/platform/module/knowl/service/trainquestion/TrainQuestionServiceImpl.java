package com.sn.platform.module.knowl.service.trainquestion;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.*;
import com.sn.platform.module.knowl.convert.trainquestion.TrainQuestionConvert;
import com.sn.platform.module.knowl.dal.dataobject.trainquestion.TrainQuestionDO;
import com.sn.platform.module.knowl.dal.mysql.trainquestion.TrainQuestionMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.tika.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.*;

/**
 * 培训题库 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TrainQuestionServiceImpl implements TrainQuestionService {

    @Resource
    private TrainQuestionMapper trainQuestionMapper;

    @Override
    public List<TrainQuestionRespVO> randomQuestion(Integer type, Integer number) {
        //获取所有当前类型的题目
        List<TrainQuestionDO> list = trainQuestionMapper.selectList(new LambdaQueryWrapper<TrainQuestionDO>()
                .eq(TrainQuestionDO::getType, type));
        //随机排序
        Collections.shuffle(list);
        //抽取数目
        List<TrainQuestionDO> questionDOList = list.subList(0, Math.min(number, list.size()));

        return TrainQuestionConvert.INSTANCE.convertList(questionDOList);
    }

    @Override
    public Long createTrainQuestion(TrainQuestionCreateReqVO createReqVO) {
        // 插入
        TrainQuestionDO trainQuestion = TrainQuestionConvert.INSTANCE.convert(createReqVO);
        trainQuestionMapper.insert(trainQuestion);
        // 返回
        return trainQuestion.getId();
    }

    @Override
    public void updateTrainQuestion(TrainQuestionUpdateReqVO updateReqVO) {
        // 校验存在
        validateTrainQuestionExists(updateReqVO.getId());
        // 更新
        TrainQuestionDO updateObj = TrainQuestionConvert.INSTANCE.convert(updateReqVO);
        trainQuestionMapper.updateById(updateObj);
    }

    @Override
    public void deleteTrainQuestion(Long id) {
        // 校验存在
        validateTrainQuestionExists(id);
        // 删除
        trainQuestionMapper.deleteById(id);
    }

    private void validateTrainQuestionExists(Long id) {
        if (trainQuestionMapper.selectById(id) == null) {
            throw exception(TRAIN_QUESTION_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTrainQuestion(Set<Long> ids) {
        // 校验存在
        validateTrainQuestionExists(ids);
        // 删除
        trainQuestionMapper.deleteBatchIds(ids);
    }

    private void validateTrainQuestionExists(Set<Long> ids) {
        Set<Long> idResult = trainQuestionMapper
            .selectList(TrainQuestionDO::getId, ids)
            .stream()
            .map(TrainQuestionDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TRAIN_QUESTION_NOT_EXISTS.getCode(),
            TRAIN_QUESTION_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TrainQuestionDO getTrainQuestion(Long id) {
        return trainQuestionMapper.selectById(id);
    }

    @Override
    public List<TrainQuestionDO> getTrainQuestionList(Collection<Long> ids) {
        return trainQuestionMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TrainQuestionDO> getTrainQuestionPage(TrainQuestionPageReqVO pageReqVO) {
        return trainQuestionMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TrainQuestionDO> getTrainQuestionList(TrainQuestionExportReqVO exportReqVO) {
        return trainQuestionMapper.selectList(exportReqVO);
    }

    @Override
    public String importQuestionList(List<TrainQuestionImportExeclVO> questions) {
        if (CollUtil.isEmpty(questions)) {
            throw exception(TARIN_QUESTION_IMPORT_LIST_IS_EMPTY);
        }
        List<TrainQuestionDO> questionDOList = new ArrayList<>();
        for(TrainQuestionImportExeclVO question: questions){
            // 校验，判断是否有不符合的原因
            validateQuestionForCreateOrUpdate(question.getName(),
                    question.getType(),
                    question.getCorrectAnswer());

            //校验是否一个答案都没有
            if(StringUtils.isEmpty(question.getOptionA()) && StringUtils.isEmpty(question.getOptionB())
                    && StringUtils.isEmpty(question.getOptionC()) && StringUtils.isEmpty(question.getOptionD())
                    && StringUtils.isEmpty(question.getOptionE()) && StringUtils.isEmpty(question.getOptionF())){
                throw exception(TARIN_QUESTION_ANSWER_IS_EMPTY);
            }
            //构建题目内容
            Map<String, Object> contentJson = new HashMap<>(16);
            if(StrUtil.isNotEmpty(question.getOptionA())){
                contentJson.put("A", question.getOptionA());
            }
            if(StrUtil.isNotEmpty(question.getOptionB())){
                contentJson.put("B", question.getOptionB());
            }
            if(StrUtil.isNotEmpty(question.getOptionC())){
                contentJson.put("C", question.getOptionC());
            }
            if(StrUtil.isNotEmpty(question.getOptionD())){
                contentJson.put("D", question.getOptionD());
            }
            if(StrUtil.isNotEmpty(question.getOptionE())){
                contentJson.put("E", question.getOptionE());
            }
            if(StrUtil.isNotEmpty(question.getOptionF())){
                contentJson.put("F", question.getOptionF());
            }
            TrainQuestionDO trainQuestionDO = TrainQuestionDO.builder()
                    .name(question.getName())
                    .type(question.getType())
                    .correctAnswer(question.getCorrectAnswer())
                    .parses(question.getParses())
                    .content(contentJson)
                    .build();
            questionDOList.add(trainQuestionDO);
        }
        trainQuestionMapper.insertBatch(questionDOList);
        return "导入成功！";
    }

    private void validateQuestionForCreateOrUpdate(String name, Integer type, String correctAnswer) {
        if (StringUtils.isBlank(name) || StrUtil.length(name) > 200) {
            throw exception(TARIN_QUESTION_NAME_IS_EMPTY);
        }
        if (ObjectUtil.isNull(type)) {
            throw exception(TARIN_QUESTION_TYPE_IS_EMPTY);
        }
        if (ObjectUtil.isNull(correctAnswer)) {
            throw exception(TARIN_QUESTION_CORRECT_ANSWER_IS_EMPTY);
        }
    }

    @Override
    public void syncQuestionToFerry() {

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void syncFerryToQuestion() {

    }
}
