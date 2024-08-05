package com.sn.platform.module.risk.dal.mysql.assessmentmethodlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险评估方法 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface AssessmentMethodLevelMapper extends BaseMapperX<AssessmentMethodLevelDO> {

    default PageResult<AssessmentMethodLevelDO> selectPage(AssessmentMethodLevelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AssessmentMethodLevelDO>()
                .eqIfPresent(AssessmentMethodLevelDO::getValue, reqVO.getValue())
                .eqIfPresent(AssessmentMethodLevelDO::getDegree, reqVO.getDegree())
                .eqIfPresent(AssessmentMethodLevelDO::getLevel, reqVO.getLevel())
                .eqIfPresent(AssessmentMethodLevelDO::getColor, reqVO.getColor())
                .orderByDesc(AssessmentMethodLevelDO::getId));
    }

    default List<AssessmentMethodLevelDO> selectList(AssessmentMethodLevelExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AssessmentMethodLevelDO>()
                .eqIfPresent(AssessmentMethodLevelDO::getValue, reqVO.getValue())
                .eqIfPresent(AssessmentMethodLevelDO::getDegree, reqVO.getDegree())
                .eqIfPresent(AssessmentMethodLevelDO::getLevel, reqVO.getLevel())
                .eqIfPresent(AssessmentMethodLevelDO::getColor, reqVO.getColor())
                .orderByDesc(AssessmentMethodLevelDO::getId));
    }

}
