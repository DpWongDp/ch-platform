package com.sn.platform.module.maintenance.dal.mysql.rotaduty;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 值班管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface RotaDutyMapper extends BaseMapperX<RotaDutyDO> {

    default PageResult<RotaDutyDO> selectPage(RotaDutyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RotaDutyDO>()
                .eqIfPresent(RotaDutyDO::getDutyUser, reqVO.getDutyUser())
                .eqIfPresent(RotaDutyDO::getTypeId, reqVO.getTypeId())
                .betweenIfPresent(RotaDutyDO::getDutyTime, reqVO.getDutyTime())
                .betweenIfPresent(RotaDutyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RotaDutyDO::getId));
    }

    default List<RotaDutyDO> selectList(RotaDutyExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RotaDutyDO>()
                .eqIfPresent(RotaDutyDO::getDutyUser, reqVO.getDutyUser())
                .eqIfPresent(RotaDutyDO::getTypeId, reqVO.getTypeId())
                .betweenIfPresent(RotaDutyDO::getDutyTime, reqVO.getDutyTime())
                .betweenIfPresent(RotaDutyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RotaDutyDO::getId));
    }

}
