package com.sn.platform.module.event.convert.centerorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.event.api.event.dto.*;
import com.sn.platform.module.event.controller.admin.centerorder.vo.*;
import com.sn.platform.module.event.dal.dataobject.centerorder.CenterOrderDO;
import com.sn.platform.module.event.mq.message.event.EventBusinessSendMessage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 事件中心 Convert
 *
 * @author ZHH
 */
@Mapper
public interface CenterOrderConvert {

    CenterOrderConvert INSTANCE = Mappers.getMapper(CenterOrderConvert.class);

    CenterOrderDO convert(CenterOrderCreateReqVO bean);

    CenterOrderDO convert(CenterOrderUpdateReqVO bean);

    CenterOrderRespVO convert(CenterOrderDO bean);

    List<CenterOrderRespVO> convertList(List<CenterOrderDO> list);

    PageResult<CenterOrderRespVO> convertPage(PageResult<CenterOrderDO> page);

    List<CenterOrderExcelVO> convertList02(List<CenterOrderDO> list);

    CenterOrderCreateReqVO convertCreDo(CenterOrderCreateReqDTO dto);

    CenterOrderUpdateReqVO convertUpDo(CenterOrderUpdateReqDTO dto);

    CenterOrderUpdateReqVO convertYwDo(CenterOrderBusinessReqDTO dto);
    List<OrderTypeByTodayRespDTO> convertDtoByTodayList(List<OrderTypeByTodayRespVO> list);

    List<OrderStatusByTodayRespDTO> convertStatusDtoByTodayList(List<OrderStatusByTodayRespVO> list);

    OrderVerticalChartRespDTO convertVerticalDtoByTodayList(CenterOrderVerticalRespVO VO);
    List<OrderListChartRespDTO> convertListChartList( List<CenterOrderListChartRespVO> list);
    OrderTrendServenDayRespDTO convertServenDayTodayList(CenterOrderServenDayRespVO list);
    OrderTrendYearRespDTO convertTrendYearTodayList(CenterOrderTrendYearRespVO list);

    CenterOrderUpdateReqVO convertYwMessDo(EventBusinessSendMessage dto);
}
