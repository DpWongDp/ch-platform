package com.sn.platform.module.security.convert.personnel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelExcelVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelRespVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 人员信息 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface PersonnelConvert {

    PersonnelConvert INSTANCE = Mappers.getMapper(PersonnelConvert.class);

    PersonnelDO convert(PersonnelCreateReqVO bean);

    PersonnelDO convert(PersonnelUpdateReqVO bean);

    PersonnelRespVO convert(PersonnelDO bean);

    List<PersonnelRespVO> convertList(List<PersonnelDO> list);

    PageResult<PersonnelRespVO> convertPage(PageResult<PersonnelDO> page);

    List<PersonnelExcelVO> convertList02(List<PersonnelDO> list);

}
