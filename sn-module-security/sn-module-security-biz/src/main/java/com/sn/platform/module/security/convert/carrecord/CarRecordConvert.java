package com.sn.platform.module.security.convert.carrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.es.doc.CarRecordDocument;
import com.sn.platform.module.assets.api.driver.hik.parking.CrossRecordVo;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordExcelVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordRespVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 车辆通行记录 Convert
 *
 * @author ZHH
 */
@Mapper
public interface CarRecordConvert {

    CarRecordConvert INSTANCE = Mappers.getMapper(CarRecordConvert.class);

    CarRecordDO convertCreate(CarRecordCreateReqVO bean);

    CarRecordDocument convert(CarRecordCreateReqVO bean);

    CarRecordDocument convert(CarRecordUpdateReqVO bean);

    CarRecordRespVO convert(CarRecordDO bean);

    List<CarRecordRespVO> convertList(List<CarRecordDO> list);

    PageResult<CarRecordRespVO> convertPage(PageResult<CarRecordDO> page);

    List<CarRecordExcelVO> convertList02(List<CarRecordDO> list);

    List<CarRecordCreateReqVO> convertDtoList(List<CrossRecordVo> carRecord);

    List<CarRecordDO> convertDOList(List<CarRecordCreateReqVO> insert);

    List<CarRecordDO> convertDocumentToDO(List<CarRecordDocument> carRecordDocuments);

    CarRecordDO convert(CarRecordDocument carRecordDocument);
}
