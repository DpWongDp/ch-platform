package com.sn.platform.module.infra.convert.config;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.controller.admin.config.vo.ConfigRespVO;
import com.sn.platform.module.infra.controller.admin.config.vo.ConfigSaveReqVO;
import com.sn.platform.module.infra.dal.dataobject.config.ConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ConfigConvert {

    ConfigConvert INSTANCE = Mappers.getMapper(ConfigConvert.class);

    PageResult<ConfigRespVO> convertPage(PageResult<ConfigDO> page);

    @Mapping(source = "configKey", target = "key")
    ConfigRespVO convert(ConfigDO bean);

    @Mapping(source = "key", target = "configKey")
    ConfigDO convert(ConfigSaveReqVO bean);

    @Mapping(source = "configKey", target = "key")
    List<ConfigRespVO> convertList(List<ConfigDO> list);

}
