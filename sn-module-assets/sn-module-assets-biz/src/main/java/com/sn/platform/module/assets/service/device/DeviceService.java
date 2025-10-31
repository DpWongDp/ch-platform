package com.sn.platform.module.assets.service.device;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.dto.DeviceCategoryDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceOfflineStatusDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatusBimDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmFaultTypeRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmPointRunCountRespVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryRespVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import jakarta.validation.Valid;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 设备信息 Service 接口
 *
 * @author lidongming
 */
public interface DeviceService {

    /**
     * 创建设备信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDevice(@Valid DeviceCreateReqVO createReqVO) throws Exception;

    /**
     * 更新设备信息
     *
     * @param updateReqVO 更新信息
     */
    String updateDevice(@Valid DeviceUpdateReqVO updateReqVO) throws Exception;

    /**
     * 更新设备信息
     * 只更新设备信息，不做其他处理
     * @param deviceDO 设备信息
     */
    void updateDevice(DeviceDO deviceDO);


    void updateDeviceOlineOffline(DeviceDO deviceDO);

    /**
     * 删除设备信息
     *
     * @param id 编号
     */
    void deleteDevice(String id);

    /**
    * 批量删除设备信息
    * @param ids ids
    */
    void deleteBatchDevice(Set<String> ids);

    /**
     * 获得设备信息
     *
     * @param id 编号
     * @return 设备信息
     */
    DeviceDO getDeviceById(String id);


    /**
     * 获得设备信息
     *
     * @param deviceCode 编号
     * @return 设备信息
     */
    DeviceDO getDeviceByCode(String deviceCode);

    /**
     * 获得设备信息列表
     *
     * @param ids 编号
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceList(Collection<String> ids);

    /**
     * 获得设备信息分页
     *
     * @param pageReqVO 分页查询
     * @return 设备信息分页
     */
    PageResult<DeviceDO> getDevicePage(DevicePageReqVO pageReqVO);

    /**
     * 获得设备信息分页
     *
     * @param pageReqVO 分页查询
     * @return 设备信息分页
     */
    PageResult<DeviceRespVO> getDeviceWithCategoryPage(DevicePageReqVO pageReqVO);

    /**
     * 根据区域获取设备信息列表
     * 查出当前区域及其子区域下绑定的设备列表
     * @param pageReqVO 包含区域id
     * @return 设备信息列表
     */
    PageResult<DeviceRespVO> getDeviceListBatch(DevicePageReqVO pageReqVO);

    /**
     * 获得设备信息列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceList(DeviceExportReqVO exportReqVO);

    /**
     * 根据产品id获得产品下的所有设备
     *
     * @param Id 产品id
     * @param productCategory 产品类别编码
     * @param productIds 产品id
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceList(String Id, String productCategory, String productIds);

    /**
     * 根据空间ID获取所有设备
     * @param spaceId 空间id
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceListBySpace(Long spaceId);

    /**
     * 批量新增
     * */
    int insertBatch(List<DeviceDO> devices);

    /**
    * 查询分类在线离线情况
    * @param vo 入参
    * @return {@link DeviceProductCategoryRespVO}
    * @author ZHH
    */
    DeviceProductCategoryRespVO analysisSecuritySituation(DeviceRunOverviewVO vo);

    /**
    *
    * @param page 分页参数
    * @param deviceReqDTO 设备信息
    * @return {@link DeviceDO}
    * @author ZHH
    */
    IPage<DeviceDO> selectPageBySpace(IPage<DeviceDO> page, SpaceDevicePageReqDTO deviceReqDTO);
    /**
     *
     * @param
     * @param spaceDevicePageReqDTO 查询条件
     * @return {@link DeviceDO}
     * @author ZHH
     */
    List<DeviceDO> selectListBySpace(SpaceDevicePageReqDTO spaceDevicePageReqDTO);
    /**
     * 批量更新
     * */
    void updateBatch(List<DeviceDO> devices);

    /**
     * 获得生产工艺设备信息列表
     *
     * @param exportReqVO 查询条件
     * @return 设备信息列表
     */
    List<DeviceCarbonRespVO> getDeviceListOnRate(DeviceExportReqVO exportReqVO);
    /**
     * 获得生产工艺设备信息分页
     *
     * @param pageVO 查询条件
     * @return 设备信息列表
     */
    PageResult<DeviceCarbonRespVO> getDevicePageOnRate(DevicePageReqVO pageVO);

    /**
    * 设备运行概览
    * @param vo 入参
    * @return {@link EventAlarmPointRunCountRespVO}
    * @author ZHH
    */
    EventAlarmPointRunCountRespVO pointRoomDeviceRunStatistics(DeviceRunOverviewVO vo);
    /**
     *
     * @param
     * @return {@link  List<Map<String,Object>>}
     * @author
     */
    List<DeviceProductCountRespVO> getProductDeviceCount(String categoryCode);

    /**
     * 获得生产工艺设备信息分页
     *
     * @param pageVO 查询条件
     * @return 设备信息列表
     */
    PageResult<DeviceDO> getDevicePageOnCategoryCode(DevicePageReqVO pageVO);
    /**
     * 告警故障分析
     *
     * @param pageVO 查询条件
     * @return 设备信息列表
     */
    PageResult<DeviceFaultAnalysisRespVO> getProductDeviceFaultAnalysis(DevicePageReqVO pageVO);
    /**
     * 告警故障分析
     *
     * @param categoryCode 查询类型code
     * @return 设备信息列表
     */
    ProductDeviceAlarmAnalysisRespVO getProductDeviceAlarmAnalysis(String categoryCode);
     /**
     * 告警故障类型(top10)
     *
     * @param type 查询类型(1.故障，2.告警)
     *@param categoryCode 产品类型
     * @return 类型
     */
    List<EventAlarmFaultTypeRespVO> getProductDeviceAlarmFaultType(Integer type, String categoryCode);
    /**
     * 今日运行概览
     *
     * @param categoryCode
     * @return 类型
     */
    ProductDeviceRunRespVO getProductDeviceRunOverview(String categoryCode);
    /**
     * 运行检测
     *
     * @param pageVO
     * @return 类型
     */
    DeviceOperationMonitoringnRespVO getProductDeviceOperationMonitoringn( DevicePageReqVO pageVO);
    /**
     * 近一个月的统计
     *
     * @param categoryCode
     * @return 类型
     */
    List<DeviceOperationPastMonthRespVO> getProductDeviceOperationPastMonth(String categoryCode);
    /**
     * 车间设备设备运行统计
     *
     * @param
     * @return 类型
     */
    List<DeviceProductCountRespVO> getEquipmentRunOverview(String categoryCode);
    /**
     * 车间设备设备运行统计
     *
     * @param
     * @return 类型
     */
    List<EquipmentOperationMonitoringnRespVO> getEquipmentOperationMonitoringn(String categoryCode);
    /**
     * 告警故障分析
     *
     * @param
     * @return 类型
     */
    List<EquipmentOperationMonitoringnRespVO> getEquipmentAlarmFaultAnalysis(Integer type,String categoryCode);
    /**
     * 重点设备房(环境监测)分页
     *
     * @param
     * @return 重点设备房
     */
    PageResult<DevicePointRoomRespVO> pointRoomPage( SpacePageReqVO devicePointRoomReqVO);
    /**
     * 重点设备房(环境监测)列表
     *
     * @param
     * @return 重点设备房
     */
    List<SpaceRespVO> pointRoomList(@Valid String spaceCode);
    /**
     * 今日运行概览(BIM)
     *
     * @param categoryCode
     * @return 类型
     */
    ProductDeviceRunBimRespVO getBIMProductDeviceRunOverview(String categoryCode);
    /**
     * 根据spaceId获取设备数量(BIM)
     *
     * @param categoryCode
     * @return 类型
     */
    List<Map<String, Object>> getBIMCount(String categoryCode);


    /**
    * 更新二维码
    * @param id
    * @author ZHH
    */
    void updateQrCode(String id) throws Exception;

    /**
     *
     * @param page 分页参数
     * @param deviceReqDTO 设备信息
     * @return {@link DeviceDO}
     * @author lg
     */
    IPage<DeviceDO> selectDeviceListByProductCategoryCode(IPage<DeviceDO> page, DevicePageReqVO deviceReqDTO);

    /**
     * 获取 baseMapper
     */
    BaseMapperX<DeviceDO> getBaseMapper();

    /**
     * 通过产品分类编码查找设备信息
     * @param productCategoryCode 产品分类编码
     * @return 设备信息
     */
    List<DeviceDO> getDeviceListByCategoryCode(String productCategoryCode);

    /**
     * 通过产品编码查找设备信息
     * @param productCode 产品编码
     * @return 设备信息
     */
    List<DeviceDO> getDeviceListByProductCode(String productCode);

    /**
     * 通过设备id和物模型key查找设备物模型信息
     * @param deviceMetaReqVO 包含设备id和物模型key，如物模型key为null，则查询所有物模型信息
     * @return
     */
    List<DeviceMetaVO> getDeviceMetaList(DeviceMetaReqVO deviceMetaReqVO);

    /**
     * 通过设备id和物模型key查找设备物模型信息(从redis拿)
     * @param deviceMetaReqVO 包含设备id和物模型key，如物模型key为null，则查询所有物模型信息
     * @return
     */
    List<DeviceMetaVO> getDeviceMetaListFromRedis(DeviceMetaReqVO deviceMetaReqVO);

    /**
     * 低碳工厂-报修获取设备
     */
    PageResult<DeviceRespVO> getRepairDeviceDataPage(RepairDevicePageReqVO reqVO);

    /**
     * 统计设备各状态总数
     * 目前只统计【设备总数】、【在线数】、【离线数】-- 2024.09.26
     * @param pageReqVO 过滤条件（区域或产品）
     * @return
     */
    DeviceStatisticsRespVO countDeviceState(DevicePageReqVO pageReqVO);

    /**
     * 根据第三方标识获取设备用户信息
     * @param thingId 第三方标识
     * @return 设备用户信息
     */
    DeviceUserRespVO getDeviceUser(String thingId);

    /**
     * 获取多租户设备
     * 需要查出当前租户及其子租户的设备
     * @param reqVO 主要包含租户id和产品分类code
     * @return 设备分页结果
     */
    PageResult<DeviceRespVO> getDeviceByTenantPage(DevicePageReqVO reqVO);

    /**
     * 查询产品分类信息
     * @param deviceId 设备ID
     * @return {@link ProductCategoryRespVO} 产品分类信息
     */
    ProductCategoryRespVO getProductCategory(String deviceId);

    /**
     * 根据设备编码获取视频流
     *
     * @param thirdId 设备三方ID
     * @return List 设备物模型属性
     */
    String getVideoUrlByDeviceCode(String thirdId);

    /**
     * 根据第三方标识获取设备信息（缓存到Redis）
     * 注意：如果后面有更新则一定要删除缓存
     * @param thirdId 第三方标识
     * @return 设备信息
     */
    DeviceDO getDeviceByThirdId(String thirdId);

    /**
     * 根据空间ID和类别代码返回符合条件的设备集合，并统计设备状态（在线、离线、故障）。
     *
     * @param spaceId 设备所属的空间ID
     * @param categoryCode 产品类别的类别代码
     * @return 返回设备状态统计和设备信息的DTO对象
     */
    DeviceStatusBimDTO getDevicesBySpaceIdAndCategoryCode(Long spaceId, String categoryCode);


    /**
     * 离线设备分页
     *
     * @param categoryCode 分类编码
     * @param pageNum 页码
     * @param pageSize 显示条数
     * @return 重点设备房
     */
    PageResult<DeviceOfflineStatusDTO> getOfflineDevicePage(String categoryCode, Integer pageNum, Integer pageSize);

    /**
     * 更新设备信息
     * 只更新设备信息，不做其他处理
     * @param deviceCodeList 设备编码集合
     * @param state 设备状态
     */
    void updateDeviceStateByDeviceCode(List<String> deviceCodeList, List<String> state);

    /**
     * 获取设备信息
     * @param id 设备ID
     * @return 设备信息
     */
    DeviceRespVO getDeviceVo(String id);

    /**
     * 查询设备产品分类列表
     */
    List<DeviceCategoryDTO> deviceCategory(List<Long> deviceIds, List<String> systemCategoryName);

}
