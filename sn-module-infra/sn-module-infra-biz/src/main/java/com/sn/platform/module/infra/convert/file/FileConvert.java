package com.sn.platform.module.infra.convert.file;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.sn.platform.module.infra.dal.dataobject.file.FileDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface FileConvert {

    FileConvert INSTANCE = Mappers.getMapper(FileConvert.class);

    FileRespVO convert(FileDO bean);

    PageResult<FileRespVO> convertPage(PageResult<FileDO> page);

    List<FileResultRespVO> convertResultList(List<FileDO> bean);

    FileResultRespVO convertResult(FileDO bean);

}
