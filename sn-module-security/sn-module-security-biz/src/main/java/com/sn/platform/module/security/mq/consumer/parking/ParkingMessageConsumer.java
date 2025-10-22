package com.sn.platform.module.security.mq.consumer.parking;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import com.sn.platform.module.security.enums.parking.ParkingMessageTypeEnum;
import com.sn.platform.module.security.mq.consumer.parking.bo.ParkingInfoBO;
import com.sn.platform.module.security.mq.consumer.parking.bo.ParkingMessageBO;
import com.sn.platform.module.security.mq.consumer.parking.bo.RecordInfoBO;
import com.sn.platform.module.security.service.parkinginfo.ParkingInfoService;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 停车场信息消费者
 * @date 2024/11/12
 */
@Slf4j
@Component
public class ParkingMessageConsumer implements Consumer<BaseMessage> {

    private final ParkingInfoService parkingInfoService;

    private final ParkingRecordService parkingRecordService;

    public ParkingMessageConsumer(ParkingInfoService parkingInfoService, ParkingRecordService parkingRecordService) {
        this.parkingInfoService = parkingInfoService;
        this.parkingRecordService = parkingRecordService;
    }

    @Override
    public void accept(BaseMessage message) {
        //所有停车场类型的数据都到这里
        //判断类型，分别落库
        String payload = JSONUtil.toJsonStr(message.getPayload());
        ParkingMessageBO data = JSONUtil.toBean(payload, ParkingMessageBO.class);
        if(ParkingMessageTypeEnum.PARKING_INFO.getName().equals(data.getType())){
            //停车场基础信息落库
            saveParkingInfo(data);
        }
        if (ParkingMessageTypeEnum.RECORD_INFO.getName().equals(data.getType())){
            //过车记录信息落库
            saveRecordInfo(data);
        }
    }

    /**
     * 停车场信息落库
     * @param data 上报信息
     */
    private void saveParkingInfo(ParkingMessageBO data){
        String dataJson = JSONUtil.toJsonStr(data.getData());
        ParkingInfoBO parkingInfo = JSONUtil.toBean(dataJson, ParkingInfoBO.class);
        if (ObjectUtil.isNotNull(parkingInfo)){
            //设置租户
            TenantContextHolder.setTenantId(parkingInfo.getTenantId());
            TenantContextHolder.setIgnore(false);
            //判断是否为新记录，是->新增;不是->更新
            ParkingInfoDO oldParking = parkingInfoService.getParkingInfoByThirdId(parkingInfo.getParkId());
            if (ObjectUtil.isNotNull(oldParking)){
                //更新
                Optional.ofNullable(parkingInfo.getParkCode()).ifPresent(oldParking::setCode);
                Optional.ofNullable(parkingInfo.getParkName()).ifPresent(oldParking::setName);
                Optional.ofNullable(parkingInfo.getTotalSpace()).ifPresent(oldParking::setTotalSpace);
                Optional.ofNullable(parkingInfo.getRemainSpace()).ifPresent(oldParking::setRemainSpace);
                Optional.ofNullable(parkingInfo.getTotalBookSpace()).ifPresent(oldParking::setTotalBookSpace);
                Optional.ofNullable(parkingInfo.getRemainBookSpace()).ifPresent(oldParking::setRemainBookSpace);
                Optional.ofNullable(parkingInfo.getStatus()).ifPresent(oldParking::setStatus);
                Optional.ofNullable(parkingInfo.getCurUsed()).ifPresent(oldParking::setCurUsed);
                ParkingInfoSaveReqVO reqVO = BeanUtil.copyProperties(oldParking, ParkingInfoSaveReqVO.class);
                parkingInfoService.updateParkingInfo(reqVO);
            }else {
                //新增
                ParkingInfoSaveReqVO reqVO = ParkingInfoSaveReqVO.builder().deleted(0).build();
                Optional.ofNullable(parkingInfo.getParkCode()).ifPresent(reqVO::setCode);
                Optional.ofNullable(parkingInfo.getParkName()).ifPresent(reqVO::setName);
                Optional.ofNullable(parkingInfo.getParkId()).ifPresent(reqVO::setThirdId);
                Optional.ofNullable(parkingInfo.getTotalSpace()).ifPresent(reqVO::setTotalSpace);
                Optional.ofNullable(parkingInfo.getRemainSpace()).ifPresent(reqVO::setRemainSpace);
                Optional.ofNullable(parkingInfo.getTotalBookSpace()).ifPresent(reqVO::setTotalBookSpace);
                Optional.ofNullable(parkingInfo.getRemainBookSpace()).ifPresent(reqVO::setRemainBookSpace);
                Optional.ofNullable(parkingInfo.getStatus()).ifPresent(reqVO::setStatus);
                Optional.ofNullable(parkingInfo.getCurUsed()).ifPresent(reqVO::setCurUsed);
                parkingInfoService.createParkingInfo(reqVO);
            }
        }
    }

    /**
     * 过车记录信息落库
     * @param data 上报信息
     */
    private void saveRecordInfo(ParkingMessageBO data){
        try {
            String dataJson = JSONUtil.toJsonStr(data.getData());
            RecordInfoBO recordInfoBO = JSONUtil.toBean(dataJson, RecordInfoBO.class);
            if (ObjectUtil.isNotNull(recordInfoBO)){
                //设置租户
                TenantContextHolder.setTenantId(recordInfoBO.getTenantId());
                TenantContextHolder.setIgnore(false);
                //所有记录都新增
                ParkingRecordSaveReqVO reqVO = BeanUtil.copyProperties(recordInfoBO, ParkingRecordSaveReqVO.class);
                if (ObjectUtil.isNotNull(reqVO)){
                    parkingRecordService.createParkingRecord(reqVO);
                }
            }
        } catch (Exception e) {
            log.error("[saveRecordInfo]过车记录信息落库失败：[{}]",e.getMessage());
        }
    }


}
