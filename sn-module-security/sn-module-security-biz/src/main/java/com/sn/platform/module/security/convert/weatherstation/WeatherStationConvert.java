package com.sn.platform.module.security.convert.weatherstation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationCreateReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationExcelVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationRespVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 气象站属性记录 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface WeatherStationConvert {

    WeatherStationConvert INSTANCE = Mappers.getMapper(WeatherStationConvert.class);

    WeatherStationDO convert(WeatherStationCreateReqVO bean);

    WeatherStationDO convert(WeatherStationUpdateReqVO bean);

    WeatherStationRespVO convert(WeatherStationDO bean);

    List<WeatherStationRespVO> convertList(List<WeatherStationDO> list);

    PageResult<WeatherStationRespVO> convertPage(PageResult<WeatherStationDO> page);

    List<WeatherStationExcelVO> convertList02(List<WeatherStationDO> list);

    List<WeatherStationDO> convertList04(List<LatestWeatherStation> list);
}
