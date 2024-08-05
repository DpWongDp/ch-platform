package com.sn.platform.module.infra.convert.file;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.controller.admin.file.vo.config.FileConfigRespVO;
import com.sn.platform.module.infra.controller.admin.file.vo.config.FileConfigSaveReqVO;
import com.sn.platform.module.infra.dal.dataobject.file.FileConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 文件配置 Convert
 *
 * @author ""
 */
@Mapper
public interface FileConfigConvert {

    FileConfigConvert INSTANCE = Mappers.getMapper(FileConfigConvert.class);

    @Mapping(target = "config", ignore = true)
    FileConfigDO convert(FileConfigSaveReqVO bean);

    FileConfigRespVO convert(FileConfigDO bean);

    List<FileConfigRespVO> convertList(List<FileConfigDO> list);

    PageResult<FileConfigRespVO> convertPage(PageResult<FileConfigDO> page);

}
