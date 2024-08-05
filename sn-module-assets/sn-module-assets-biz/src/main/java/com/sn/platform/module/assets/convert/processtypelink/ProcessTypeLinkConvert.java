package com.sn.platform.module.assets.convert.processtypelink;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkExcelVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkRespVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产工艺映射 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface ProcessTypeLinkConvert {

    ProcessTypeLinkConvert INSTANCE = Mappers.getMapper(ProcessTypeLinkConvert.class);

    ProcessTypeLinkDO convert(ProcessTypeLinkCreateReqVO bean);

    ProcessTypeLinkDO convert(ProcessTypeLinkUpdateReqVO bean);

    ProcessTypeLinkRespVO convert(ProcessTypeLinkDO bean);

    List<ProcessTypeLinkRespVO> convertList(List<ProcessTypeLinkDO> list);

    PageResult<ProcessTypeLinkRespVO> convertPage(PageResult<ProcessTypeLinkDO> page);

    List<ProcessTypeLinkExcelVO> convertList02(List<ProcessTypeLinkDO> list);

}
