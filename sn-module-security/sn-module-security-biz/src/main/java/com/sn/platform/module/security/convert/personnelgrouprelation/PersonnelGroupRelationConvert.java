package com.sn.platform.module.security.convert.personnelgrouprelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationExcelVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationRespVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 人员与人脸组关系 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface PersonnelGroupRelationConvert {

    PersonnelGroupRelationConvert INSTANCE = Mappers.getMapper(PersonnelGroupRelationConvert.class);

    PersonnelGroupRelationDO convert(PersonnelGroupRelationCreateReqVO bean);

    PersonnelGroupRelationDO convert(PersonnelGroupRelationUpdateReqVO bean);

    PersonnelGroupRelationRespVO convert(PersonnelGroupRelationDO bean);

    List<PersonnelGroupRelationRespVO> convertList(List<PersonnelGroupRelationDO> list);

    PageResult<PersonnelGroupRelationRespVO> convertPage(PageResult<PersonnelGroupRelationDO> page);

    List<PersonnelGroupRelationExcelVO> convertList02(List<PersonnelGroupRelationDO> list);

}
