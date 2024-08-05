package com.sn.platform.module.security.convert.facelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistExcelVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistRespVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.facelist.FacelistDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 人脸列 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface FacelistConvert {

    FacelistConvert INSTANCE = Mappers.getMapper(FacelistConvert.class);

    FacelistDO convert(FacelistCreateReqVO bean);

    FacelistDO convert(FacelistUpdateReqVO bean);

    FacelistRespVO convert(FacelistDO bean);

    List<FacelistRespVO> convertList(List<FacelistDO> list);

    PageResult<FacelistRespVO> convertPage(PageResult<FacelistDO> page);

    List<FacelistExcelVO> convertList02(List<FacelistDO> list);

}
