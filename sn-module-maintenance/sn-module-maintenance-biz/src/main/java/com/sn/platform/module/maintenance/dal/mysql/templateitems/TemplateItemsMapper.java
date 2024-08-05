package com.sn.platform.module.maintenance.dal.mysql.templateitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 保养标准关联工具 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateItemsMapper extends BaseMapperX<TemplateItemsDO> {

    default PageResult<TemplateItemsDO> selectPage(TemplateItemsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplateItemsDO>()
                .eqIfPresent(TemplateItemsDO::getTemplateId, reqVO.getTemplateId())
                .likeIfPresent(TemplateItemsDO::getName, reqVO.getName())
                .eqIfPresent(TemplateItemsDO::getToolNum, reqVO.getToolNum())
                .eqIfPresent(TemplateItemsDO::getDrawId, reqVO.getDrawId())
                .eqIfPresent(TemplateItemsDO::getToolType, reqVO.getToolType())
                .eqIfPresent(TemplateItemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(TemplateItemsDO::getColumn2, reqVO.getColumn2())
                .eqIfPresent(TemplateItemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(TemplateItemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(TemplateItemsDO::getColumn5, reqVO.getColumn5())
                .betweenIfPresent(TemplateItemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateItemsDO::getId));
    }

    default List<TemplateItemsDO> selectList(TemplateItemsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplateItemsDO>()
                .eqIfPresent(TemplateItemsDO::getTemplateId, reqVO.getTemplateId())
                .likeIfPresent(TemplateItemsDO::getName, reqVO.getName())
                .eqIfPresent(TemplateItemsDO::getToolNum, reqVO.getToolNum())
                .eqIfPresent(TemplateItemsDO::getDrawId, reqVO.getDrawId())
                .eqIfPresent(TemplateItemsDO::getToolType, reqVO.getToolType())
                .eqIfPresent(TemplateItemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(TemplateItemsDO::getColumn2, reqVO.getColumn2())
                .eqIfPresent(TemplateItemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(TemplateItemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(TemplateItemsDO::getColumn5, reqVO.getColumn5())
                .betweenIfPresent(TemplateItemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateItemsDO::getId));
    }
    List<TemplateItemsDO>  selectListByDeviceTypeId(@Param("id") Long id);
}
