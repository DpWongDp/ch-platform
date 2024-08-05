package com.sn.platform.module.security.convert.facegroup;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupExcelVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupRespVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 人脸组管理 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface FaceGroupConvert {

    FaceGroupConvert INSTANCE = Mappers.getMapper(FaceGroupConvert.class);

    FaceGroupDO convert(FaceGroupCreateReqVO bean);

    FaceGroupDO convert(FaceGroupUpdateReqVO bean);

    FaceGroupRespVO convert(FaceGroupDO bean);

    List<FaceGroupRespVO> convertList(List<FaceGroupDO> list);

    PageResult<FaceGroupRespVO> convertPage(PageResult<FaceGroupDO> page);

    List<FaceGroupExcelVO> convertList02(List<FaceGroupDO> list);

}
