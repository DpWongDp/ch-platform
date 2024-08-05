package com.sn.platform.module.risk.convert.inspectplanbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindRespVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全检查计划&检查项目关系 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanBindConvert {

    InspectPlanBindConvert INSTANCE = Mappers.getMapper(InspectPlanBindConvert.class);

    InspectPlanBindDO convert(InspectPlanBindCreateReqVO bean);

    InspectPlanBindDO convert(InspectPlanBindUpdateReqVO bean);

    InspectPlanBindRespVO convert(InspectPlanBindDO bean);

    List<InspectPlanBindRespVO> convertList(List<InspectPlanBindDO> list);

    PageResult<InspectPlanBindRespVO> convertPage(PageResult<InspectPlanBindDO> page);

    List<InspectPlanBindExcelVO> convertList02(List<InspectPlanBindDO> list);

    @Mappings({
            @Mapping(source = "updateObj.id", target = "planId"),
            @Mapping(source = "updateObj.name", target = "planName"),
            @Mapping(source = "checkProject.id", target = "projectId"),
            @Mapping(source = "checkProject.name", target = "projectName"),
    })
     InspectPlanBindCreateReqVO convert(InspectPlanDO updateObj, CheckProjectDO checkProject);

    InspectPlanBindUpdateReqVO convert2(InspectPlanBindDO bean);
    
    InspectRecordProjectBindUpdateReqVO convert3(InspectRecordProjectBindDO bind);
}
