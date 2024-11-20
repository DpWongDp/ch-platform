package com.sn.platform.module.security.controller.admin.trafficrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.echarts.SimpleEcharts;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordRespVO;
import com.sn.platform.module.security.convert.carrecord.CarRecordConvert;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import com.sn.platform.module.security.enums.security.DictTypeEnum;
import com.sn.platform.module.security.service.carrecord.CarRecordService;
import com.sn.platform.module.security.service.carrecord.ParkingSituationService;
import com.sn.platform.module.security.service.trafficrecord.TrafficRecordService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/10/24 16:14
 */

@Tag(name = "安全管理 - 通行记录统计")
@RestController
@RequestMapping("/security/traffic-analysis")
@Validated
@Slf4j
public class TrafficAnalysisController {
    @Resource
    private TrafficRecordService trafficRecordService;

    @Resource
    private CarRecordService carRecordService;

    @Resource
    private ParkingSituationService parkingSituationService;
    @Resource
    private DictDataApi dictDataApi;

    @GetMapping("/getPersonTrafficByDateType")
    @Operation(summary = "根据时间类型人流量统计(进/出人口总数)")
    @Parameter(name = "dateType", description = "day/week/month", required = true)
    public CommonResult<List<Map<String, Object>>> getPersonTrafficByDateType(@RequestParam String dateType) {
        try {
            List<Map<String, Object>> personTrafficByDay = null;
            if ("day".equals(dateType)){
                personTrafficByDay = trafficRecordService.getPersonTrafficByDay();
            }
            if ("week".equals(dateType)){
                personTrafficByDay = trafficRecordService.getPersonTrafficByWeek();
            }
            if ("month".equals(dateType)){
                personTrafficByDay = trafficRecordService.getPersonTrafficByMonth();
            }
            return success(personTrafficByDay);
        } catch (Exception e) {
            log.error("每日人流量统计失败", e);
            return error(500,e.getMessage());
        }
    }

    @GetMapping("/getTrafficRecordByPassTypePastTwelveMonth")
    @Operation(summary = "近一年度人流量统计(进/出人口总数)")
    public CommonResult<SimpleEcharts> getTrafficRecordByPassTypePastTwelveMonth() {
        try {
            //todo mapper未筛选门口道闸设备-因为还不知道是按配置区域还是配置产品筛选
            SimpleEcharts simpleEcharts = trafficRecordService.countByPassTypePastTwelveMonth();
            return success(simpleEcharts);
        } catch (Exception e) {
            log.error("年度人流量统计失败", e);
            return error(500,e.getMessage());
        }
    }

    @GetMapping("/getTrafficStatisticsByTime")
    @Operation(summary = "根据时间区间统计人流量")
    @Parameter(name = "params", description = "传入startTime与endTime格式2023-11-28 18:01:35", required = true)
    public CommonResult<List<Map<String, Object>>> getTrafficStatisticsByTime(@RequestParam Map<String, Object> params) {
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.IN_AND_OUT_TYPE.getValue());
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        if (dictList.isSuccess()) {
            List<Map<String, Object>> result = trafficRecordService.countTrafficStatisticsByTime(params);
            return CommonResult.success(addDefaultValue(result,dictList.getData()));
        }else {
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"菜单字典远程调用异常!!");
        }
    }

    private List<Map<String, Object>> addDefaultValue(List<Map<String, Object>> list, List<DictDataRespDTO> dictDataRespDTOS) {
        List<Map<String, Object>> re = new ArrayList<>();
        List<String> listMapKey=list.stream().map(map -> map.get("name").toString()).collect(Collectors.toList());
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

    @Operation(summary = "近24小时车流趋势-根据时间类型车流量统计(进/出车辆总数)")
    @Parameters({
            @Parameter(name = "dateType", description = "时间类型（day，week，month）")
    })
    @GetMapping("/getCarTrafficByDateType")
    public CommonResult<List<Map<String, Object>>> getCarTrafficByDateType(@RequestParam String dateType) {
        try {
            List<Map<String, Object>> resultBean = parkingSituationService.getCarTrafficByDateType(dateType);
            return success(resultBean);
        } catch (Exception e) {
            log.error("根据时间类型车流量统计(进/出车辆总数)", e);
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Operation(summary = "厂区车位统计-统计在场车辆")
    @GetMapping("/countCar")
    public CommonResult<List<Map<String, Object>>> countCar() {
        try {
            return success(parkingSituationService.countCar());
        } catch (Exception e) {
            log.error("车辆统计", e);
            return CommonResult.error(500, e.getMessage());
        }
    }
    // 车辆通行记录
    @Operation(summary ="按时间获取车辆进出场记录(固定条数30条)")
    @GetMapping("/findCarListByToday")
    @Parameters({
            @Parameter(name = "startTime", description = "到访时间"),
            @Parameter(name = "endTime", description = "离开时间"),
    })
    public CommonResult<List<CarRecordRespVO>> getAllByTime(String startTime, String endTime) {
        try {
            CarRecordPageReqVO pageModel = new CarRecordPageReqVO();
            pageModel.setPageNo(1);
            pageModel.setPageSize(30);
            PageResult<CarRecordDO> pageResult = carRecordService.getCarRecordPage(pageModel);
            return CommonResult.success(CarRecordConvert.INSTANCE.convertList(pageResult.getList()));
        } catch (Exception e) {
            log.error("按时间获取车辆进出场记录失败: [{}-{}], [{}]", startTime, endTime, e.getLocalizedMessage(), e);
            return CommonResult.error(500, e.getLocalizedMessage());
        }
    }

}
