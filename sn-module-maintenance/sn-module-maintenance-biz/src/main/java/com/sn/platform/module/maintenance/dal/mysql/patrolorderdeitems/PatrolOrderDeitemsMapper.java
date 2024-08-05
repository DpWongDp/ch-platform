package com.sn.platform.module.maintenance.dal.mysql.patrolorderdeitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 巡检工单关联设备填写管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderDeitemsMapper extends BaseMapperX<PatrolOrderDeitemsDO> {

    default PageResult<PatrolOrderDeitemsDO> selectPage(PatrolOrderDeitemsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolOrderDeitemsDO>()
                .eqIfPresent(PatrolOrderDeitemsDO::getDeviceInfId, reqVO.getDeviceInfId())
                .eqIfPresent(PatrolOrderDeitemsDO::getItemId, reqVO.getItemId())
                .eqIfPresent(PatrolOrderDeitemsDO::getItemsType, reqVO.getItemsType())
                .likeIfPresent(PatrolOrderDeitemsDO::getItemsName, reqVO.getItemsName())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn2, reqVO.getColumn2())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn5, reqVO.getColumn5())
                .betweenIfPresent(PatrolOrderDeitemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolOrderDeitemsDO::getId));
    }

    default List<PatrolOrderDeitemsDO> selectList(PatrolOrderDeitemsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolOrderDeitemsDO>()
                .eqIfPresent(PatrolOrderDeitemsDO::getDeviceInfId, reqVO.getDeviceInfId())
                .eqIfPresent(PatrolOrderDeitemsDO::getItemId, reqVO.getItemId())
                .eqIfPresent(PatrolOrderDeitemsDO::getItemsType, reqVO.getItemsType())
                .likeIfPresent(PatrolOrderDeitemsDO::getItemsName, reqVO.getItemsName())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn2, reqVO.getColumn2())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(PatrolOrderDeitemsDO::getColumn5, reqVO.getColumn5())
                .betweenIfPresent(PatrolOrderDeitemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolOrderDeitemsDO::getId));
    }

}
