package com.sn.platform.module.energy.dal.mysql.carbonneutralizeccer;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer.CarbonNeutralizeCcerDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳中和CCER Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonNeutralizeCcerMapper extends BaseMapperX<CarbonNeutralizeCcerDO> {

    default PageResult<CarbonNeutralizeCcerDO> selectPage(CarbonNeutralizeCcerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonNeutralizeCcerDO>()
                .eqIfPresent(CarbonNeutralizeCcerDO::getCertificateCode, reqVO.getCertificateCode())
                .likeIfPresent(CarbonNeutralizeCcerDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(CarbonNeutralizeCcerDO::getProjectYears, reqVO.getProjectYears())
                .betweenIfPresent(CarbonNeutralizeCcerDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(CarbonNeutralizeCcerDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(CarbonNeutralizeCcerDO::getCertificateImg, reqVO.getCertificateImg())
                .eqIfPresent(CarbonNeutralizeCcerDO::getCarbonTotal, reqVO.getCarbonTotal())
                .betweenIfPresent(CarbonNeutralizeCcerDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonNeutralizeCcerDO::getId));
    }

    default List<CarbonNeutralizeCcerDO> selectList(CarbonNeutralizeCcerExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonNeutralizeCcerDO>()
                .eqIfPresent(CarbonNeutralizeCcerDO::getCertificateCode, reqVO.getCertificateCode())
                .likeIfPresent(CarbonNeutralizeCcerDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(CarbonNeutralizeCcerDO::getProjectYears, reqVO.getProjectYears())
                .betweenIfPresent(CarbonNeutralizeCcerDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(CarbonNeutralizeCcerDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(CarbonNeutralizeCcerDO::getCertificateImg, reqVO.getCertificateImg())
                .eqIfPresent(CarbonNeutralizeCcerDO::getCarbonTotal, reqVO.getCarbonTotal())
                .betweenIfPresent(CarbonNeutralizeCcerDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonNeutralizeCcerDO::getId));
    }

}
