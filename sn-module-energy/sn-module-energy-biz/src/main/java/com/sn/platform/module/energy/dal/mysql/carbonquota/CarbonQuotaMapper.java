package com.sn.platform.module.energy.dal.mysql.carbonquota;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳配额 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonQuotaMapper extends BaseMapperX<CarbonQuotaDO> {

    default PageResult<CarbonQuotaDO> selectPage(CarbonQuotaPageReqVO reqVO) {
        LambdaQueryWrapperX<CarbonQuotaDO> wrapperX = new LambdaQueryWrapperX<CarbonQuotaDO>()
                .eqIfPresent(CarbonQuotaDO::getCarbon, reqVO.getCarbon())
                .likeIfPresent(CarbonQuotaDO::getUnitName, reqVO.getUnitName())
                .betweenIfPresent(CarbonQuotaDO::getCreateTime, reqVO.getCreateTime());
        if(StrUtil.isNotEmpty(reqVO.getCountTime())){
            wrapperX.and(e -> e.last("DATE_FORMAT(count_time, '%Y') = '"
                    + DateUtil.format(DateUtil.parse(reqVO.getCountTime()), "yyyy") + "'"));
        }
        wrapperX.orderByDesc(CarbonQuotaDO::getId);
        return selectPage(reqVO, wrapperX);
    }

    default List<CarbonQuotaDO> selectList(CarbonQuotaExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonQuotaDO>()
                .betweenIfPresent(CarbonQuotaDO::getCountTime, reqVO.getCountTime())
                .eqIfPresent(CarbonQuotaDO::getCarbon, reqVO.getCarbon())
                .likeIfPresent(CarbonQuotaDO::getUnitName, reqVO.getUnitName())
                .betweenIfPresent(CarbonQuotaDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonQuotaDO::getId));
    }

}
