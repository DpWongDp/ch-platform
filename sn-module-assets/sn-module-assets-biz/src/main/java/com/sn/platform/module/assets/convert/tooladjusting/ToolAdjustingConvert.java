package com.sn.platform.module.assets.convert.tooladjusting;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolCreateReqVO;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingCreateReqVO;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingExcelVO;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingRespVO;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 计量工具校准 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ToolAdjustingConvert {

    ToolAdjustingConvert INSTANCE = Mappers.getMapper(ToolAdjustingConvert.class);

    ToolAdjustingDO convert(MeteringToolCreateReqVO reqVO);

    ToolAdjustingDO convert(ToolAdjustingCreateReqVO bean);

    ToolAdjustingDO convert(ToolAdjustingUpdateReqVO bean);

    ToolAdjustingRespVO convert(ToolAdjustingDO bean);

    List<ToolAdjustingRespVO> convertList(List<ToolAdjustingDO> list);

    PageResult<ToolAdjustingRespVO> convertPage(PageResult<ToolAdjustingDO> page);

    List<ToolAdjustingExcelVO> convertList02(List<ToolAdjustingDO> list);

}
