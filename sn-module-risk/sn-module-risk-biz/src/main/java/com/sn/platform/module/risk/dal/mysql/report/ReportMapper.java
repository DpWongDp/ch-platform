package com.sn.platform.module.risk.dal.mysql.report;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.report.vo.ReportExportReqVO;
import com.sn.platform.module.risk.controller.admin.report.vo.ReportPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.report.ReportDO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 风险评估报告 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ReportMapper extends BaseMapperX<ReportDO> {

    default PageResult<ReportDO> selectPage(ReportPageReqVO reqVO) {
        LambdaQueryWrapperX<ReportDO> queryWrapperX = new LambdaQueryWrapperX<ReportDO>()
                .likeIfPresent(ReportDO::getName, reqVO.getName())
                .eqIfPresent(ReportDO::getPushState, reqVO.getPushState())
                .eqIfPresent(ReportDO::getState, reqVO.getState());
        if(StringUtils.hasText(reqVO.getYear())){
            queryWrapperX.and((e) -> e.last("DATE_FORMAT(year, '%Y') = '"+reqVO.getYear()+"'"));
        }
        if(StringUtils.hasText(reqVO.getStates())){
            queryWrapperX.in(ReportDO::getState, (Object[]) reqVO.getStates().split(","));
        }
        queryWrapperX.orderByDesc(ReportDO::getId);
        return selectPage(reqVO, queryWrapperX);
    }

    default List<ReportDO> selectList(ReportExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ReportDO>()
                .likeIfPresent(ReportDO::getName, reqVO.getName())
                .eqIfPresent(ReportDO::getPushState, reqVO.getPushState())
                .eqIfPresent(ReportDO::getState, reqVO.getState())
                .orderByDesc(ReportDO::getId));
    }

}
