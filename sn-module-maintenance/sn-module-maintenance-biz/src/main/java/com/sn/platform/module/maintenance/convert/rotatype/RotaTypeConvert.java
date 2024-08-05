package com.sn.platform.module.maintenance.convert.rotatype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeExcelVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeRespVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 班次类型管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface RotaTypeConvert {

    RotaTypeConvert INSTANCE = Mappers.getMapper(RotaTypeConvert.class);

    RotaTypeDO convert(RotaTypeCreateReqVO bean);

    RotaTypeDO convert(RotaTypeUpdateReqVO bean);

    RotaTypeRespVO convert(RotaTypeDO bean);

    List<RotaTypeRespVO> convertList(List<RotaTypeDO> list);

    PageResult<RotaTypeRespVO> convertPage(PageResult<RotaTypeDO> page);

    List<RotaTypeExcelVO> convertList02(List<RotaTypeDO> list);

}
