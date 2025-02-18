package com.sn.platform.module.energy.convert.metering;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.module.energy.api.metering.dto.HomeEnergyStatisticsRespDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringReqDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringStatisticsRespDTO;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.HomeEnergyStatisticsRespVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.MeterDeviceHistoryImportExcelVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 电表,水表,气表用能 Convert
 *
 * @author tester11
 */
@Mapper
public interface MeteringConvert {

    MeteringConvert INSTANCE = Mappers.getMapper(MeteringConvert.class);

    MeteringDO convert(MeteringCreateReqVO bean);

    MeteringDO convert(MeteringUpdateReqVO bean);

    MeteringRespVO convert(MeteringDO bean);

    List<MeteringRespVO> convertList(List<MeteringDO> list);

    PageResult<MeteringRespVO> convertPage(PageResult<MeteringDO> page);

    List<MeteringExcelVO> convertList02(List<MeteringDO> list);

    List<MeteringDO> convertList03(List<MeteringReqDTO> bean);
    List<MeteringLocalExcelVO> convertList05(List<MeteringDeviceRespVO> list);
    List<MeteringLocalTimeExcelVO> convertList07(List<MeteringDeviceRespVO> list);
    List<MeteringDeviceExcelVO> convertList06(List<MeteringDeviceRespVO> list);
    List<MeteringDeviceTimeExcelVO> convertList08(List<MeteringDeviceRespVO> list);

    List<MeteringLocalExcelOrderVO> convertList09(List<MeteringDeviceRespVO> list);

    List<MeteringLocalTimeExcelOrderVO> convertList10(List<MeteringDeviceRespVO> list);

    List<MeteringTechnologyExcelVO> convertListTechnology(List<MeteringDeviceRespVO> list);
    List<MeteringTechnologyTimeExcelVO> convertListTechnologyTime(List<MeteringDeviceRespVO> list);

    List<MeteringDO> convertUpdateReqVOByList(List<MeteringUpdateReqVO> bean);

    List<MeteringStatisticsRespDTO> convertListStaticDTO(List<MeteringStatisticsRespVO> result);

    List<HomeEnergyStatisticsRespDTO> converDTO(List<HomeEnergyStatisticsRespVO> respVO);

    /**
     * Excel数据转换为ES文档对象
     */
    @Mapping(source = "deviceCode", target = "deviceCode")
    @Mapping(source = "type", target = "type")
    @Mapping(source = "meterReading", target = "total")
    @Mapping(source = "collectionTime", target = "collectionTime")
    @Mapping(target = "logId", ignore = true)
    @Mapping(target = "deviceId", ignore = true)
    @Mapping(target = "lastTotal", ignore = true)
    @Mapping(target = "lastCollectionTime", ignore = true)
    @Mapping(target = "unitPrice", ignore = true)
    @Mapping(target = "value", ignore = true)
    @Mapping(target = "cost", ignore = true)
    @Mapping(target = "timestamp", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    ElectricMeterDocument convertExcelToDocument(MeterDeviceHistoryImportExcelVO bean);
}
