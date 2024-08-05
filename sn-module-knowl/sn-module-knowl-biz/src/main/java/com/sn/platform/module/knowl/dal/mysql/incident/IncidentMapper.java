package com.sn.platform.module.knowl.dal.mysql.incident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentExportReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.incident.IncidentDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全知识事故案例库 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface IncidentMapper extends BaseMapperX<IncidentDO> {

    default PageResult<IncidentDO> selectPage(IncidentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<IncidentDO>()
                .likeIfPresent(IncidentDO::getName, reqVO.getName())
                .eqIfPresent(IncidentDO::getCode, reqVO.getCode())
                .betweenIfPresent(IncidentDO::getHappenTime, reqVO.getHappenTime())
                .eqIfPresent(IncidentDO::getIncidentType, reqVO.getIncidentType())
                .eqIfPresent(IncidentDO::getIncidentLevel, reqVO.getIncidentLevel())
                .eqIfPresent(IncidentDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(IncidentDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(IncidentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(IncidentDO::getId));
    }

    default List<IncidentDO> selectList(IncidentExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<IncidentDO>()
                .likeIfPresent(IncidentDO::getName, reqVO.getName())
                .eqIfPresent(IncidentDO::getCode, reqVO.getCode())
                .betweenIfPresent(IncidentDO::getHappenTime, reqVO.getHappenTime())
                .eqIfPresent(IncidentDO::getIncidentType, reqVO.getIncidentType())
                .eqIfPresent(IncidentDO::getIncidentLevel, reqVO.getIncidentLevel())
                .eqIfPresent(IncidentDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(IncidentDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(IncidentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(IncidentDO::getId));
    }

}
