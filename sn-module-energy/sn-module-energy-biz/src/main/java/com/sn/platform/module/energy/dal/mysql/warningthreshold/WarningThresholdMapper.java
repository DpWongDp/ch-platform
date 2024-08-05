package com.sn.platform.module.energy.dal.mysql.warningthreshold;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 预警阈值 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface WarningThresholdMapper extends BaseMapperX<WarningThresholdDO> {

    default PageResult<WarningThresholdDO> selectPage(WarningThresholdPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarningThresholdDO>()
                .eqIfPresent(WarningThresholdDO::getWarningConfigId, reqVO.getWarningConfigId())
                .eqIfPresent(WarningThresholdDO::getThresholdKey, reqVO.getThresholdKey())
                .eqIfPresent(WarningThresholdDO::getThresholdValue, reqVO.getThresholdValue())
                .betweenIfPresent(WarningThresholdDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarningThresholdDO::getId));
    }

    default List<WarningThresholdDO> selectList(WarningThresholdExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<WarningThresholdDO>()
                .eqIfPresent(WarningThresholdDO::getWarningConfigId, reqVO.getWarningConfigId())
                .eqIfPresent(WarningThresholdDO::getThresholdKey, reqVO.getThresholdKey())
                .eqIfPresent(WarningThresholdDO::getThresholdValue, reqVO.getThresholdValue())
                .betweenIfPresent(WarningThresholdDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarningThresholdDO::getId));
    }

}
