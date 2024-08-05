package com.sn.platform.module.risk.convert.casualphoto;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoRespDTO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoCreateReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoExcelVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoRespVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 随手拍 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface CasualPhotoConvert {

    CasualPhotoConvert INSTANCE = Mappers.getMapper(CasualPhotoConvert.class);

    CasualPhotoDO convert(CasualPhotoCreateReqVO bean);

    CasualPhotoDO convert(CasualPhotoUpdateReqVO bean);

    CasualPhotoRespVO convert(CasualPhotoDO bean);

    List<CasualPhotoRespVO> convertList(List<CasualPhotoDO> list);

    PageResult<CasualPhotoRespVO> convertPage(PageResult<CasualPhotoDO> page);

    List<CasualPhotoExcelVO> convertList02(List<CasualPhotoDO> list);
    
    CasualPhotoRespDTO convert2(CasualPhotoDO bean);
}
