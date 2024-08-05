package com.sn.platform.module.knowl.service.trainpapers;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersExportReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersPageReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersUpdateReqVO;
import com.sn.platform.module.knowl.convert.trainpapers.TrainPapersConvert;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import com.sn.platform.module.knowl.dal.mysql.trainpapers.TrainPapersMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.TRAIN_PAPERS_NOT_EXISTS;

/**
 * 培训试卷 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TrainPapersServiceImpl implements TrainPapersService {

    @Resource
    private TrainPapersMapper trainPapersMapper;

    @Override
    public Long createTrainPapers(TrainPapersCreateReqVO createReqVO) {
        // 插入
        TrainPapersDO trainPapers = TrainPapersConvert.INSTANCE.convert(createReqVO);
        trainPapersMapper.insert(trainPapers);
        // 返回
        return trainPapers.getId();
    }

    @Override
    public void updateTrainPapers(TrainPapersUpdateReqVO updateReqVO) {
        // 校验存在
        validateTrainPapersExists(updateReqVO.getId());
        // 更新
        TrainPapersDO updateObj = TrainPapersConvert.INSTANCE.convert(updateReqVO);
        trainPapersMapper.updateById(updateObj);
    }

    @Override
    public void deleteTrainPapers(Long id) {
        // 校验存在
        validateTrainPapersExists(id);
        // 删除
        trainPapersMapper.deleteById(id);
    }

    private void validateTrainPapersExists(Long id) {
        if (trainPapersMapper.selectById(id) == null) {
            throw exception(TRAIN_PAPERS_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTrainPapers(Set<Long> ids) {
        // 校验存在
        validateTrainPapersExists(ids);
        // 删除
        trainPapersMapper.deleteBatchIds(ids);
    }

    private void validateTrainPapersExists(Set<Long> ids) {
        Set<Long> idResult = trainPapersMapper
            .selectList(TrainPapersDO::getId, ids)
            .stream()
            .map(TrainPapersDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TRAIN_PAPERS_NOT_EXISTS.getCode(),
            TRAIN_PAPERS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TrainPapersDO getTrainPapers(Long id) {
        return trainPapersMapper.selectById(id);
    }

    @Override
    public List<TrainPapersDO> getTrainPapersList(TrainPapersPageReqVO reqVO) {
        return trainPapersMapper.selectList(new LambdaQueryWrapperX<TrainPapersDO>()
                .likeIfPresent(TrainPapersDO::getName, reqVO.getName())
                .eqIfPresent(TrainPapersDO::getType, reqVO.getType())
                .eqIfPresent(TrainPapersDO::getTotal, reqVO.getTotal())
                .eqIfPresent(TrainPapersDO::getState, reqVO.getState())
                .eqIfPresent(TrainPapersDO::getPassTotal, reqVO.getPassTotal())
                .eqIfPresent(TrainPapersDO::getContent, reqVO.getContent())
                .betweenIfPresent(TrainPapersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainPapersDO::getId));
    }

    @Override
    public PageResult<TrainPapersDO> getTrainPapersPage(TrainPapersPageReqVO pageReqVO) {
        return trainPapersMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TrainPapersDO> getTrainPapersList(TrainPapersExportReqVO exportReqVO) {
        return trainPapersMapper.selectList(exportReqVO);
    }

    @Override
    public void syncPapersToFerry() {

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void syncFerryToPapers() {

    }
}
