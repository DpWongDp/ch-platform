package com.sn.platform.module.assets.convert.toolfile;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.ToolFileCreateReqVO;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.ToolFileExcelVO;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.ToolFileRespVO;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.ToolFileUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.toolfile.ToolFileDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 计量工具设备资料 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ToolFileConvert {

    ToolFileConvert INSTANCE = Mappers.getMapper(ToolFileConvert.class);

    ToolFileDO convert(ToolFileCreateReqVO bean);

    ToolFileDO convert(ToolFileUpdateReqVO bean);

    ToolFileRespVO convert(ToolFileDO bean);

    List<ToolFileRespVO> convertList(List<ToolFileDO> list);

    PageResult<ToolFileRespVO> convertPage(PageResult<ToolFileDO> page);

    List<ToolFileExcelVO> convertList02(List<ToolFileDO> list);

}
