package com.sn.platform.module.assets.convert.meteringtool;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolCreateReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolExcelVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolRespVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 计量工具 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface MeteringToolConvert {

    MeteringToolConvert INSTANCE = Mappers.getMapper(MeteringToolConvert.class);

    MeteringToolDO convert(MeteringToolCreateReqVO bean);

    MeteringToolDO convert(MeteringToolUpdateReqVO bean);

    MeteringToolRespVO convert(MeteringToolDO bean);

    List<MeteringToolRespVO> convertList(List<MeteringToolDO> list);

    PageResult<MeteringToolRespVO> convertPage(PageResult<MeteringToolDO> page);

    List<MeteringToolExcelVO> convertList02(List<MeteringToolDO> list);

}
