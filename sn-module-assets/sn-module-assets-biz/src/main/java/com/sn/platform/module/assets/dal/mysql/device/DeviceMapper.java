package com.sn.platform.module.assets.dal.mysql.device;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.dto.*;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationPageVO;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.devicevideorelation.DeviceVideoRelationDO;
import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 设备信息 Mapper
 *
 * @author lidongming
 */
@Mapper
public interface DeviceMapper extends BaseMapperX<DeviceDO> {

    default PageResult<DeviceDO> selectPage(DevicePageReqVO reqVO) {
        IPage<DeviceDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        selectPageSql(page, reqVO);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    default PageResult<DeviceRespVO> selectWithCategoryPageSql(DevicePageReqVO reqVO) {
        IPage<DeviceRespVO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        selectWithCategoryPageSql(page, reqVO);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    /**
     * 通过空间id和产品分类编号查询设备信息
     * @param reqVO
     * @return
     */
    default PageResult<DeviceBatchPageVO> selectBatchPage(DeviceBatchPageReqVO reqVO){
        IPage<DeviceBatchPageVO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        selectBatchPage(page,reqVO);
        return new PageResult<>(page.getRecords(),page.getTotal());
    }

    default List<DeviceDO> selectList(DeviceExportReqVO reqVO) {
        return selectListSql(reqVO);
    }

    /**
     * 通过空间id获取设备列表
     * @param spaceId 空间ID
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceListBySpace(@Param("spaceId") Long spaceId);

    /**
     * 通过空间id获取设备列表(递归获取)
     * @param spaceId 空间ID
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceListBySpaceWithChild(@Param("spaceId") String spaceId);


    /**
     * 通过空间id获取设备列表
     * @param spaceId 空间ID
     * @return 设备信息列表
     */
    List<DeviceDO> getDeviceListBySpaceAndProduct(@Param("spaceId") String spaceId, @Param("categoryCode") String categoryCode, @Param("productIds") String productIds);
    /**
     * 分页查询设备
     * @param page 分页参数
     * @param reqVO 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    IPage<DeviceDO> selectPageSql(IPage<DeviceDO> page, @Param("reqVO") DevicePageReqVO reqVO);

    /**
     * 分页查询设备
     * @param page 分页参数
     * @param reqVO 请求参数
     * @return {@link IPage<DeviceDO>}
     */
    IPage<DeviceRespVO> selectWithCategoryPageSql(IPage<DeviceRespVO> page, @Param("reqVO") DevicePageReqVO reqVO);

    /**
     * 根据空间id集合和产品分类查询设备信息
     * @param page 空间id集合 产品分类
     * @param reqVO 请求参数
     * @return
     */
    IPage<DeviceBatchPageVO> selectBatchPage(IPage<DeviceBatchPageVO> page, @Param("reqVO") DeviceBatchPageReqVO reqVO);

    /**
     * 分页获取非视频监控设备列表
     * @param page 分页信息
     * @param reqVO 入参
     * @return 结果
     */
    IPage<DeviceVideoRelationRespVO> selectNotVideoPage(IPage<DeviceVideoRelationDO> page, @Param("reqVO") DeviceVideoRelationPageVO reqVO);

    /**
     * 查询设备列表
     * @param reqVO 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    List<DeviceDO> selectListSql(@Param("reqVO") DeviceExportReqVO reqVO);
    /**
     * 查询分类在线离线情况
     * @param vo 入参
     * @return {@link DeviceProductCategoryRespVO}
     * @author ZHH
     */
    DeviceProductCategoryRespVO analysisSecuritySituation(@Param("vo") DeviceRunOverviewVO vo);

    /**
     * 根据位置id和产品code查询设备
     * @param page 分页参数
     * @param deviceReqDTO 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    IPage<DeviceDO> selectPageBySpace(IPage<DeviceDO> page, @Param("reqVO") SpaceDevicePageReqDTO deviceReqDTO);
    /**
     * 根据位置id和产品code查询设备
     * @param deviceReqDTO 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    List<DeviceDO> selectListBySpace(@Param("reqVO") SpaceDevicePageReqDTO deviceReqDTO);
    /**
     * 根据产品分类id查询所有的设备数量
     * @return {@link IPage<DeviceDO>}
     * @author LG
     */
    Long selectProductDeviceCount(@Param("categoryId") Long categoryId);
    /**
     * 根据产品分类code和分页查询设备
     * @param page 分页参数
     * @param pageVO 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    IPage<DeviceDO> selectDevicePageOnCategoryCode(IPage<DeviceDO> page,@Param("reqVO")DevicePageReqVO pageVO);
    /**
     * 根据产品分类code和分页查询设备
     * @param CategoryCode 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    List<DeviceDO> selectDeviceListOnCategoryCode(@Param("categoryCodes") String CategoryCode);

    /**
     * 通过产品分类编码 code 查询设备
     * @param productCategoryCode 产品分类编码 code
     * @return 设备信息
     */
    List<DeviceDO> selectDeviceListByCategoryCode(@Param("categoryCode")String productCategoryCode);

    /**
     * 通过产品编码 code 查询设备
     * @param productCode 产品编码 code
     * @return 设备信息
     */
    List<DeviceDO> selectDeviceListByProductCode(@Param("productCode") String productCode);

    List<Map<String, Object>> getBIMCount(@Param("categoryCode")String productCategoryCode);
    /**
     * 根据产品分类code和分页查询设备
     * @param page 分页参数
     * @param name 请求参数
     * @return {@link IPage<DeviceDO>}
     * @author ZHH
     */
    IPage<DeviceDO> selectRepairDeviceDataPage(IPage<DeviceDO> page,@Param("deviceName")String name);

    /**
     * 统计设备各状态数
     * 目前只统计【设备总数】、【在线数】、【离线数】--2024.09.26
     * @param reqVO 请求参数
     * @return
     */
    DeviceStatisticsRespVO countDeviceState(@Param("reqVO") DeviceBatchPageReqVO reqVO);

    /**
     * 根据产品code统计设备在现数和总数
     * @return 统计结果(按产品分类分组)
     */
    List<DeviceStatisticsResultDTO> countStatusTotal();

    List<DeviceDO> getDeviceListBySpaceAndProductCategory(@Param("spaceId") Long spaceId, @Param("code") String categoryCode);

    /**
     * 根据产品类型编号更新状态
     * @param state 状态
     * @param categoryCodeList 产品类型编号
     * @return 结果
     */
    Long updateDeviceStateByCategoryCode(@Param(value = "state") String state,
                                         @Param(value = "categoryCodeList") List<String> categoryCodeList);

    /**
     * 根据产品类型编号查询
     * @param categoryCodeList 产品类型编号
     * @return 结果
     */
    List<String> getDeviceIdsByCategoryCode(@Param(value = "categoryCodeList") List<String> categoryCodeList);

    List<DeviceBimStatusDTO> countDeviceStateByTenantIdAndCategoryCode(@Param(value = "tenantId") String tenantId,
                                                                       @Param(value = "productCodes") List<String> productCodes);

    /**
     * 按产品分类统计设备在线率
     * @return 各产品分类的设备在线率(降序排)
     */
    List<DeviceOnlineRateRespDTO> countDeviceOnlineRate();

    /**
     * 统计每个子系统下设备的在线离线数
     * @return 每个子系统下设备的在线离线数
     */
    List<DeviceSubSystemRespDTO> countDeviceBySubSystem();

    /**
     * 通过空间id获取设备列表
     * @param spaceId 空间ID
     * @return 设备信息列表
     */
    List<DeviceDO> getVideoListBySpaceId(@Param(value = "spaceId") String spaceId);

    /**
     * 根据分类ID，查询离线设备
     * @param categoryCode 分类编码 categoryCode
     * @return 设备信息
     */
    IPage<DeviceOfflineStatusDTO> selectOfflineByCategoryCode(IPage<DeviceDO> page, @Param("categoryCode") String categoryCode, @Param("tenantId") Long tenantId);

    /**
     * 设置 group_concat_max_len 参数
     */
    void setGroupConcatMaxLen();

    /**
     * 根据设备编号更新设备在离线状态
     */
    Long updateStateByDeviceCode(@Param(value = "deviceCodeList") List<String> deviceCodeList, @Param(value = "state") List<String> state);

    /**
     * 查询设备分类
     *
     * @param systemCategoryName 系统分类名称
     * @return 设备分类
     */
    List<DeviceCategoryDTO> deviceCategory(@Param(value = "deviceIds") List<Long> deviceIds, @Param(value = "systemCategoryName") List<String> systemCategoryName);
}
