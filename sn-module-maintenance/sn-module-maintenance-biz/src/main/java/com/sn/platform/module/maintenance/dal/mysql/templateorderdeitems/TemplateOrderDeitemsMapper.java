package com.sn.platform.module.maintenance.dal.mysql.templateorderdeitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 工单关联设备填写管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateOrderDeitemsMapper extends BaseMapperX<TemplateOrderDeitemsDO> {

    default PageResult<TemplateOrderDeitemsDO> selectPage(TemplateOrderDeitemsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplateOrderDeitemsDO>()
                .eqIfPresent(TemplateOrderDeitemsDO::getDeviceInfId, reqVO.getDeviceInfId())
                .eqIfPresent(TemplateOrderDeitemsDO::getItemId, reqVO.getItemId())
                .eqIfPresent(TemplateOrderDeitemsDO::getItemsType, reqVO.getItemsType())
                .likeIfPresent(TemplateOrderDeitemsDO::getItemsName, reqVO.getItemsName())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn2, reqVO.getColumn2())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn5, reqVO.getColumn5())
                .betweenIfPresent(TemplateOrderDeitemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateOrderDeitemsDO::getId));
    }

    default List<TemplateOrderDeitemsDO> selectList(TemplateOrderDeitemsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplateOrderDeitemsDO>()
                .eqIfPresent(TemplateOrderDeitemsDO::getDeviceInfId, reqVO.getDeviceInfId())
                .eqIfPresent(TemplateOrderDeitemsDO::getItemId, reqVO.getItemId())
                .eqIfPresent(TemplateOrderDeitemsDO::getItemsType, reqVO.getItemsType())
                .likeIfPresent(TemplateOrderDeitemsDO::getItemsName, reqVO.getItemsName())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn1, reqVO.getColumn1())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn2, reqVO.getColumn2())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn3, reqVO.getColumn3())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn4, reqVO.getColumn4())
                .eqIfPresent(TemplateOrderDeitemsDO::getColumn5, reqVO.getColumn5())
                .betweenIfPresent(TemplateOrderDeitemsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateOrderDeitemsDO::getId));
    }

}
