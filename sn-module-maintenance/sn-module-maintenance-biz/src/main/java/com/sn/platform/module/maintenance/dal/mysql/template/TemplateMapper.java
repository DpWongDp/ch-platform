package com.sn.platform.module.maintenance.dal.mysql.template;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplatePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.template.TemplateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 维保标准配置(保养,巡检) Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateMapper extends BaseMapperX<TemplateDO> {

    default PageResult<TemplateDO> selectPage(TemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplateDO>()
                .likeIfPresent(TemplateDO::getTemplateCode, reqVO.getTemplateCode())
                .likeIfPresent(TemplateDO::getTemplateName, reqVO.getTemplateName())
                .eqIfPresent(TemplateDO::getDeviceTypeId, reqVO.getDeviceTypeId())
                .eqIfPresent(TemplateDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(TemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateDO::getId));
    }

    default List<TemplateDO> selectList(TemplateExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplateDO>()
                .eqIfPresent(TemplateDO::getTemplateCode, reqVO.getTemplateCode())
                .likeIfPresent(TemplateDO::getTemplateName, reqVO.getTemplateName())
                .eqIfPresent(TemplateDO::getDeviceTypeId, reqVO.getDeviceTypeId())
                .eqIfPresent(TemplateDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(TemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateDO::getId));
    }

}
