package com.sn.platform.module.event.controller.admin.centerorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.event.controller.admin.centerorder.vo.*;
import com.sn.platform.module.event.convert.centerorder.CenterOrderConvert;
import com.sn.platform.module.event.dal.dataobject.centerorder.CenterOrderDO;
import com.sn.platform.module.event.enums.event.DictTypeEnum;
import com.sn.platform.module.event.enums.event.EventCountTypeEnum;
import com.sn.platform.module.event.service.centerorder.CenterOrderService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.web.core.util.WebFrameworkUtils.getLoginUserId;

@Tag(name = "事件管理 - 事件中心")
@RestController
@RequestMapping("/event/center-order")
@Validated
@Slf4j
public class CenterOrderController {

    @Resource
    private CenterOrderService centerOrderService;
    @Resource
    private DictDataApi dictDataApi;


    @PostMapping("/create")
    @Operation(summary = "全部事件-创建事件")
    @PreAuthorize("@ss.hasPermission('event:center-order:create')")
    public CommonResult<String> createCenterOrder(@Valid @RequestBody CenterOrderCreateReqVO createReqVO) {
        return success(centerOrderService.createCenterOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "全部事件-更新事件")
    @PreAuthorize("@ss.hasPermission('event:center-order:update')")
    public CommonResult<Boolean> updateCenterOrder(@Valid @RequestBody CenterOrderUpdateReqVO updateReqVO) {
        centerOrderService.updateCenterOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "全部事件-删除事件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('event:center-order:delete')")
    public CommonResult<Boolean> deleteCenterOrder(@RequestParam("id") String id) {
        centerOrderService.deleteCenterOrder(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "全部事件-批量事件")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('event:center-order:delete')")
    public CommonResult<Boolean> deleteBatchCenterOrder(@RequestParam("ids") Set<String> ids) {
        centerOrderService.deleteBatchCenterOrder(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "全部事件-获得事件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('event:center-order:query')")
    public CommonResult<CenterOrderRespVO> getCenterOrder(@RequestParam("id") String id) {
        CenterOrderDO centerOrder = centerOrderService.getCenterOrder(id);
        return success(CenterOrderConvert.INSTANCE.convert(centerOrder));
    }

    @GetMapping("/list")
    @Operation(summary = "全部事件-获得事件列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('event:center-order:query')")
    public CommonResult<List<CenterOrderRespVO>> getCenterOrderList(@RequestParam("ids") Collection<String> ids) {
        List<CenterOrderDO> list = centerOrderService.getCenterOrderList(ids);
        return success(CenterOrderConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "全部事件-获得事件分页")
    @PreAuthorize("@ss.hasPermission('event:center-order:query')")
    public CommonResult<PageResult<CenterOrderRespVO>> getCenterOrderPage(@Valid CenterOrderPageReqVO pageVO) {
        PageResult<CenterOrderDO> pageResult = centerOrderService.getCenterOrderPage(pageVO);
        return success(CenterOrderConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "全部事件-导出事件 Excel")
    @PreAuthorize("@ss.hasPermission('event:center-order:export')")
    @OperateLog(type = EXPORT)
    public void exportCenterOrderExcel(@Valid CenterOrderExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CenterOrderDO> list = centerOrderService.getCenterOrderList(exportReqVO);
        // 导出 Excel
        List<CenterOrderExcelVO> datas = CenterOrderConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "事件中心.xls", "数据", CenterOrderExcelVO.class, datas);
    }

    /**
     * 统计近日，月，年事件个数统计
     */
    @Operation(summary = "全部事件-统计近日，月，年已处理事件数")
    @GetMapping("/statistics-event-count")
    @Parameter(name = "dateType", description = "year/month/week/day", required = true)
    public CommonResult<List<Map<String, Object>>> statisticsCountEventDate(@RequestParam("dateType") String dateType) {
        try {
            List<Map<String, Object>> result = centerOrderService.statisticsCountEventDate(getLoginUserId(),dateType);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计近日，月，年事件个数统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    /**
     * 统计事件类型
     */
    @Operation(summary = "全部事件-统计事件类型")
    @GetMapping("/statistics-event-type")
    public CommonResult<List<Map<String, Object>>> statisticsEventTypeByDate() {
        try {
            DictDataReqDTO queryDTO = new DictDataReqDTO();
            queryDTO.setDictType(DictTypeEnum.EVENT_TYPE.getValue());
            CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
            if (dictList.isSuccess()) {
                List<Map<String, Object>> result = centerOrderService.statisticsEventTypeByDate(null, null, null, null);
                return CommonResult.success(addDefaultValue(result,dictList.getData()));
            }else {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"菜单字典远程调用异常!!");
            }
        } catch (Exception e) {
            log.error("我的事件-统计事件类型异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    private List<Map<String, Object>> addDefaultValue(List<Map<String, Object>> list, List<DictDataRespDTO> dictDataRespDTOS) {
        List<Map<String, Object>> re = new ArrayList<>();
        List<String> listMapKey=list.stream().map(map -> String.valueOf(map.get("name"))).collect(Collectors.toList());
        List<DictDataRespDTO> zero = dictDataRespDTOS.stream().filter(sysParam -> !listMapKey.contains(sysParam.getValue())).collect(Collectors.toList());
        List<DictDataRespDTO> notZero = dictDataRespDTOS.stream().filter(sysParam -> listMapKey.contains(sysParam.getValue())).collect(Collectors.toList());
        zero.forEach(sysParam -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("name", sysParam.getLabel());
                    map.put("value", 0);
                    re.add(map);
                });
        notZero.forEach(sysParam -> {
            Map<String, Object> map = new HashMap<>();
            map.put("name", sysParam.getLabel());
            list.forEach(te->{
                    if(te.get("name").toString().equals(sysParam.getValue())){
                        map.put("value",te.get("value"));
                    }
            });
            re.add(map);
        });
        return re;
    }

    @Operation(summary = "全部事件-待处理事件数")
    @GetMapping("/overview-todo-event-count")
    public CommonResult<CenterOrderCounterVO> toDoEventCount() {
        // 待处理事件数统计
        CenterOrderCounterVO result = centerOrderService.toDoEventCount();
        return CommonResult.success(result);
    }


    @Operation(summary = "事件统计-事件趋势")
    @GetMapping("/overview-event-trends")
    @Parameters({
            @Parameter(name = "dateType", description = "year/month/week/day", required = true),
            @Parameter(name = "startTime", description = "2023-11-01 00:00:00", required = true),
            @Parameter(name = "endTime", description = "2023-11-01 00:00:00", required = true)
    })
    public CommonResult<CenterOrderTrendVO> overviewEventTrends(@RequestParam("dateType") String dateType, @RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime) {
        // 事件趋势统计
        CenterOrderTrendVO result = centerOrderService.overviewEventTrends(dateType, startTime, endTime);
        return CommonResult.success(result);
    }

    @Operation(summary = "事件统计-事件处理状态/事件类型分析")
    @GetMapping("/overview-event-type-status")
    public CommonResult<List<Map<String, Object>>> overviewEventTypeStatus(@Valid CenterOrderTypeCountReqVO centerOrderTypeCountReqVO) {
        try {
            DictDataReqDTO queryDTO = new DictDataReqDTO();
            if (Objects.equals(EventCountTypeEnum.EVENT_ANALYSIS.getValue(), centerOrderTypeCountReqVO.getCountType())) {
                queryDTO.setDictType(DictTypeEnum.EVENT_TYPE.getValue());
            } else if (Objects.equals(EventCountTypeEnum.EVENT_PROCESSING_STATUS.getValue(), centerOrderTypeCountReqVO.getCountType()))  {
                queryDTO.setDictType(DictTypeEnum.EVENT_STATUS.getValue());
            }
            CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
            if (dictList.isSuccess()) {
                List<Map<String, Object>> result = new ArrayList<>();
                //统计类型/状态
                if (Objects.equals(EventCountTypeEnum.EVENT_ANALYSIS.getValue(), centerOrderTypeCountReqVO.getCountType())) {
                    result = centerOrderService.statisticsEventTypeByDate(null, centerOrderTypeCountReqVO.getStartTime(), centerOrderTypeCountReqVO.getEndTime(), null);
                } else if (Objects.equals(EventCountTypeEnum.EVENT_PROCESSING_STATUS.getValue(), centerOrderTypeCountReqVO.getCountType())) {
                    result = centerOrderService.statisticsEventByDate(null, centerOrderTypeCountReqVO.getStartTime(), centerOrderTypeCountReqVO.getEndTime(), centerOrderTypeCountReqVO.getEventType());
                }
                //默认值
                return CommonResult.success(addDefaultValue(result,dictList.getData()));
            }else {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"菜单字典远程调用异常!!");
            }
        } catch (Exception e) {
            log.error("事件统计-事件处理状态/事件类型统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @Operation(summary = "事件统计-事件发起部门排名")
    @GetMapping("/overview-event-top")
    @Parameters({
            @Parameter(name = "dateType", description = "year/month/week/day", required = true),
            @Parameter(name = "startTime", description = "2023-11-01 00:00:00", required = true),
            @Parameter(name = "endTime", description = "2023-11-01 00:00:00", required = true),
            @Parameter(name = "eventType", description = "1")
    })
    public CommonResult<List<Map<String, Object>>> selectTotalByTimeSpanTop(@RequestParam("dateType") String dateType, @RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime, Integer eventType) {
        // 事件发起部门排名统计
        List<Map<String, Object>> result = centerOrderService.selectTotalByTimeSpanTop(dateType, startTime, endTime, eventType);
        return CommonResult.success(result);
    }

    @Operation(summary = "事件统计-新增事件left/AI告警事件middle/隐患处理事件right")
    @GetMapping("/overview-event-head-left")
    @Parameters({
            @Parameter(name = "dateType", description = "year/month/week/day", required = true),
            @Parameter(name = "eventType", description = "逗号分隔开", required = true)
    })
    public CommonResult<CenterOrderTopVO> overviewEventTopLeftRight(@RequestParam("dateType") String dateType, @RequestParam("eventType") String eventType) {
        // 事件趋势统计
        CenterOrderTopVO result = centerOrderService.overviewEventTop(dateType, null,eventType);
        return CommonResult.success(result);
    }

    @Operation(summary = "事件统计-未处理事件left/处理中事件middle/已处理事件right")
    @GetMapping("/overview-event-head-middle")
    @Parameters({
            @Parameter(name = "dateType", description = "year/month/week/day", required = true),
            @Parameter(name = "status", description = "0,1,2", required = true)
    })
    public CommonResult<CenterOrderTopVO> overviewEventTopMiddle(@RequestParam("dateType") String dateType, @RequestParam("status") String status) {
        // 事件趋势统计
        CenterOrderTopVO result = centerOrderService.overviewEventTop(dateType,  status, null);
        return CommonResult.success(result);
    }

    @Operation(summary = "查询事件与业务接口")
    @GetMapping("/event-business")
    @Parameters({
            @Parameter(name = "id", description = "1", required = true)
    })
    public CommonResult<Object> eventBusinessFind(@RequestParam("id") String id){
        // 事件趋势统计
        Object result = centerOrderService.eventBusinessFind(id);
        return CommonResult.success(result);
    }

}
