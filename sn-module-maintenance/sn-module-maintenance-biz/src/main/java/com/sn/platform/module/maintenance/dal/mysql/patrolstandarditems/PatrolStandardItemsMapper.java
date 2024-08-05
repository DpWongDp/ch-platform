package com.sn.platform.module.maintenance.dal.mysql.patrolstandarditems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 维保标准关联项目表(保养,巡检) Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolStandardItemsMapper extends BaseMapperX<PatrolStandardItemsDO> {

    default PageResult<PatrolStandardItemsDO> selectPage(PatrolStandardItemsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolStandardItemsDO>()
                .likeIfPresent(PatrolStandardItemsDO::getEmergencyProjectName, reqVO.getEmergencyProjectName())
                .eqIfPresent(PatrolStandardItemsDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(PatrolStandardItemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(PatrolStandardItemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(PatrolStandardItemsDO::getColumn5, reqVO.getColumn5())
                .eqIfPresent(PatrolStandardItemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(PatrolStandardItemsDO::getColumn2, reqVO.getColumn2())
                .betweenIfPresent(PatrolStandardItemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolStandardItemsDO::getId));
    }

    default List<PatrolStandardItemsDO> selectList(PatrolStandardItemsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolStandardItemsDO>()
                .likeIfPresent(PatrolStandardItemsDO::getEmergencyProjectName, reqVO.getEmergencyProjectName())
                .eqIfPresent(PatrolStandardItemsDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(PatrolStandardItemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(PatrolStandardItemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(PatrolStandardItemsDO::getColumn5, reqVO.getColumn5())
                .eqIfPresent(PatrolStandardItemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(PatrolStandardItemsDO::getColumn2, reqVO.getColumn2())
                .betweenIfPresent(PatrolStandardItemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolStandardItemsDO::getId));
    }

    List<PatrolStandardItemsDO>  selectListByDeviceTypeId(@Param("id") Long id);

}
