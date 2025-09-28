package com.sn.platform.module.assets.api.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.dto.*;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * @author lidongming
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 设备")
public interface DeviceApi {

    String PREFIX = ApiConstants.PREFIX + "/device";

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "获得设备信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    CommonResult<DeviceRespDTO> getDevice(@RequestParam("id") String id);

    @GetMapping(PREFIX + "/analysisSecuritySituation")
    @Operation(summary = "统计各类设备在离线设备数")
    @Parameters({
            @Parameter(name = "productCategory", description = "产品分类编码", required = true, example = "1,2,3")
    })
    CommonResult<List<DeviceProductCategoryRespDTO>> analysisSecuritySituation(@RequestParam("productCategory") String productCategory);

    @PostMapping(PREFIX + "/getByDeviceCode")
    @Operation(summary = "获得设备信息设备编码")
    CommonResult<DeviceRespDTO> getByDeviceCode(@RequestBody DeviceQueryRespDTO queryRespDTO);

    @GetMapping(PREFIX + "/getByThirdId")
    @Operation(summary = "获得设备信息设备第三方标识")
    CommonResult<DeviceRespDTO> getByThirdId(@RequestParam("thirdId") String thirdId);

    @PostMapping(PREFIX + "/get-device-page")
    @Operation(summary = "根据空间id和产品id查询设备分页列表")
    CommonResult<PageResult<DeviceRespDTO>> getDeviceTreePage(@RequestBody SpaceDevicePageReqDTO spaceDevicePageReqDTO);

    @PostMapping(PREFIX + "/get-device-List")
    @Operation(summary = "根据空间id和产品id查询设备列表")
    CommonResult<List<DeviceRespDTO>> getDeviceTreeList(@RequestBody SpaceDevicePageReqDTO spaceDevicePageReqDTO);

    @GetMapping(PREFIX + "/get-space")
    @Operation(summary = "根据空间id和产品id查询空间信息")
    CommonResult<DeviceRespDTO> getSpace(@RequestParam("id") String id);

    @GetMapping(PREFIX + "/get-space-by-spaceCode")
    @Operation(summary = "根据空间编号查询空间信息")
    CommonResult<DeviceRespDTO> getSpaceByCode(@RequestParam("spaceCode") String spaceCode);

    @PostMapping(PREFIX + "/get-device-page-by-productCategoryCode")
    @Operation(summary = "根据产品分类code查询设备分页列表")
    CommonResult<PageResult<DeviceRespDTO>> getDeviceTreebyProductCategoryCode(@RequestBody SpaceDevicePageReqDTO spaceDevicePageReqDTO);

    @GetMapping(PREFIX + "/product/get-simple")
    @Operation(summary = "根据产品ID获取简要信息")
    CommonResult<ProductSimpleInfoDTO> getProductInfo(@RequestParam("id") String productId);

    @GetMapping(PREFIX + "/device/run/static")
    @Operation(summary = "根据设备code获取运行参数")
    CommonResult<DeviceModelHisStatisticDTO>  getDeviceRunStatic(@RequestParam("deviceCode") String deviceCode, @RequestParam("modelType") String modelType);

    @PostMapping(PREFIX + "/device/run/static/parking")
    @Operation(summary = "根据设备code获取运行参数")
    CommonResult<Map<String, Object>> analysisDeviceRunByStatus(@RequestBody DeviceParkingReqDTO deviceParkingReqDTO);

    @PostMapping(PREFIX + "/process/progress/overview")
    @Operation(summary = "生产进度总览")
    CommonResult<List<BigDecimal>> getProcessProgressOverview(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);

    @PostMapping(PREFIX + "/process/plan")
    @Operation(summary = "工艺计划")
    CommonResult<List<DeviceProductProcessCountRespDTO>> getProcessPlan(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);

    @PostMapping(PREFIX + "/six/month/process/plan")
    @Operation(summary = "近六月生产计划")
    CommonResult<List<DeviceBimStatisticsFinishRespDTO>> getSixMonthProcessPlan(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);


    @PostMapping(PREFIX + "/this/week/process/progress")
    @Operation(summary = "本周生产进度")
    CommonResult<List<DeviceBimStatisticsRespDTO>> getThisWeekProcessProgress(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);

    @PostMapping(PREFIX + "/this/week/volume/finish")
    @Operation(summary = "本周物量完成率")
    CommonResult<List<DeviceProductQualityRespDTO>> getWeekVolumeRate(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);


    @PostMapping(PREFIX + "/this/week/process/plan")
    @Operation(summary = "本周生产计划")
    CommonResult<List<DeviceProductProcessThisWeekRespDTO>> getThisWeekProductPlan(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);


    @PostMapping(PREFIX + "/process/progress/device")
    @Operation(summary = "具体生产工艺-设备运行态势")
    CommonResult<List<DeviceBimStatisticsRespDTO>> getDetailProcessProgress(@RequestBody BimProductProcessReqDTO bimProductProcessReqDTO);


    @GetMapping(PREFIX + "/update/parking/status")
    @Operation(summary = "更新车位状态")
    CommonResult<Boolean> updateParkingStatus(int i);

    @PostMapping(PREFIX + "/getDeviceMetadataByDeviceCode")
    @Operation(summary = "获得设备信息属性")
    CommonResult<Map<String,String>> getDeviceMetadataByDeviceCode(@RequestBody DeviceQueryRespDTO queryRespDTO);


    @PostMapping(PREFIX + "/getProductPlan")
    @Operation(summary = "获得设备生产计划")
    CommonResult<List<DeviceProductPlanRespDTO>> getProductPlan(@RequestParam(value = "deviceCode")String deviceCode);


    @GetMapping(PREFIX + "/product/get-simple-list")
    @Operation(summary = "根据产品Codes获取简要信息")
    CommonResult<List<ProductSimpleInfoDTO>> getProductListByCode(@RequestParam(value = "productCodes", required = false) String productCodes);

    @GetMapping(PREFIX + "/weather/record")
    @Operation(summary = "获取气象记录最新值")
    CommonResult<List<LatestWeatherStation>> getWeatherRecord();


    @PostMapping(PREFIX + "/product-info/_query")
    @Operation(summary = "通过设备ID获取产品信息")
    CommonResult<List<DeviceProductInfoDTO>> getProductInfoByDeviceIds(
            @NotNull(message = "deviceIds 不允许为空") @RequestBody Collection<String> deviceIds);


    @GetMapping(PREFIX + "/count/device/status")
    @Operation(summary = "根据产品Codes获取设备状态统计信息")
    CommonResult<DeviceStatusDTO> countDeviceStatus(@RequestParam("productCodes") String productCode);


    @PostMapping(PREFIX + "/get/device/list")
    @Operation(summary = "查询设备列表")
    CommonResult<List<DeviceRespDTO>> getDeviceList(@RequestBody DeviceQueryRespDTO queryRespDTO);


    @PostMapping(PREFIX + "/get/device/up/down/log")
    @Operation(summary = "查询启停日志")
    CommonResult<List<DeviceRunLogsDTO>> getUpDownRecord(@RequestBody DeviceQueryRespDTO queryRespDTO);

    @PostMapping(PREFIX + "/device-info/query")
    @Operation(summary = "通过设备ID集合获取设备信息")
    CommonResult<List<DeviceRespDTO>> getDeviceListByIds(@NotNull(message = "deviceIds 不允许为空") @RequestBody Collection<String> deviceIds);

    @PostMapping(PREFIX + "/batch/page")
    @Operation(summary = "查询会议室系统设备列表")
    CommonResult<PageResult<DeviceRespDTO>> getDeviceListBatch(@RequestBody DevicePageReqDTO pageVO);

    @PostMapping(PREFIX + "/count-device-state")
    @Operation(summary = "查询会议室系统统计数量")
    CommonResult<DeviceStatisticsRespDTO> countDeviceState(@RequestBody DevicePageReqDTO pageVO);

    @PostMapping(PREFIX + "/get/thirdId")
    @Operation(summary = "根据设备第三方id获取设备信息(包括空间信息)-忽略租户")
    CommonResult<DeviceRespDTO> getByThirdId(@RequestBody DeviceQueryRespDTO queryRespDTO);

    @PostMapping(PREFIX + "/get/multi")
    @Operation(summary = "获取当前租户及其子租户的所有设备信息")
    CommonResult<List<DeviceRespDTO>> getMultiDeviceList(@RequestBody String categoryCode);

    /**
     * 获取最新物模型属性(从统一管理平台获取)
     * @param deviceCode 设备编号
     * @return List<Map<String, Object>>
     */
    @GetMapping(PREFIX + "/properties/latest/get")
    @Operation(summary = "获取最新物模型属性")
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    CommonResult<List<Map<String, Object>>> getLatestPropertiesOnJetlinks(@RequestParam("deviceCode") String deviceCode);


    /**
     * 设备反控接口(同步接口，下发到子系统并获取结果)
     *
     * @param thirdId 设备三方标识(thirdId)
     * @return {@link DeviceControlRespMessageDTO} 反控消息响应
     */
    @PostMapping(PREFIX + "/{thirdId}/function/invoke")
    @Operation(summary = "设备反控(同步)")
    @Parameter(name = "thirdId", description = "设备三方标识", required = true)
    CommonResult<DeviceControlRespMessageDTO> deviceControlSync(@PathVariable("thirdId") @NotEmpty String thirdId,
                                                                @RequestBody DeviceControlReqMessageDTO controlMessage);

    /**
     * 设备反控接口(异步接口，只下推送到 mqtt 没有结果)
     *
     * @param thirdId 设备三方标识(thirdId)
     * @return {@link DeviceControlRespMessageDTO} 反控消息响应
     */
    @PostMapping(PREFIX + "/{thirdId}/function/invoke/async")
    @Operation(summary = "设备反控(异步)")
    @Parameter(name = "thirdId", description = "设备三方标识", required = true)
    CommonResult<Boolean> deviceControlAsync(@PathVariable("thirdId") @NotEmpty String thirdId,
                                             @RequestBody DeviceControlReqMessageDTO controlMessage);

    @GetMapping(PREFIX + "/list/ignore-tenant")
    @Operation(summary = "根据产品分类code获取设备列表(忽略租户)")
    @Parameter(name = "categoryCode", description = "产品分类code",required = true)
    CommonResult<List<DeviceTenantRespDTO>> getDeviceIgnoreTenant(@RequestParam("categoryCode") String categoryCode);

    /**
     * 根据产品分类code和空间code获取设备列表(忽略租户)
     * @param categoryCode 产品分类code，不为null
     * @param spaceCode 空间code，不为null
     * @return 设备列表
     */
    @GetMapping(PREFIX + "/list/space-and-category")
    @Operation(summary = "根据产品分类code和空间code获取设备列表(忽略租户)")
    CommonResult<List<DeviceTenantRespDTO>> getDeviceListBySpaceAndCategory(@RequestParam("categoryCode") String categoryCode,
                                                                            @RequestParam("spaceCode") String spaceCode);

    @GetMapping(PREFIX + "/count/status/specified/tenant")
    @Operation(summary = "统计设备状态(租户id从入参获取)")
    CommonResult<DeviceStatisticsRespDTO> countDeviceStatusSpecifiedTenant(
            @RequestParam(value = "tenantId" ,required = false) Long tenantId);

    @GetMapping(PREFIX + "/count/status/category")
    @Operation(summary = "按产品分类统计设备状态(忽略租户)")
    CommonResult<DeviceStatusCountRespDTO> countDeviceStatusByCategory();

    @GetMapping(PREFIX + "/count/online-rate")
    @Operation(summary = "按产品分类统计设备在线率并按降序排(忽略租户)")
    CommonResult<List<DeviceOnlineRateRespDTO>> countDeviceOnlineRate();

    @Operation(summary = "根据设备id和物模型参数获取实时物模型数据")
    @PostMapping(PREFIX + "/get-real-time-meta")
    CommonResult<List<BimDeviceMetaDTO>> getRealTimeMetaData(@RequestParam(value = "deviceCode") String deviceCode);

    @Operation(summary = "根据空间id获取所属的设备信息以及在线离线故障数")
    @PostMapping(PREFIX + "/get-device-by-space")
    CommonResult<DeviceStatusBimDTO> getDeviceBySpaceAndCategoryCode(@RequestParam(value = "spaceId") Long spaceId,
                                                          @RequestParam("categoryCode") String categoryCode);

    @Operation(summary = "获取房建下，各个楼栋的设备数量，倒序排列返回")
    @PostMapping(PREFIX + "/get-devicenums-by-building")
    CommonResult<Map<String, Object>> getDeviceNumsByBuilding();

    @GetMapping(PREFIX + "/getRelation")
    CommonResult<List<DeviceVideoRelationBimDTO>> getRelation(@RequestParam(value = "deviceId") String deviceId,
                                                              @RequestParam(value = "spaceId") String spaceId);

    @GetMapping(PREFIX + "/list/productCode-ignore-tenant")
    @Operation(summary = "根据产品类型code集合获取设备列表(忽略租户)")
    @Parameter(name = "productCodeList", description = "产品类型code集合",required = true)
    CommonResult<List<DeviceTenantRespDTO>> getDeviceByProductCodeIgnoreTenant(@RequestParam("productCodeList") List<String> productCodeList);

    @Operation(summary = "根据空间id，获取空间节点下的所有设备(忽略租户)")
    @GetMapping(PREFIX + "/get-device-list-by-location")
    CommonResult<List<DeviceTenantRespDTO>> getDeviceListByLocation(@RequestParam(value = "locationId") String locationId);

    @Operation(summary = "统计各个子系统下的设备数量")
    @GetMapping(PREFIX + "/count-device-subsystem")
    CommonResult<List<DeviceSubSystemRespDTO >> countSubSystemDevice();

    @Operation(summary = "设备离线列表（BIM端使用）")
    @GetMapping(PREFIX + "/device-offline-list")
    CommonResult<PageResult<DeviceOfflineStatusDTO>> deviceOfflineList(@RequestParam(value = "categoryCode", required = false) String categoryCode,
                                                                             @RequestParam(value = "pageNum") Integer pageNum,
                                                                             @RequestParam(value = "pageSize") Integer pageSize);

    @Operation(summary = "根据设备编号更新设备状态（MQTT建立断开连接使用）")
    @GetMapping(PREFIX + "/update-device-status")
    CommonResult<String> updateDeviceStatusBatch(@RequestParam(value = "deviceCodeList") List<String> deviceCode,
                                            @RequestParam(value = "state") List<String> state);


    @Operation(summary = "查询设备产品分类列表")
    @GetMapping(PREFIX + "/deviceCategory")
    CommonResult<List<DeviceCategoryDTO>> deviceCategory(@RequestParam(value = "deviceIds") List<Long> deviceIds,
                                                 @RequestParam(value = "systemCategoryName") List<String> systemCategoryName);
}
