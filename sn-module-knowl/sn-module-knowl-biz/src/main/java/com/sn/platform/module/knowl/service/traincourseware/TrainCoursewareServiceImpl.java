package com.sn.platform.module.knowl.service.traincourseware;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareExportReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewarePageReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareUpdateReqVO;
import com.sn.platform.module.knowl.convert.traincourseware.TrainCoursewareConvert;
import com.sn.platform.module.knowl.dal.dataobject.traincourseware.TrainCoursewareDO;
import com.sn.platform.module.knowl.dal.mysql.traincourseware.TrainCoursewareMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.TRAIN_COURSEWARE_NOT_EXISTS;

/**
 * 培训课件 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TrainCoursewareServiceImpl implements TrainCoursewareService {

    @Resource
    private TrainCoursewareMapper trainCoursewareMapper;


    @Override
    public Long createTrainCourseware(TrainCoursewareCreateReqVO createReqVO) {
        // 插入
        TrainCoursewareDO trainCourseware = TrainCoursewareConvert.INSTANCE.convert(createReqVO);
        trainCoursewareMapper.insert(trainCourseware);
        // 返回
        return trainCourseware.getId();
    }

    @Override
    public void updateTrainCourseware(TrainCoursewareUpdateReqVO updateReqVO) {
        // 校验存在
        validateTrainCoursewareExists(updateReqVO.getId());
        // 更新
        TrainCoursewareDO updateObj = TrainCoursewareConvert.INSTANCE.convert(updateReqVO);
        trainCoursewareMapper.updateById(updateObj);
    }

    @Override
    public void deleteTrainCourseware(Long id) {
        // 校验存在
        validateTrainCoursewareExists(id);
        // 删除
        trainCoursewareMapper.deleteById(id);
    }

    private void validateTrainCoursewareExists(Long id) {
        if (trainCoursewareMapper.selectById(id) == null) {
            throw exception(TRAIN_COURSEWARE_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTrainCourseware(Set<Long> ids) {
        // 校验存在
        validateTrainCoursewareExists(ids);
        // 删除
        trainCoursewareMapper.deleteBatchIds(ids);
    }

    private void validateTrainCoursewareExists(Set<Long> ids) {
        Set<Long> idResult = trainCoursewareMapper
            .selectList(TrainCoursewareDO::getId, ids)
            .stream()
            .map(TrainCoursewareDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TRAIN_COURSEWARE_NOT_EXISTS.getCode(),
            TRAIN_COURSEWARE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TrainCoursewareDO getTrainCourseware(Long id) {
        return trainCoursewareMapper.selectById(id);
    }

    @Override
    public List<TrainCoursewareDO> getTrainCoursewareList(Collection<Long> ids) {
        return trainCoursewareMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TrainCoursewareDO> getTrainCoursewarePage(TrainCoursewarePageReqVO pageReqVO) {
        return trainCoursewareMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TrainCoursewareDO> getTrainCoursewareList(TrainCoursewareExportReqVO exportReqVO) {
        return trainCoursewareMapper.selectList(exportReqVO);
    }

    @Override
    public void syncCoursewareToFerry() {
    }

    @Override
    public void syncFerryToCourseware() {
    }
}
