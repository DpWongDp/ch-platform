package com.sn.platform.module.knowl.convert.trainuserbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindExcelVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindRespVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.trainuserbind.TrainUserBindDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 培训用户绑定 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TrainUserBindConvert {

    TrainUserBindConvert INSTANCE = Mappers.getMapper(TrainUserBindConvert.class);

    TrainUserBindDO convert(TrainUserBindCreateReqVO bean);

    TrainUserBindDO convert(TrainUserBindUpdateReqVO bean);

    TrainUserBindRespVO convert(TrainUserBindDO bean);

    List<TrainUserBindRespVO> convertList(List<TrainUserBindDO> list);

    PageResult<TrainUserBindRespVO> convertPage(PageResult<TrainUserBindDO> page);

    List<TrainUserBindExcelVO> convertList02(List<TrainUserBindDO> list);

}
