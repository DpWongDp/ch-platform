package com.sn.platform.module.security.dal.mysql.parkingrecord;

import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordStandardPageReqVO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

/**
 * 停车场过车记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ParkingRecordMapper extends BaseMapperX<ParkingRecordDO> {

    default PageResult<ParkingRecordDO> selectPage(ParkingRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ParkingRecordDO>()
                .likeIfPresent(ParkingRecordDO::getParkName, reqVO.getParkName())
                .eqIfPresent(ParkingRecordDO::getParkCode, reqVO.getParkCode())
                .eqIfPresent(ParkingRecordDO::getCarNumber, reqVO.getCarNumber())
                .eqIfPresent(ParkingRecordDO::getCarType, reqVO.getCarType())
                .betweenIfPresent(ParkingRecordDO::getInTime, reqVO.getInTime())
                .eqIfPresent(ParkingRecordDO::getInCarPhoto, reqVO.getInCarPhoto())
                .eqIfPresent(ParkingRecordDO::getInAccessLocation, reqVO.getInAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getOutTime, reqVO.getOutTime())
                .eqIfPresent(ParkingRecordDO::getOutCarPhoto, reqVO.getOutCarPhoto())
                .eqIfPresent(ParkingRecordDO::getOutAccessLocation, reqVO.getOutAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ParkingRecordDO::getId));
    }

    default List<ParkingRecordDO> selectAllList(ParkingRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ParkingRecordDO>()
                .likeIfPresent(ParkingRecordDO::getParkName, reqVO.getParkName())
                .eqIfPresent(ParkingRecordDO::getParkCode, reqVO.getParkCode())
                .eqIfPresent(ParkingRecordDO::getCarNumber, reqVO.getCarNumber())
                .eqIfPresent(ParkingRecordDO::getCarType, reqVO.getCarType())
                .betweenIfPresent(ParkingRecordDO::getInTime, reqVO.getInTime())
                .eqIfPresent(ParkingRecordDO::getInCarPhoto, reqVO.getInCarPhoto())
                .eqIfPresent(ParkingRecordDO::getInAccessLocation, reqVO.getInAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getOutTime, reqVO.getOutTime())
                .eqIfPresent(ParkingRecordDO::getOutCarPhoto, reqVO.getOutCarPhoto())
                .eqIfPresent(ParkingRecordDO::getOutAccessLocation, reqVO.getOutAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(ParkingRecordDO::getId));
    }

    /**
     * 获取过车记录标准
     * @param reqVO 请求参数
     * @return 分页查询结果
     */
    default IPage<ParkingRecordDO> selectStandardPage(ParkingRecordStandardPageReqVO reqVO){
        Page<ParkingRecordDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        LambdaQueryWrapper<ParkingRecordDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        Optional.ofNullable(reqVO.getParkName()).filter(name -> !name.isEmpty())
                .ifPresent(name -> lambdaQueryWrapper.like(ParkingRecordDO::getParkName, name));

        Optional.ofNullable(reqVO.getParkCode()).filter(code -> !code.isEmpty())
                .ifPresent(code -> lambdaQueryWrapper.eq(ParkingRecordDO::getParkCode, code));

        Optional.ofNullable(reqVO.getCarNumber()).filter(number -> !number.isEmpty())
                .ifPresent(number -> lambdaQueryWrapper.eq(ParkingRecordDO::getCarNumber, number));

        Optional.ofNullable(reqVO.getCarType())
                .ifPresent(type -> lambdaQueryWrapper.eq(ParkingRecordDO::getCarType, type));

        Optional.ofNullable(reqVO.getAccessType())
                .ifPresent(type -> lambdaQueryWrapper.eq(ParkingRecordDO::getAccessType, type));

        Optional.ofNullable(reqVO.getAccessLocation()).filter(location -> !location.isEmpty())
                .ifPresent(location -> lambdaQueryWrapper.and(
                        wrapper -> wrapper
                                .eq(ParkingRecordDO::getInAccessLocation, location)
                                .or()
                                .eq(ParkingRecordDO::getOutAccessLocation, location)
                ));

        Optional.ofNullable(reqVO.getAccessTime())
                .ifPresent(time -> lambdaQueryWrapper.and(
                        wrapper -> wrapper
                                .between(
                                        ParkingRecordDO::getInTime,
                                        ArrayUtil.get(time,0),
                                        ArrayUtil.get(time,0)
                                )
                                .or()
                                .between(
                                        ParkingRecordDO::getOutTime,
                                        ArrayUtil.get(time,0),
                                        ArrayUtil.get(time,0)
                                )
                ));
        // 执行分页查询
        return selectPage(page, lambdaQueryWrapper);
    }

}