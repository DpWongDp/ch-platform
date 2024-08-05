package com.sn.platform.module.knowl.convert.trainquestion;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.TrainQuestionCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.TrainQuestionExcelVO;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.TrainQuestionRespVO;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.TrainQuestionUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.trainquestion.TrainQuestionDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 培训题库 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TrainQuestionConvert {

    TrainQuestionConvert INSTANCE = Mappers.getMapper(TrainQuestionConvert.class);

    TrainQuestionDO convert(TrainQuestionCreateReqVO bean);

    TrainQuestionDO convert(TrainQuestionUpdateReqVO bean);

    TrainQuestionRespVO convert(TrainQuestionDO bean);

    List<TrainQuestionRespVO> convertList(List<TrainQuestionDO> list);

    PageResult<TrainQuestionRespVO> convertPage(PageResult<TrainQuestionDO> page);

    List<TrainQuestionExcelVO> convertList02(List<TrainQuestionDO> list);

}
