package com.sn.platform.module.knowl.convert.traininfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoExcelVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoRespVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.traininfo.TrainInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 培训计划 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TrainInfoConvert {

    TrainInfoConvert INSTANCE = Mappers.getMapper(TrainInfoConvert.class);

    ExamineInfoCreateReqVO trainToExamine(TrainInfoUpdateReqVO bean);

    ExamineInfoCreateReqVO trainToExamine(TrainInfoCreateReqVO bean);

    TrainInfoDO convert(TrainInfoCreateReqVO bean);

    TrainInfoDO convert(TrainInfoUpdateReqVO bean);

    TrainInfoRespVO convert(TrainInfoDO bean);

    List<TrainInfoRespVO> convertList(List<TrainInfoDO> list);

    PageResult<TrainInfoRespVO> convertPage(PageResult<TrainInfoDO> page);

    List<TrainInfoExcelVO> convertList02(List<TrainInfoDO> list);

}
