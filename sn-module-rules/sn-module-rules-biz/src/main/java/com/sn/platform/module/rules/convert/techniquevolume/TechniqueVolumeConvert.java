package com.sn.platform.module.rules.convert.techniquevolume;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeExcelVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeRespVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产工艺物量 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface TechniqueVolumeConvert {

    TechniqueVolumeConvert INSTANCE = Mappers.getMapper(TechniqueVolumeConvert.class);

    TechniqueVolumeDO convert(TechniqueVolumeCreateReqVO bean);

    TechniqueVolumeDO convert(TechniqueVolumeUpdateReqVO bean);

    TechniqueVolumeRespVO convert(TechniqueVolumeDO bean);

    List<TechniqueVolumeRespVO> convertList(List<TechniqueVolumeDO> list);

    PageResult<TechniqueVolumeRespVO> convertPage(PageResult<TechniqueVolumeDO> page);

    List<TechniqueVolumeExcelVO> convertList02(List<TechniqueVolumeDO> list);

}
