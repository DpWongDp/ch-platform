package com.sn.platform.module.risk.convert.inspectrecordprojectbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindRespVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全检查记录关系 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface InspectRecordProjectBindConvert {
    
    InspectRecordProjectBindConvert INSTANCE = Mappers.getMapper(InspectRecordProjectBindConvert.class);
    
    InspectRecordProjectBindDO convert(InspectRecordProjectBindCreateReqVO bean);
    
    InspectRecordProjectBindDO convert(InspectRecordProjectBindUpdateReqVO bean);
    
    InspectRecordProjectBindRespVO convert(InspectRecordProjectBindDO bean);
    
    List<InspectRecordProjectBindRespVO> convertList(List<InspectRecordProjectBindDO> list);
    
    PageResult<InspectRecordProjectBindRespVO> convertPage(PageResult<InspectRecordProjectBindDO> page);
    
    List<InspectRecordProjectBindExcelVO> convertList02(List<InspectRecordProjectBindDO> list);
    
}
