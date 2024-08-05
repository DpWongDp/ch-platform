package com.sn.platform.module.maintenance.dal.mysql.patrolstandard;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 巡检标准配置 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolStandardMapper extends BaseMapperX<PatrolStandardDO> {

    default PageResult<PatrolStandardDO> selectPage(PatrolStandardPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolStandardDO>()
                .likeIfPresent(PatrolStandardDO::getTemplateCode, reqVO.getTemplateCode())
                .likeIfPresent(PatrolStandardDO::getTemplateName, reqVO.getTemplateName())
                .eqIfPresent(PatrolStandardDO::getDeviceTypeId, reqVO.getDeviceTypeId())
                .eqIfPresent(PatrolStandardDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(PatrolStandardDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolStandardDO::getId));
    }

    default List<PatrolStandardDO> selectList(PatrolStandardExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolStandardDO>()
                .eqIfPresent(PatrolStandardDO::getTemplateCode, reqVO.getTemplateCode())
                .likeIfPresent(PatrolStandardDO::getTemplateName, reqVO.getTemplateName())
                .eqIfPresent(PatrolStandardDO::getDeviceTypeId, reqVO.getDeviceTypeId())
                .eqIfPresent(PatrolStandardDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(PatrolStandardDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolStandardDO::getId));
    }

}
