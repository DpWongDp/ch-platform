package com.sn.platform.module.security.service.parkinginfo.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingCarVo;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingSpaceRespVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import com.sn.platform.module.security.dal.mysql.parkinginfo.ParkingInfoMapper;
import com.sn.platform.module.security.enums.parking.ParkingInfoEnum;
import com.sn.platform.module.security.service.parkinginfo.ParkingInfoService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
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
@RefreshScope
public class ParkingInfoServiceImpl extends ServiceImpl<ParkingInfoMapper, ParkingInfoDO> implements ParkingInfoService {

    @Resource
    private ParkingInfoMapper parkingInfoMapper;

    @Value("${security.recentDay:30}")
    private Integer recentDay;

    @Resource
    private DictDataApi dictDataApi;

    /**
     * 室内停车场编号
     */
    public static final String IN = "001";

    /**
     * 室外停车场编号
     */
    public static final String OUT = "02";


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
    public List<ParkingInfoDO> getAllCarportStateList(ParkingInfoPageReqVO pageReqVO) {
        List<ParkingInfoDO> parkingInfoDOS = parkingInfoMapper.selectAllList(pageReqVO);
        //基准值
        CommonResult<List<DictDataRespDTO>> dataListResult = dictDataApi.getDictDataList("car_park_basic_value");
        List<DictDataRespDTO> data = dataListResult.getData();
        //室内占用车位数基准值
        Integer inUsedBaseValue = data.stream().filter(s -> "IN".equals(s.getLabel())).findFirst().map(DictDataRespDTO::getValue).map(Integer::parseInt).orElse(0);
        //室外占用车位数基准值
        Integer outUsedBaseValue = data.stream().filter(s -> "OUT".equals(s.getLabel())).findFirst().map(DictDataRespDTO::getValue).map(Integer::parseInt).orElse(0);
        //项目车辆在场数（室外）
        Integer totalCurrentCar = parkingInfoDOS.stream().filter(s -> OUT.equals(s.getCode())).findFirst().map(ParkingInfoDO::getCurUsed).orElse(0);
        Integer inUsed = parkingInfoDOS.stream().filter(s -> IN.equals(s.getCode())).findFirst().map(ParkingInfoDO::getCurUsed).orElse(0);
        inUsed = inUsed + inUsedBaseValue;

        Integer finalInUsed = inUsed;

        parkingInfoDOS.stream().filter(s -> IN.equals(s.getCode())).findFirst()
                .ifPresent(p -> p.setRemainSpace(p.getTotalSpace() - finalInUsed));

        //室外占用数=项目车辆在场数-室内占用数
        int outUsed = totalCurrentCar - inUsed;
        parkingInfoDOS.stream().filter(s -> OUT.equals(s.getCode())).findFirst()
                .ifPresent(p -> p.setRemainSpace(p.getTotalSpace() - outUsed - outUsedBaseValue));
        return parkingInfoDOS;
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
        //基准值
        CommonResult<List<DictDataRespDTO>> dataListResult = dictDataApi.getDictDataList("car_park_basic_value");
        List<DictDataRespDTO> data = dataListResult.getData();
        //室内占用车位数基准值
        Integer inUsedBaseValue = data.stream().filter(s -> "IN".equals(s.getLabel())).findFirst().map(DictDataRespDTO::getValue).map(Integer::parseInt).orElse(0);
        //室外占用车位数基准值
        Integer outUsedBaseValue = data.stream().filter(s -> "OUT".equals(s.getLabel())).findFirst().map(DictDataRespDTO::getValue).map(Integer::parseInt).orElse(0);
        //项目车辆在场数（室外）
        Integer totalCurrentCar = parkingInfoList.stream().filter(s -> OUT.equals(s.getCode())).findFirst().map(ParkingInfoDO::getCurUsed).orElse(0);
        //室内占用数
        Integer inUsed = parkingInfoList.stream().filter(s -> IN.equals(s.getCode())).findFirst().map(ParkingInfoDO::getCurUsed).orElse(0);
        inUsed = inUsed + inUsedBaseValue;
        respVO.setInUsed(inUsed);
        //室内空闲数=室内总车位数-室内占用数
        int inRemain = respVO.getInTotal() - inUsed;
        respVO.setInRemain(inRemain);
        //室外占用数=项目车辆在场数-室内占用数
        int outUsed = totalCurrentCar - inUsed;
        outUsed = outUsed + outUsedBaseValue;
        respVO.setOutUsed(outUsed);
        //室外空闲数=室外总车位数-室外占用数
        int outRemain = respVO.getOutTotal() - outUsed;
        respVO.setOutRemain(outRemain);

        //总的空闲车位=室内空闲数+室外空闲数
        respVO.setRemain(inRemain + outRemain);
        //总的占用车位=室内占用数+室外占用数
        respVO.setUsed(inUsed + outUsed);


        return respVO;
    }

}