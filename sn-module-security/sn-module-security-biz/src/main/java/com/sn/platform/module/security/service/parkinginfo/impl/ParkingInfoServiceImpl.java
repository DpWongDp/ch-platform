package com.sn.platform.module.security.service.parkinginfo.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingSpaceRespVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import com.sn.platform.module.security.dal.mysql.parkinginfo.ParkingInfoMapper;
import com.sn.platform.module.security.enums.parking.ParkingInfoEnum;
import com.sn.platform.module.security.service.parkinginfo.ParkingInfoService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PARKING_INFO_NOT_EXISTS;

/**
 * 停车场信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ParkingInfoServiceImpl extends ServiceImpl<ParkingInfoMapper, ParkingInfoDO> implements ParkingInfoService {

    @Resource
    private ParkingInfoMapper parkingInfoMapper;

    @Override
    public String createParkingInfo(ParkingInfoSaveReqVO createReqVO) {
        // 插入
        ParkingInfoDO parkingInfo = BeanUtils.toBean(createReqVO, ParkingInfoDO.class);
        parkingInfoMapper.insert(parkingInfo);
        // 返回
        return parkingInfo.getId();
    }

    @Override
    public void updateParkingInfo(ParkingInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateParkingInfoExists(updateReqVO.getId());
        // 更新
        ParkingInfoDO updateObj = BeanUtils.toBean(updateReqVO, ParkingInfoDO.class);
        parkingInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteParkingInfo(String id) {
        // 校验存在
        validateParkingInfoExists(id);
        // 删除
        parkingInfoMapper.deleteById(id);
    }

    private ParkingInfoDO validateParkingInfoExists(String id) {
        var entity = parkingInfoMapper.selectById(id);
        if (entity == null) {
            throw exception(PARKING_INFO_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public ParkingInfoDO getParkingInfo(String id) {
        return parkingInfoMapper.selectById(id);
    }

    @Override
    public PageResult<ParkingInfoDO> getParkingInfoPage(ParkingInfoPageReqVO pageReqVO) {
        return parkingInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ParkingInfoDO> getAllParkingInfoList(ParkingInfoPageReqVO pageReqVO) {
        return parkingInfoMapper.selectAllList(pageReqVO);
    }

    @Override
    public ParkingInfoDO getParkingInfoByThirdId(String thirdId) {
        return parkingInfoMapper.selectOne(ParkingInfoDO::getThirdId,thirdId);
    }

    @Override
    public ParkingSpaceRespVO getParkingSpace() {
        ParkingSpaceRespVO respVO = ParkingSpaceRespVO.of();
        List<ParkingInfoDO> parkingInfoList = parkingInfoMapper.selectList();
        if (CollUtil.isEmpty(parkingInfoList)) {
            return respVO;
        }
        respVO.setInTotal(parkingInfoList.stream().filter(e -> ParkingInfoEnum.IN.getCode().equals(e.getCode()))
                .mapToInt(info -> Optional.ofNullable(info.getTotalSpace())
                        .orElse(0)).sum());
        respVO.setOutTotal(parkingInfoList.stream().filter(e -> ParkingInfoEnum.OUT.getCode().equals(e.getCode()))
                .mapToInt(info -> Optional.ofNullable(info.getTotalSpace())
                        .orElse(0)).sum());
        respVO.setTotal(respVO.getInTotal() + respVO.getOutTotal());

        respVO.setInRemain(parkingInfoList.stream().filter(e -> ParkingInfoEnum.IN.getCode().equals(e.getCode()))
                .mapToInt(info -> Optional.ofNullable(info.getRemainSpace())
                        .orElse(0)).sum());
        respVO.setOutRemain(parkingInfoList.stream().filter(e -> ParkingInfoEnum.OUT.getCode().equals(e.getCode()))
                .mapToInt(info -> Optional.ofNullable(info.getRemainSpace())
                        .orElse(0)).sum());
        respVO.setRemain(respVO.getInRemain() + respVO.getOutRemain());

        respVO.setInUsed(respVO.getInTotal() - respVO.getInRemain());
        respVO.setOutUsed(respVO.getOutTotal() - respVO.getOutRemain());
        respVO.setUsed(respVO.getTotal() - respVO.getRemain());
        return respVO;
    }

}