package com.sn.platform.module.security.convert.faceinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoCreateReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoExcelVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoRespVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 人脸信息 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface FaceInfoConvert {

    FaceInfoConvert INSTANCE = Mappers.getMapper(FaceInfoConvert.class);

    FaceInfoDO convert(FaceInfoCreateReqVO bean);

    FaceInfoDO convert(FaceInfoUpdateReqVO bean);

    FaceInfoRespVO convert(FaceInfoDO bean);

    List<FaceInfoRespVO> convertList(List<FaceInfoDO> list);

    PageResult<FaceInfoRespVO> convertPage(PageResult<FaceInfoDO> page);

    List<FaceInfoExcelVO> convertList02(List<FaceInfoDO> list);

}
