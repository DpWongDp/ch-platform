package com.sn.platform.module.energy.dal.mysql.carbonccerdetail;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳中和CCER明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonCcerDetailMapper extends BaseMapperX<CarbonCcerDetailDO> {

    default PageResult<CarbonCcerDetailDO> selectPage(CarbonCcerDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonCcerDetailDO>()
                .eqIfPresent(CarbonCcerDetailDO::getProjectId, reqVO.getProjectId())
                .likeIfPresent(CarbonCcerDetailDO::getProjectName, reqVO.getProjectName())
                .betweenIfPresent(CarbonCcerDetailDO::getSignTime, reqVO.getSignTime())
                .eqIfPresent(CarbonCcerDetailDO::getVerifiUnit, reqVO.getVerifiUnit())
                .eqIfPresent(CarbonCcerDetailDO::getReportFile, reqVO.getReportFile())
                .eqIfPresent(CarbonCcerDetailDO::getCarbon, reqVO.getCarbon())
                .betweenIfPresent(CarbonCcerDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonCcerDetailDO::getId));
    }

    default List<CarbonCcerDetailDO> selectList(CarbonCcerDetailExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonCcerDetailDO>()
                .eqIfPresent(CarbonCcerDetailDO::getProjectId, reqVO.getProjectId())
                .likeIfPresent(CarbonCcerDetailDO::getProjectName, reqVO.getProjectName())
                .betweenIfPresent(CarbonCcerDetailDO::getSignTime, reqVO.getSignTime())
                .eqIfPresent(CarbonCcerDetailDO::getVerifiUnit, reqVO.getVerifiUnit())
                .eqIfPresent(CarbonCcerDetailDO::getReportFile, reqVO.getReportFile())
                .eqIfPresent(CarbonCcerDetailDO::getCarbon, reqVO.getCarbon())
                .betweenIfPresent(CarbonCcerDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonCcerDetailDO::getId));
    }

}
