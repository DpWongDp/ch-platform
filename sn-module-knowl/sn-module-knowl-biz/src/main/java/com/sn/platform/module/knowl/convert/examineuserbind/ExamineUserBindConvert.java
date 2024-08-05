package com.sn.platform.module.knowl.convert.examineuserbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.ExamineUserBindCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.ExamineUserBindExcelVO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.ExamineUserBindRespVO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.ExamineUserBindUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 考试用户绑定 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ExamineUserBindConvert {

    ExamineUserBindConvert INSTANCE = Mappers.getMapper(ExamineUserBindConvert.class);

    ExamineUserBindDO convert(ExamineUserBindCreateReqVO bean);

    ExamineUserBindDO convert(ExamineUserBindUpdateReqVO bean);

    ExamineUserBindRespVO convert(ExamineUserBindDO bean);

    List<ExamineUserBindRespVO> convertList(List<ExamineUserBindDO> list);

    PageResult<ExamineUserBindRespVO> convertPage(PageResult<ExamineUserBindDO> page);

    List<ExamineUserBindExcelVO> convertList02(List<ExamineUserBindDO> list);

}
