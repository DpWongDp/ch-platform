package com.sn.platform.module.energy.dal.mysql.carbontradingplatform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbontradingplatform.CarbonTradingPlatformDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳交易平台 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonTradingPlatformMapper extends BaseMapperX<CarbonTradingPlatformDO> {

    default PageResult<CarbonTradingPlatformDO> selectPage(CarbonTradingPlatformPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonTradingPlatformDO>()
                .likeIfPresent(CarbonTradingPlatformDO::getName, reqVO.getName())
                .likeIfPresent(CarbonTradingPlatformDO::getUnitName, reqVO.getUnitName())
                .betweenIfPresent(CarbonTradingPlatformDO::getSetupTime, reqVO.getSetupTime())
                .eqIfPresent(CarbonTradingPlatformDO::getPlatformUrl, reqVO.getPlatformUrl())
                .betweenIfPresent(CarbonTradingPlatformDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonTradingPlatformDO::getId));
    }

    default List<CarbonTradingPlatformDO> selectList(CarbonTradingPlatformExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonTradingPlatformDO>()
                .likeIfPresent(CarbonTradingPlatformDO::getName, reqVO.getName())
                .likeIfPresent(CarbonTradingPlatformDO::getUnitName, reqVO.getUnitName())
                .betweenIfPresent(CarbonTradingPlatformDO::getSetupTime, reqVO.getSetupTime())
                .eqIfPresent(CarbonTradingPlatformDO::getPlatformUrl, reqVO.getPlatformUrl())
                .betweenIfPresent(CarbonTradingPlatformDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonTradingPlatformDO::getId));
    }

}
