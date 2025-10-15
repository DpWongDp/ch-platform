package com.sn.platform.module.energy.dal.mysql.devicelevel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelExportReqVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelRespVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelTreeRepVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仪表层级配置管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface DeviceLevelMapper extends BaseMapperX<DeviceLevelDO> {
    
    /**
     * 获取所有树集数据
     *
     * @param type 类型
     * @return 结果
     */
    List<DeviceLevelTreeRepVO> getAllTree(Integer type);
    
    List<DeviceLevelRespVO> selectMeteringLists(@Param("type") Integer type, @Param("parentId") Long parentId);
    
    default PageResult<DeviceLevelDO> selectPage(DeviceLevelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceLevelDO>()
//                .eqIfPresent(DeviceLevelDO::getId, reqVO.getId())
                .eqIfPresent(DeviceLevelDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(DeviceLevelDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceLevelDO::getParentId, reqVO.getId())
                .likeIfPresent(DeviceLevelDO::getParentName, reqVO.getParentName())
                .eqIfPresent(DeviceLevelDO::getType, reqVO.getType())
                .eqIfPresent(DeviceLevelDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(DeviceLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceLevelDO::getId));
    }

    default PageResult<DeviceLevelDO> selectPage1(DeviceLevelPageReqVO reqVO) {
        LambdaQueryWrapperX<DeviceLevelDO> wrapper = new LambdaQueryWrapperX<DeviceLevelDO>()
                .eqIfPresent(DeviceLevelDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(DeviceLevelDO::getDeviceName, reqVO.getDeviceName())
                // 其他条件保持不变
                .eqIfPresent(DeviceLevelDO::getType, reqVO.getType())
                .eqIfPresent(DeviceLevelDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(DeviceLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceLevelDO::getId);

        // 如果传入了父节点ID，则查询父节点及其子节点
        if (reqVO.getParentId() != null) {
            wrapper.and(w -> w.eq(DeviceLevelDO::getId, reqVO.getParentId())
                    .or().eq(DeviceLevelDO::getParentId, reqVO.getParentId()));
            // 如果父节点名称也需要模糊查询，可以单独加
            wrapper.likeIfPresent(DeviceLevelDO::getParentName, reqVO.getParentName());
        } else {
            // 如果没有传父节点ID，则按原逻辑处理父节点名称和父节点ID
            wrapper.eqIfPresent(DeviceLevelDO::getParentId, reqVO.getParentId())
                    .likeIfPresent(DeviceLevelDO::getParentName, reqVO.getParentName());
        }

        return selectPage(reqVO, wrapper);
    }


    default List<DeviceLevelDO> selectLists(DeviceLevelPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceLevelDO>()
                .eqIfPresent(DeviceLevelDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(DeviceLevelDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceLevelDO::getParentId, reqVO.getParentId())
                .likeIfPresent(DeviceLevelDO::getParentName, reqVO.getParentName())
                .eqIfPresent(DeviceLevelDO::getType, reqVO.getType())
                .eqIfPresent(DeviceLevelDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(DeviceLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceLevelDO::getId));
    }
    
    default List<DeviceLevelRespVO> selectListsByMPJ(DeviceLevelPageReqVO reqVO) {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<DeviceLevelRespVO>()
                .select(DeviceLevelDO::getDeviceId)
                .selectAll(MeteringDO.class)
                .leftJoin(MeteringDO.class, MeteringDO::getDeviceCode, DeviceLevelDO::getDeviceCode)
                .eq(DeviceLevelDO::getType, reqVO.getType())
                .eq(DeviceLevelDO::getParentId, reqVO.getParentId())
                .orderByDesc(DeviceLevelDO::getId);
        List<DeviceLevelRespVO> list = this.selectJoinList(DeviceLevelRespVO.class, mpjLambdaWrapper);
        return list;
    }
    
    default List<DeviceLevelDO> selectList(DeviceLevelExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceLevelDO>()
                .eqIfPresent(DeviceLevelDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(DeviceLevelDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceLevelDO::getParentId, reqVO.getParentId())
                .likeIfPresent(DeviceLevelDO::getParentName, reqVO.getParentName())
                .eqIfPresent(DeviceLevelDO::getType, reqVO.getType())
                .eqIfPresent(DeviceLevelDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(DeviceLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceLevelDO::getId));
    }
    
    List<DeviceLevelDO> getListBySpaceId(@Param("type") Integer type, @Param("spaceId") String spaceId);

    /**
     * 连表分页查询设备级别与位置信息
     *
     * @param page   分页对象
     * @param reqVO  查询请求参数
     * @return 分页结果，包含设备信息和位置名称
     */
    IPage<DeviceLevelDO> selectPageWithJoin(Page<?> page, @Param("reqVO") DeviceLevelPageReqVO reqVO);

    /***
     * 更新设备名称
     * @param deviceLevelDO
     */
    void updateDeviceName(DeviceLevelDO deviceLevelDO);
}
