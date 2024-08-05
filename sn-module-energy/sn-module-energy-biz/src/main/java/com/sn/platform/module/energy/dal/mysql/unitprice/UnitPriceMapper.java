package com.sn.platform.module.energy.dal.mysql.unitprice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceExportReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPricePageReqVO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 能源单价配置 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface UnitPriceMapper extends BaseMapperX<UnitPriceDO> {

    default PageResult<UnitPriceDO> selectPage(UnitPricePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UnitPriceDO>()
                .likeIfPresent(UnitPriceDO::getName, reqVO.getName())
                .eqIfPresent(UnitPriceDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(UnitPriceDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(UnitPriceDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(UnitPriceDO::getUnitPriceUnit, reqVO.getUnitPriceUnit())
                // .betweenIfPresent(UnitPriceDO::getStartDate, reqVO.getStartDate())
                // .betweenIfPresent(UnitPriceDO::getEndDate, reqVO.getEndDate())
                .betweenIfPresent(UnitPriceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(UnitPriceDO::getEnabled, reqVO.getEnabled())
                .eqIfPresent(UnitPriceDO::getRemark, reqVO.getRemark())
                .orderByDesc(UnitPriceDO::getId));
    }

    default List<UnitPriceDO> selectList(UnitPriceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<UnitPriceDO>()
                .likeIfPresent(UnitPriceDO::getName, reqVO.getName())
                .eqIfPresent(UnitPriceDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(UnitPriceDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(UnitPriceDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(UnitPriceDO::getUnitPriceUnit, reqVO.getUnitPriceUnit())
                // .betweenIfPresent(UnitPriceDO::getStartDate, reqVO.getStartDate())
                // .betweenIfPresent(UnitPriceDO::getEndDate, reqVO.getEndDate())
                .betweenIfPresent(UnitPriceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(UnitPriceDO::getEnabled, reqVO.getEnabled())
                .eqIfPresent(UnitPriceDO::getRemark, reqVO.getRemark())
                .orderByDesc(UnitPriceDO::getId));
    }
    
    /**
     * 获取峰谷平维度的电价
     * <p>
     * 当前统计获取 峰谷平 电量
     * @param localDateTime 当前日期，只获取时间
     * @param energyType 能源类型(1:电,2:水,3:气)
     * @return 电价信息
     */
    UnitPriceDO selectEffectUnitPrice(@Param("localDateTime") LocalDateTime localDateTime,
                                      @Param("energyType") Integer energyType);
}
