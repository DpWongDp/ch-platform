package com.sn.platform.module.assets.dal.mysql.space;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceExportReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.convert.space.SpaceConvert;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 空间信息 Mapper
 *
 * @author lidongming
 */
@Mapper
public interface SpaceMapper extends BaseMapperX<SpaceDO> {

    default PageResult<SpaceDO> selectPage(SpacePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SpaceDO>()
                .likeIfPresent(SpaceDO::getSpaceName, reqVO.getSpaceName())
                .eqIfPresent(SpaceDO::getSpaceCode, reqVO.getSpaceCode())
                .eqIfPresent(SpaceDO::getParentId, reqVO.getParentId())
                .eqIfPresent(SpaceDO::getAreaSize, reqVO.getAreaSize())
                .eqIfPresent(SpaceDO::getHeight, reqVO.getHeight())
                .eqIfPresent(SpaceDO::getTitle, reqVO.getTitle())
                .eqIfPresent(SpaceDO::getDescription, reqVO.getDescription())
                .eqIfPresent(SpaceDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(SpaceDO::getSort, reqVO.getSort())
                .eqIfPresent(SpaceDO::getSpaceType, reqVO.getSpaceType())
                .betweenIfPresent(SpaceDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(SpaceDO::getSort));
    }

    default List<SpaceDO> selectList(SpaceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SpaceDO>()
                .likeIfPresent(SpaceDO::getSpaceName, reqVO.getSpaceName())
                .eqIfPresent(SpaceDO::getSpaceCode, reqVO.getSpaceCode())
                .eqIfPresent(SpaceDO::getParentId, reqVO.getParentId())
                .eqIfPresent(SpaceDO::getAreaSize, reqVO.getAreaSize())
                .eqIfPresent(SpaceDO::getHeight, reqVO.getHeight())
                .eqIfPresent(SpaceDO::getTitle, reqVO.getTitle())
                .eqIfPresent(SpaceDO::getDescription, reqVO.getDescription())
                .eqIfPresent(SpaceDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(SpaceDO::getSort, reqVO.getSort())
                .eqIfPresent(SpaceDO::getSpaceType, reqVO.getSpaceType())
                .betweenIfPresent(SpaceDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(SpaceDO::getSort));
    }

    default List<SpaceDO> selectListByParentId(Collection<String> parentIds) {
        return selectList(Wrappers.<SpaceDO>lambdaQuery()
                .in(SpaceDO::getParentId, parentIds).orderByAsc(SpaceDO::getSort));
    }

    default List<SpaceDeviceDO> selectSpaceDeviceListByParentId(Collection<String> parentIds) {
        return SpaceConvert.INSTANCE.convertList05(selectList(SpaceDO::getParentId, parentIds));
    }

    List<SpaceDO> selectRecursiveSpaceById(@Param(value = "id") String id);

    Map<String, Object> getDeviceCountByParentSpaceId(@Param(value = "parentSpaceId") String parentSpaceId);

    Integer getDeviceCountBySpaceCategory(@Param("spaceIds") String spaceIds, @Param("categoryCode") String categoryCode);

    List<Map<String, Object>> getDeviceCountBySpaceCategoryList(@Param("spaceIds") String spaceIds, @Param("categoryCodes") Set<String> categoryCodes);

    @MapKey("pId")
    List<Map<String, Object>> getDeviceCountBySpaceMapCategory(@Param("idList") List<Map<String, String>> idList, @Param("categoryCode") String categoryCode);

    List<Long> getAllSpaceIdsByParentId(@Param("spaceId") String spaceId);

    List<Map<String, String>> getAllParentIds();

    String getDeviceCategoryCode(@Param("productId") String productId);
}
