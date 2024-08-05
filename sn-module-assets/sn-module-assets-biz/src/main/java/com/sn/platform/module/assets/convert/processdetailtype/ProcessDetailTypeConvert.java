package com.sn.platform.module.assets.convert.processdetailtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeExcelVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeRespVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产工艺详细工艺 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface ProcessDetailTypeConvert {

    ProcessDetailTypeConvert INSTANCE = Mappers.getMapper(ProcessDetailTypeConvert.class);

    ProcessDetailTypeDO convert(ProcessDetailTypeCreateReqVO bean);

    ProcessDetailTypeDO convert(ProcessDetailTypeUpdateReqVO bean);

    ProcessDetailTypeRespVO convert(ProcessDetailTypeDO bean);

    List<ProcessDetailTypeRespVO> convertList(List<ProcessDetailTypeDO> list);

    PageResult<ProcessDetailTypeRespVO> convertPage(PageResult<ProcessDetailTypeDO> page);

    List<ProcessDetailTypeExcelVO> convertList02(List<ProcessDetailTypeDO> list);

}
