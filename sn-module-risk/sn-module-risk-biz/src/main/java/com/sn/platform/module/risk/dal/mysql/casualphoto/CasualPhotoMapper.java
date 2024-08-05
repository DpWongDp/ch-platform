package com.sn.platform.module.risk.dal.mysql.casualphoto;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoExportReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Objects;

/**
 * 随手拍 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface CasualPhotoMapper extends BaseMapperX<CasualPhotoDO> {
    default PageResult<CasualPhotoDO> selectPage(CasualPhotoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CasualPhotoDO>()
                .likeIfPresent(CasualPhotoDO::getName, reqVO.getName())
                .eqIfPresent(CasualPhotoDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(CasualPhotoDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .likeIfPresent(CasualPhotoDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                .eqIfPresent(CasualPhotoDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                .betweenIfPresent(CasualPhotoDO::getOccurTime, reqVO.getOccurTime())
                .eqIfPresent(CasualPhotoDO::getOccurLocation, reqVO.getOccurLocation())
                .eqIfPresent(CasualPhotoDO::getDeviceIds, reqVO.getDeviceIds())
                .eqIfPresent(CasualPhotoDO::getDeviceNames, reqVO.getDeviceNames())
                .likeIfPresent(CasualPhotoDO::getJudgeName, reqVO.getJudgeName())
                .eqIfPresent(CasualPhotoDO::getCopierForIds, reqVO.getCopierForIds())
                .likeIfPresent(CasualPhotoDO::getCopierForName, reqVO.getCopierForName())
                .eqIfPresent(CasualPhotoDO::getDescription, reqVO.getDescription())
                .eqIfPresent(CasualPhotoDO::getAttach, reqVO.getAttach())
                .eqIfPresent(CasualPhotoDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(CasualPhotoDO::getDeptName, reqVO.getDeptName())
                .betweenIfPresent(CasualPhotoDO::getLimitTime, reqVO.getLimitTime())
                .betweenIfPresent(CasualPhotoDO::getActualTime, reqVO.getActualTime())
                .eqIfPresent(CasualPhotoDO::getState, reqVO.getState())
                .likeIfPresent(CasualPhotoDO::getReformName, reqVO.getReformName())
                .eqIfPresent(CasualPhotoDO::getReformResult, reqVO.getReformResult())
                .eqIfPresent(CasualPhotoDO::getReformRemark, reqVO.getReformRemark())
                .eqIfPresent(CasualPhotoDO::getReviewRemark, reqVO.getReviewRemark())
                .eqIfPresent(CasualPhotoDO::getReviewResult, reqVO.getReviewResult())
                .likeIfPresent(CasualPhotoDO::getReviewName, reqVO.getReviewName())
                .betweenIfPresent(CasualPhotoDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(CasualPhotoDO::getReformTime, reqVO.getReformTime())
                .betweenIfPresent(CasualPhotoDO::getReviewTime, reqVO.getReviewTime())
                .eqIfPresent(CasualPhotoDO::getId, reqVO.getId())
                // 发起人/审核人/整改人/验收人
                .and(Objects.nonNull(reqVO.getCreator()) || ObjectUtil.isNotEmpty(reqVO.getJudgeId())
                                || ObjectUtil.isNotEmpty(reqVO.getReformId()) || ObjectUtil.isNotEmpty(reqVO.getReviewId()),
                        wrapper -> wrapper
                                .eq(Objects.nonNull(reqVO.getCreator()), CasualPhotoDO::getCreator, reqVO.getCreator())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getJudgeId()), CasualPhotoDO::getJudgeId, reqVO.getJudgeId())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getReformId()), CasualPhotoDO::getReformId, reqVO.getReformId())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getReviewId()), CasualPhotoDO::getReviewId, reqVO.getReviewId())
                )
                .orderByDesc(CasualPhotoDO::getId));
    }

    default List<CasualPhotoDO> selectList(CasualPhotoExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CasualPhotoDO>()
                .likeIfPresent(CasualPhotoDO::getName, reqVO.getName())
                .eqIfPresent(CasualPhotoDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(CasualPhotoDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .likeIfPresent(CasualPhotoDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                .eqIfPresent(CasualPhotoDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                .betweenIfPresent(CasualPhotoDO::getOccurTime, reqVO.getOccurTime())
                .eqIfPresent(CasualPhotoDO::getOccurLocation, reqVO.getOccurLocation())
                .eqIfPresent(CasualPhotoDO::getDeviceIds, reqVO.getDeviceIds())
                .eqIfPresent(CasualPhotoDO::getDeviceNames, reqVO.getDeviceNames())
                .likeIfPresent(CasualPhotoDO::getJudgeName, reqVO.getJudgeName())
                .eqIfPresent(CasualPhotoDO::getCopierForIds, reqVO.getCopierForIds())
                .likeIfPresent(CasualPhotoDO::getCopierForName, reqVO.getCopierForName())
                .eqIfPresent(CasualPhotoDO::getDescription, reqVO.getDescription())
                .eqIfPresent(CasualPhotoDO::getAttach, reqVO.getAttach())
                .eqIfPresent(CasualPhotoDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(CasualPhotoDO::getDeptName, reqVO.getDeptName())
                .betweenIfPresent(CasualPhotoDO::getLimitTime, reqVO.getLimitTime())
                .betweenIfPresent(CasualPhotoDO::getActualTime, reqVO.getActualTime())
                .eqIfPresent(CasualPhotoDO::getState, reqVO.getState())
                .likeIfPresent(CasualPhotoDO::getReformName, reqVO.getReformName())
                .eqIfPresent(CasualPhotoDO::getReformResult, reqVO.getReformResult())
                .eqIfPresent(CasualPhotoDO::getReformRemark, reqVO.getReformRemark())
                .eqIfPresent(CasualPhotoDO::getReviewRemark, reqVO.getReviewRemark())
                .eqIfPresent(CasualPhotoDO::getReviewResult, reqVO.getReviewResult())
                .likeIfPresent(CasualPhotoDO::getReviewName, reqVO.getReviewName())
                .betweenIfPresent(CasualPhotoDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(CasualPhotoDO::getReformTime, reqVO.getReformTime())
                .betweenIfPresent(CasualPhotoDO::getReviewTime, reqVO.getReviewTime())
                // 发起人/审核人/整改人/验收人
                .and(Objects.nonNull(reqVO.getCreator()) || ObjectUtil.isNotEmpty(reqVO.getJudgeId())
                                || ObjectUtil.isNotEmpty(reqVO.getReformId()) || ObjectUtil.isNotEmpty(reqVO.getReviewId()),
                        wrapper -> wrapper
                                .eq(Objects.nonNull(reqVO.getCreator()), CasualPhotoDO::getCreator, reqVO.getCreator())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getJudgeId()), CasualPhotoDO::getJudgeId, reqVO.getJudgeId())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getReformId()), CasualPhotoDO::getReformId, reqVO.getReformId())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getReviewId()), CasualPhotoDO::getReviewId, reqVO.getReviewId())
                )
                .orderByDesc(CasualPhotoDO::getId));
    }
    
}
