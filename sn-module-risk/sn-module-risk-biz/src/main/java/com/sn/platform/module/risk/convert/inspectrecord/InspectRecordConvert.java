package com.sn.platform.module.risk.convert.inspectrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.api.inspectrecord.dto.InspectRecordRespDTO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordRespVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全检查记录 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface InspectRecordConvert {

    InspectRecordConvert INSTANCE = Mappers.getMapper(InspectRecordConvert.class);

    @Mappings({
            @Mapping(source = "inspectName", target = "inspectName"),
            @Mapping(source = "checkTypeId", target = "checkTypeId"),
            @Mapping(source = "checkTypeName", target = "checkTypeName"),
    })
    InspectRecordDO convert(InspectRecordCreateReqVO bean);

    InspectRecordDO convert(InspectRecordUpdateReqVO bean);

    InspectRecordRespVO convert(InspectRecordDO bean);
    
    InspectRecordRespDTO convert2(InspectRecordDO bean);

    List<InspectRecordRespVO> convertList(List<InspectRecordDO> list);

    PageResult<InspectRecordRespVO> convertPage(PageResult<InspectRecordDO> page);

    List<InspectRecordExcelVO> convertList02(List<InspectRecordDO> list);

    @Mappings({
            @Mapping(target = "inspectName", source = "planDO.name"),
            @Mapping(target = "creator", source = "planDO.creator"),
            @Mapping(target = "updater", source = "planDO.updater"),
    })
    InspectRecordCreateReqVO convert(InspectPlanDO planDO, CheckProjectDO projectDO, Long reformId, String reformName);

    @Mappings({
            @Mapping(source = "id", target = "planId"),
            @Mapping(source = "name", target = "inspectName")
    })
    InspectRecordCreateReqVO convert(InspectPlanDO planDO);
}
