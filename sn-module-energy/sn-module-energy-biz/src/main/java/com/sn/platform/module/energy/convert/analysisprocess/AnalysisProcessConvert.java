package com.sn.platform.module.energy.convert.analysisprocess;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.dal.dataobject.analysisprocess.AnalysisProcessDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 产品、工艺能耗统计 Convert
 *
 * @author ZHH
 */
@Mapper
public interface AnalysisProcessConvert {

    AnalysisProcessConvert INSTANCE = Mappers.getMapper(AnalysisProcessConvert.class);

    AnalysisProcessDO convert(AnalysisProcessCreateReqVO bean);

    AnalysisProcessDO convert(AnalysisProcessUpdateReqVO bean);

    AnalysisProcessRespVO convert(AnalysisProcessDO bean);

    List<AnalysisProcessRespVO> convertList(List<AnalysisProcessDO> list);

    PageResult<AnalysisProcessRespVO> convertPage(PageResult<AnalysisProcessDO> page);

    List<AnalysisProcessExcelVO> convertList02(List<AnalysisProcessGroupPageVO> list);

    List<AnalysisWorkmanShipExcelVO> convertList03(List<AnalysisProcessGroupPageVO> list);

    List<AnalysisWorkmanShipFxExcelVO> convertList04(List<AnalysisProcessGroupPageVO> list);
}
