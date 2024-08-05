package com.sn.platform.module.knowl.convert.trainpapers;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersExcelVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersRespVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 培训试卷 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TrainPapersConvert {

    TrainPapersConvert INSTANCE = Mappers.getMapper(TrainPapersConvert.class);

    TrainPapersDO convert(TrainPapersCreateReqVO bean);

    TrainPapersDO convert(TrainPapersUpdateReqVO bean);

    TrainPapersRespVO convert(TrainPapersDO bean);

    List<TrainPapersRespVO> convertList(List<TrainPapersDO> list);

    PageResult<TrainPapersRespVO> convertPage(PageResult<TrainPapersDO> page);

    List<TrainPapersExcelVO> convertList02(List<TrainPapersDO> list);

}
