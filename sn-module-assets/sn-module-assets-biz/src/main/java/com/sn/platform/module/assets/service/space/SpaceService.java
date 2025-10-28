package com.sn.platform.module.assets.service.space;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.space.vo.*;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 空间信息 Service 接口
 *
 * @author lidongming
 */
public interface SpaceService {

    /**
     * 创建空间信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createSpace(@Valid SpaceCreateReqVO createReqVO);

    /**
     * 更新空间信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSpace(@Valid SpaceUpdateReqVO updateReqVO);

    /**
     * 删除空间信息
     *
     * @param id 编号
     */
    void deleteSpace(String id);

    /**
     * 批量删除空间信息
     * @param ids ids
     */
    void deleteBatchSpace(Set<String> ids);

    /**
     * 获得空间信息
     *
     * @param id 编号
     * @return 空间信息
     */
    SpaceDO getSpace(String id);

    /**
     * 获得空间信息
     *
     * @param code 区域编码
     * @return 空间信息
     */
    SpaceDO getSpaceByCode(String code);

    /**
     * 获得空间信息列表
     *
     * @param ids 编号
     * @return 空间信息列表
     */
    List<SpaceDO> getSpaceList(Collection<Long> ids);

    /**
     * 获得空间信息分页
     *
     * @param pageReqVO 分页查询
     * @return 空间信息分页
     */
    PageResult<SpaceDO> getSpacePage(SpacePageReqVO pageReqVO);

    /**
     * 获得空间信息列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 空间信息列表
     */
    List<SpaceDO> getSpaceList(SpaceExportReqVO exportReqVO);

    /**
     * 获得指定空间的所有子空间
     *
     * @param id 空间id
     * @return 子空间列表
     */
    public List<SpaceDO> getChildSpaceList(String id);

    /**
     * 获取空间列表
     * @param id 空间id
     * @return 空间列表
     */
    List<SpaceDO> getSpaceList(String id);

    /**
     * 获取空间列表，过滤掉没有设备的空间
     */
    List<SpaceDO> getSpaceList(String id, String categoryCode);

    /**
     * 获取只包含设备的空间列表
     * @param spaceId 空间id
     * @param productCode 产品编码
     * @param categoryCode 分类编码
     * @return 空间列表
     */
    List<SpaceDO> getSpaceListWithDevice(String spaceId, String productCode, String categoryCode);

    /**
     * 获取带设备的空间位置树
     * @param id 空间id
     * @param productCategoryCode 产品类别编码
     * @return 带设备的空间列表
     */
    List<SpaceDeviceDO> getSpaceDeviceTree(String id,String productCategoryCode);

    /**
     * 获得指定空间的所有子空间设备
     *
     * @param id 空间id
     * @param productCategoryCode 产品类别编码
     * @return 子空间列表
     */
    public List<SpaceDeviceDO> getChildSpaceDeviceList(String id, String productCategoryCode);

    /**
     * 获取空间列表
     * @return 空间列表
     */
    List<SpaceDO> getAllSpaceList(SpaceExportReqVO reqVO);


    /**
     * 获取带设备的空间位置树
     * @param spaceId 空间id
     * @param productCategoryCode 产品类别编码
     * @return 带设备的空间列表
     */
    List<SpaceDeviceDO> getSpaceFullDeviceTree(String spaceId,String productCategoryCode);

    /**
     * 获得指定空间的所有子空间设备
     *
     * @param id 空间id
     * @param productCategoryCode 产品类别编码
     * @return 子空间列表
     */
    List<SpaceDeviceDO> getChildSpaceFullDeviceList(String id, String productCategoryCode);

    /**
     * 按产品分类获取区域树（带设备）
     * @param id 区域父类ID
     * @param productCategoryCode 产品分类编码
     * @return 区域树（带设备）
     */
    List<SpaceTreeRespVO> getFullTreeDevice(Long id, String productCategoryCode);

    /**
     * 根据父节点ID获取空间信息
     * @param parentId 区域父类ID
     * @return 区域id集合
     */
    List<SpaceDO> getSpaceByParentId(String parentId);

    Map<String, Object> getDeviceCountByParentSpaceId(String parentId);
}
