package com.sn.platform.module.risk.dal.mysql.assessmentmethodscore;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScorePageReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore.AssessmentMethodScoreDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险评估方法分值 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface AssessmentMethodScoreMapper extends BaseMapperX<AssessmentMethodScoreDO> {

    default PageResult<AssessmentMethodScoreDO> selectPage(AssessmentMethodScorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AssessmentMethodScoreDO>()
                .eqIfPresent(AssessmentMethodScoreDO::getScore, reqVO.getScore())
                .eqIfPresent(AssessmentMethodScoreDO::getText, reqVO.getText())
                .eqIfPresent(AssessmentMethodScoreDO::getType, reqVO.getType())
                .orderByDesc(AssessmentMethodScoreDO::getId));
    }

    default List<AssessmentMethodScoreDO> selectList(AssessmentMethodScoreExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AssessmentMethodScoreDO>()
                .eqIfPresent(AssessmentMethodScoreDO::getScore, reqVO.getScore())
                .eqIfPresent(AssessmentMethodScoreDO::getText, reqVO.getText())
                .eqIfPresent(AssessmentMethodScoreDO::getType, reqVO.getType())
                .orderByDesc(AssessmentMethodScoreDO::getId));
    }

}
