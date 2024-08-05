package com.sn.platform.module.security.service.weatherstation;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationCreateReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationExportReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationPageReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationUpdateReqVO;
import com.sn.platform.module.security.convert.weatherstation.WeatherStationConvert;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import com.sn.platform.module.security.dal.mysql.weatherstation.WeatherStationMapper;
import com.sn.platform.module.security.enums.DictTypeConstants;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.WEATHER_STATION_NOT_EXISTS;

/**
 * 气象站属性记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class WeatherStationServiceImpl implements WeatherStationService {

    @Resource
    private WeatherStationMapper weatherStationMapper;
    @Resource
    private DictDataApi dictDataApi;

    @Override
    public Long createWeatherStation(WeatherStationCreateReqVO createReqVO) {
        // 插入
        WeatherStationDO weatherStation = WeatherStationConvert.INSTANCE.convert(createReqVO);
        weatherStationMapper.insert(weatherStation);
        // 返回
        return weatherStation.getId();
    }

    @Override
    public void updateWeatherStation(WeatherStationUpdateReqVO updateReqVO) {
        // 校验存在
        validateWeatherStationExists(updateReqVO.getId());
        // 更新
        WeatherStationDO updateObj = WeatherStationConvert.INSTANCE.convert(updateReqVO);
        weatherStationMapper.updateById(updateObj);
    }

    @Override
    public void deleteWeatherStation(Long id) {
        // 校验存在
        validateWeatherStationExists(id);
        // 删除
        weatherStationMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private WeatherStationDO validateWeatherStationExists(Long id) {
        WeatherStationDO result = weatherStationMapper.selectById(id);
        if (result == null) {
            throw exception(WEATHER_STATION_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchWeatherStation(Set<Long> ids) {
        // 校验存在
        validateWeatherStationExists(ids);
        // 删除
        weatherStationMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<WeatherStationDO> validateWeatherStationExists(Set<Long> ids) {
        List<WeatherStationDO> resultList = weatherStationMapper
            .selectList(WeatherStationDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(WeatherStationDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            WEATHER_STATION_NOT_EXISTS.getCode(),
            WEATHER_STATION_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public WeatherStationDO getWeatherStation(Long id) {
        return weatherStationMapper.selectById(id);
    }

    @Override
    public List<WeatherStationDO> getWeatherStationList(Collection<Long> ids) {
        return weatherStationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<WeatherStationDO> getWeatherStationPage(WeatherStationPageReqVO pageReqVO) {
        return weatherStationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<WeatherStationDO> getWeatherStationList(WeatherStationExportReqVO exportReqVO) {
        List<WeatherStationDO> weatherStationDOS = weatherStationMapper.selectList(exportReqVO);
        if (weatherStationDOS.size()>0&&weatherStationDOS!=null){
            weatherStationDOS.stream().forEach(e->{
                CommonResult<DictDataRespDTO> dictData = dictDataApi.getDictData(DictTypeConstants.WIND_SPEED_TYPE, e.getWindControl());
                if (ObjectUtil.isNotEmpty(dictData.getData())){
                    e.setWindControl(dictData.getData().getLabel());
                }
                e.setCreateTime(e.getCreateTime().withSecond(0));
            });
        }
        return weatherStationDOS;
    }

    @Override
    public List<WeatherStationDO> getAllWeatherStationList() {
        return weatherStationMapper.selectList(new WeatherStationExportReqVO());
    }

}
