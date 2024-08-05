package com.sn.platform.module.security.dal.mysql.weatherstation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationExportReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationPageReqVO;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 气象站属性记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface WeatherStationMapper extends BaseMapperX<WeatherStationDO> {

    default PageResult<WeatherStationDO> selectPage(WeatherStationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WeatherStationDO>()
                .eqIfPresent(WeatherStationDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(WeatherStationDO::getTemperature, reqVO.getTemperature())
                .eqIfPresent(WeatherStationDO::getHumidity, reqVO.getHumidity())
                .eqIfPresent(WeatherStationDO::getPm25, reqVO.getPm25())
                .eqIfPresent(WeatherStationDO::getPm10, reqVO.getPm10())
                .eqIfPresent(WeatherStationDO::getWindSpeed, reqVO.getWindSpeed())
                .eqIfPresent(WeatherStationDO::getWindControl, reqVO.getWindControl())
                .eqIfPresent(WeatherStationDO::getRainFall, reqVO.getRainFall())
                .eqIfPresent(WeatherStationDO::getIllumination, reqVO.getIllumination())
                .eqIfPresent(WeatherStationDO::getSunshine, reqVO.getSunshine())
                .eqIfPresent(WeatherStationDO::getUvIntensity, reqVO.getUvIntensity())
                .betweenIfPresent(WeatherStationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WeatherStationDO::getId));
    }

    default List<WeatherStationDO> selectList(WeatherStationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<WeatherStationDO>()
                .eqIfPresent(WeatherStationDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(WeatherStationDO::getTemperature, reqVO.getTemperature())
                .eqIfPresent(WeatherStationDO::getHumidity, reqVO.getHumidity())
                .eqIfPresent(WeatherStationDO::getPm25, reqVO.getPm25())
                .eqIfPresent(WeatherStationDO::getPm10, reqVO.getPm10())
                .eqIfPresent(WeatherStationDO::getWindSpeed, reqVO.getWindSpeed())
                .eqIfPresent(WeatherStationDO::getWindControl, reqVO.getWindControl())
                .eqIfPresent(WeatherStationDO::getRainFall, reqVO.getRainFall())
                .eqIfPresent(WeatherStationDO::getIllumination, reqVO.getIllumination())
                .eqIfPresent(WeatherStationDO::getSunshine, reqVO.getSunshine())
                .eqIfPresent(WeatherStationDO::getUvIntensity, reqVO.getUvIntensity())
                .betweenIfPresent(WeatherStationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WeatherStationDO::getId));
    }

}
