package com.sn.platform.module.knowl.convert.traincourseware;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareExcelVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareRespVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.traincourseware.TrainCoursewareDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 培训课件 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TrainCoursewareConvert {

    TrainCoursewareConvert INSTANCE = Mappers.getMapper(TrainCoursewareConvert.class);

    TrainCoursewareDO convert(TrainCoursewareCreateReqVO bean);

    TrainCoursewareDO convert(TrainCoursewareUpdateReqVO bean);

    TrainCoursewareRespVO convert(TrainCoursewareDO bean);

    List<TrainCoursewareRespVO> convertList(List<TrainCoursewareDO> list);

    PageResult<TrainCoursewareRespVO> convertPage(PageResult<TrainCoursewareDO> page);

    List<TrainCoursewareExcelVO> convertList02(List<TrainCoursewareDO> list);

}
