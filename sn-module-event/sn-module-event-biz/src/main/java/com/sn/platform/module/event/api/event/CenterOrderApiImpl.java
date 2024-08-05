package com.sn.platform.module.event.api.event;

import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.event.api.event.dto.*;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderCreateReqVO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderUpdateReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikExportReqVO;
import com.sn.platform.module.event.convert.centerorder.CenterOrderConvert;
import com.sn.platform.module.event.convert.eventtohik.EventToHikConvert;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import com.sn.platform.module.event.service.centerorder.CenterOrderService;
import com.sn.platform.module.event.service.eventtohik.EventToHikService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author ZHH
 * @description api实现类
 * @date 2023/11/28 10:34
 */
@RestController
@Validated
public class CenterOrderApiImpl implements CenterOrderApi {

    @Resource
    private CenterOrderService centerOrderService;
    @Resource
    private EventToHikService eventToHikService;

    @Override
    public CommonResult<String> create(Long userId, CenterOrderCreateReqDTO dto) {
        CenterOrderCreateReqVO createReqVO = CenterOrderConvert.INSTANCE.convertCreDo(dto);
        return CommonResult.success(centerOrderService.createCenterOrder(createReqVO));
    }

    @Override
    public CommonResult<String> update(Long userId, CenterOrderUpdateReqDTO dto) {
        CenterOrderUpdateReqVO updateReqVO = CenterOrderConvert.INSTANCE.convertUpDo(dto);
        centerOrderService.updateCenterOrderApi(updateReqVO);
        return CommonResult.success(GlobalErrorCodeConstants.SUCCESS.getMsg());
    }


    @Override
    public CommonResult<List<EventCodeHikRespDTO>> findEventToHik(EventCodeHikReqDTO dto){
        EventToHikExportReqVO exportReqVO = EventToHikConvert.INSTANCE.convertDto(dto);
        List<EventToHikDO> toHikList = eventToHikService.getToHikList(exportReqVO);
        return CommonResult.success(EventToHikConvert.INSTANCE.convertDtoList(toHikList));
    }

    @Override
    public CommonResult<String> updateBusiness(CenterOrderBusinessReqDTO dto) {
        centerOrderService.sendEventBusinessMessage(dto);
        return CommonResult.success(GlobalErrorCodeConstants.SUCCESS.getMsg());
    }

    @Override
    public CommonResult<List<OrderStatusByTodayRespDTO>> getOrderStatusByToday() {
        return CommonResult.success(CenterOrderConvert.INSTANCE.convertStatusDtoByTodayList(centerOrderService.getOrderByToday()));
    }

    @Override
    public CommonResult<List<OrderTypeByTodayRespDTO>> getOrderTypeByToday() {
        return CommonResult.success(CenterOrderConvert.INSTANCE.convertDtoByTodayList(centerOrderService.getOrderTypeByToday()));
    }

    @Override
    public CommonResult<OrderVerticalChartRespDTO> getOrderVerticalChart() {
        OrderVerticalChartRespDTO respDTO=new OrderVerticalChartRespDTO();
        return CommonResult.success(CenterOrderConvert.INSTANCE.INSTANCE.convertVerticalDtoByTodayList(centerOrderService.getOrderVerticalChart()));
    }

    @Override
    public CommonResult<List<OrderListChartRespDTO>> getOrderListChart() {
        return CommonResult.success(CenterOrderConvert.INSTANCE.convertListChartList(centerOrderService.getOrderListChart()));
    }

    @Override
    public CommonResult<OrderTrendServenDayRespDTO> getOrderTrendServenDay() {
        return CommonResult.success(CenterOrderConvert.INSTANCE.convertServenDayTodayList(centerOrderService.getOrderTrendServenDay()));
    }

    @Override
    public CommonResult<OrderTrendYearRespDTO> getOrderTrendYear() {
        return CommonResult.success(CenterOrderConvert.INSTANCE.convertTrendYearTodayList(centerOrderService.getOrderTrendYear()));
    }
}
