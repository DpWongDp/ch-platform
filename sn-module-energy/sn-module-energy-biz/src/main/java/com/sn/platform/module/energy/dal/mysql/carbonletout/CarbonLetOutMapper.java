package com.sn.platform.module.energy.dal.mysql.carbonletout;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonLetOutExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonLetOutPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 碳排放管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonLetOutMapper extends BaseMapperX<CarbonLetOutDO>{

    /**
     * 分页查询列表
     * @param reqVO 查询参数
     * @return 分页列表
     */
    IPage<CarbonLetOutDO> selectPage(Page<CarbonLetOutPageReqVO> page, @Param("vo") CarbonLetOutPageReqVO reqVO);

    default List<CarbonLetOutDO> selectList(CarbonLetOutExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonLetOutDO>()
                .betweenIfPresent(CarbonLetOutDO::getCountTime, reqVO.getCountTime())
                .eqIfPresent(CarbonLetOutDO::getDeviceType, reqVO.getDeviceType())
                .eqIfPresent(CarbonLetOutDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(CarbonLetOutDO::getRadiusType, reqVO.getRadiusType())
                .eqIfPresent(CarbonLetOutDO::getLetOutType, reqVO.getLetOutType())
                .orderByDesc(CarbonLetOutDO::getId));
    }

}
