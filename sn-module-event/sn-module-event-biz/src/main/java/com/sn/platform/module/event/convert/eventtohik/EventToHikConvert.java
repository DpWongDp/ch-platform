package com.sn.platform.module.event.convert.eventtohik;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.event.api.event.dto.EventCodeHikReqDTO;
import com.sn.platform.module.event.api.event.dto.EventCodeHikRespDTO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.*;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 事件类型-海康事件编码映射 Convert
 *
 * @author ZHH
 */
@Mapper
public interface EventToHikConvert {

    EventToHikConvert INSTANCE = Mappers.getMapper(EventToHikConvert.class);

    EventToHikDO convert(EventToHikCreateReqVO bean);

    EventToHikDO convert(EventToHikUpdateReqVO bean);

    EventToHikRespVO convert(EventToHikDO bean);

    List<EventToHikRespVO> convertList(List<EventToHikDO> list);

    PageResult<EventToHikRespVO> convertPage(PageResult<EventToHikDO> page);

    List<EventToHikExcelVO> convertList02(List<EventToHikDO> list);

    default EventToHikExportReqVO convertDto(EventCodeHikReqDTO dto){
        if ( dto == null ) {
            return null;
        }
        EventToHikExportReqVO eventToHikRespVO = new EventToHikExportReqVO();
        BeanUtils.copyProperties(dto, eventToHikRespVO);
        return eventToHikRespVO;
    }
    default EventCodeHikRespDTO convertDOToDto(EventToHikDO dto){
        if ( dto == null ) {
            return null;
        }
        EventCodeHikRespDTO eventToHikRespVO = new EventCodeHikRespDTO();
        BeanUtils.copyProperties(dto, eventToHikRespVO);
        return eventToHikRespVO;
    }
    default List<EventCodeHikRespDTO> convertDtoList(List<EventToHikDO> toHikList){
        List<EventCodeHikRespDTO> re = new ArrayList<>();
        if (toHikList.size()>0) {
            for (EventToHikDO eventToHikDO : toHikList) {
                EventCodeHikRespDTO te =  convertDOToDto(eventToHikDO);
                re.add(te);
            }
        }
        return  re;
    }
}
