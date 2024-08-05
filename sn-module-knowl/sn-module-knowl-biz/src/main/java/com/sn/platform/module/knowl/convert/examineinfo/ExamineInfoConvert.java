package com.sn.platform.module.knowl.convert.examineinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoExcelVO;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoRespVO;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 培训考试计划 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ExamineInfoConvert {

    ExamineInfoConvert INSTANCE = Mappers.getMapper(ExamineInfoConvert.class);

    ExamineInfoDO convert(ExamineInfoCreateReqVO bean);

    ExamineInfoDO convert(ExamineInfoUpdateReqVO bean);

    ExamineInfoRespVO convert(ExamineInfoDO bean);

    List<ExamineInfoRespVO> convertList(List<ExamineInfoDO> list);

    PageResult<ExamineInfoRespVO> convertPage(PageResult<ExamineInfoDO> page);

    List<ExamineInfoExcelVO> convertList02(List<ExamineInfoDO> list);

}
