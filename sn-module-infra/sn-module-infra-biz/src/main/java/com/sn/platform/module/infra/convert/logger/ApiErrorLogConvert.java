package com.sn.platform.module.infra.convert.logger;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.logger.dto.ApiErrorLogCreateReqDTO;
import com.sn.platform.module.infra.controller.admin.logger.vo.apierrorlog.ApiErrorLogRespVO;
import com.sn.platform.module.infra.dal.dataobject.logger.ApiErrorLogDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * API 错误日志 Convert
 *
 * @author ""
 */
@Mapper
public interface ApiErrorLogConvert {

    ApiErrorLogConvert INSTANCE = Mappers.getMapper(ApiErrorLogConvert.class);

    ApiErrorLogRespVO convert(ApiErrorLogDO bean);

    PageResult<ApiErrorLogRespVO> convertPage(PageResult<ApiErrorLogDO> page);

//    List<ApiErrorLogExcelVO> convertList02(List<ApiErrorLogDO> list);

    ApiErrorLogDO convert(ApiErrorLogCreateReqDTO bean);

}
