package com.sn.platform.module.maintenance.dal.mysql.rotatype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 班次类型管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface RotaTypeMapper extends BaseMapperX<RotaTypeDO> {

    default PageResult<RotaTypeDO> selectPage(RotaTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RotaTypeDO>()
                .likeIfPresent(RotaTypeDO::getName, reqVO.getName())
                .geIfPresent(RotaTypeDO::getStartTime, reqVO.getStartTime())
                .ltIfPresent(RotaTypeDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(RotaTypeDO::getIsEnable, reqVO.getIsEnable())
                .betweenIfPresent(RotaTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RotaTypeDO::getId));
    }

    default List<RotaTypeDO> selectList(RotaTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RotaTypeDO>()
                .likeIfPresent(RotaTypeDO::getName, reqVO.getName())
                .betweenIfPresent(RotaTypeDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(RotaTypeDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(RotaTypeDO::getIsEnable, reqVO.getIsEnable())
                .betweenIfPresent(RotaTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RotaTypeDO::getId));
    }

}
