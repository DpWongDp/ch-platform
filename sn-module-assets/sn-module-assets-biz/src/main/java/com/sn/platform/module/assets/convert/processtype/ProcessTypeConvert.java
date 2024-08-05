package com.sn.platform.module.assets.convert.processtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeExcelVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeRespVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产工艺类型宏观 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface ProcessTypeConvert {

    ProcessTypeConvert INSTANCE = Mappers.getMapper(ProcessTypeConvert.class);

    ProcessTypeDO convert(ProcessTypeCreateReqVO bean);

    ProcessTypeDO convert(ProcessTypeUpdateReqVO bean);

    ProcessTypeRespVO convert(ProcessTypeDO bean);

    List<ProcessTypeRespVO> convertList(List<ProcessTypeDO> list);

    PageResult<ProcessTypeRespVO> convertPage(PageResult<ProcessTypeDO> page);

    List<ProcessTypeExcelVO> convertList02(List<ProcessTypeDO> list);

}
