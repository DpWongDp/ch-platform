package com.sn.platform.module.energy.dal.mysql.carbontarget;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbontarget.CarbonTargetDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳目标管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonTargetMapper extends BaseMapperX<CarbonTargetDO> {

    default PageResult<CarbonTargetDO> selectPage(CarbonTargetPageReqVO reqVO) {
        LambdaQueryWrapperX<CarbonTargetDO> wrapperX = new LambdaQueryWrapperX<CarbonTargetDO>()
                .eqIfPresent(CarbonTargetDO::getLastTargetCarbon, reqVO.getLastTargetCarbon())
                .eqIfPresent(CarbonTargetDO::getThisTargetCarbon, reqVO.getThisTargetCarbon())
                .eqIfPresent(CarbonTargetDO::getThisActualCarbon, reqVO.getThisActualCarbon())
                .eqIfPresent(CarbonTargetDO::getAreaCarbon, reqVO.getAreaCarbon())
                .eqIfPresent(CarbonTargetDO::getCapitaCarbon, reqVO.getCapitaCarbon())
                .eqIfPresent(CarbonTargetDO::getThisReduceCarbon, reqVO.getThisReduceCarbon())
                .eqIfPresent(CarbonTargetDO::getThisTradingCarbon, reqVO.getThisTradingCarbon())
                .eqIfPresent(CarbonTargetDO::getThisProfitCarbon, reqVO.getThisProfitCarbon())
                .betweenIfPresent(CarbonTargetDO::getCreateTime, reqVO.getCreateTime());
        if(StrUtil.isNotEmpty(reqVO.getTargetYears())){
            wrapperX.and(e -> e.last("DATE_FORMAT(target_years, '%Y') = '" + reqVO.getTargetYears() + "'"));
        }
        wrapperX.orderByDesc(CarbonTargetDO::getId);
        return selectPage(reqVO, wrapperX);
    }

    default List<CarbonTargetDO> selectList(CarbonTargetExportReqVO reqVO) {
        LambdaQueryWrapperX<CarbonTargetDO> wrapperX = new LambdaQueryWrapperX<CarbonTargetDO>()
                .eqIfPresent(CarbonTargetDO::getLastTargetCarbon, reqVO.getLastTargetCarbon())
                .eqIfPresent(CarbonTargetDO::getThisTargetCarbon, reqVO.getThisTargetCarbon())
                .eqIfPresent(CarbonTargetDO::getThisActualCarbon, reqVO.getThisActualCarbon())
                .eqIfPresent(CarbonTargetDO::getAreaCarbon, reqVO.getAreaCarbon())
                .eqIfPresent(CarbonTargetDO::getCapitaCarbon, reqVO.getCapitaCarbon())
                .eqIfPresent(CarbonTargetDO::getThisReduceCarbon, reqVO.getThisReduceCarbon())
                .eqIfPresent(CarbonTargetDO::getThisTradingCarbon, reqVO.getThisTradingCarbon())
                .eqIfPresent(CarbonTargetDO::getThisProfitCarbon, reqVO.getThisProfitCarbon())
                .betweenIfPresent(CarbonTargetDO::getCreateTime, reqVO.getCreateTime());
        if(StrUtil.isNotEmpty(reqVO.getTargetYears())){
            wrapperX.and(e -> e.last("DATE_FORMAT(target_years, '%Y') = '" + reqVO.getTargetYears() + "'"));
        }
        wrapperX.orderByDesc(CarbonTargetDO::getId);
        return selectList(wrapperX);
    }

}
