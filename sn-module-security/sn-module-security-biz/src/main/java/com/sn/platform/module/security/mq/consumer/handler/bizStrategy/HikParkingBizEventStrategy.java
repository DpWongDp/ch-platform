package com.sn.platform.module.security.mq.consumer.handler.bizStrategy;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import com.sn.platform.module.assets.api.driver.hik.parking.CarChargeRecord;
import com.sn.platform.module.assets.api.driver.hik.parking.CrossRecordVo;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordCreateReqVO;
import com.sn.platform.module.security.convert.carrecord.CarRecordConvert;
import com.sn.platform.module.security.service.carrecord.CarRecordService;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.ISODateTimeFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * 海康过车事件报文
 */
@Component
public class HikParkingBizEventStrategy implements BizDataStrategy {

    @Autowired
    private CarRecordService carRecordService;

    @Autowired
    private DeviceApi deviceApi;

    @Override
    public void execute(BizDataChangeEvent event) {
        try {
            String response = event.getData();
            List<CrossRecordVo> carRecord = new ArrayList<>();
            List<CarChargeRecord> carChargeRecord = new ArrayList<>();
            //判断通行  收费记录
            if("CHARGE_BUSINESS_DATA".equals(event.getType())){
                carChargeRecord =  JSONUtil.toList(response, CarChargeRecord.class);
            }else {
                carRecord =  JSONUtil.toList(response, CrossRecordVo.class);
                if (carRecord.size() >0) {
                    for (CrossRecordVo crossRecordVo : carRecord) {
                        String crossTime = crossRecordVo.getCrossTime();
                        String createTime = crossRecordVo.getCreateTime();
                        DateTimeFormatter parser2 = ISODateTimeFormat.dateTimeNoMillis();
                        try {
                            crossRecordVo.setCrossTime(parser2.parseDateTime(crossTime).toLocalDateTime().toString());
                            crossRecordVo.setCreateTime(parser2.parseDateTime(createTime).toLocalDateTime().toString());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    List<CarRecordCreateReqVO> insert = CarRecordConvert.INSTANCE.convertDtoList(carRecord);
                    carRecordService.createCarRecordBatch(insert);
                    //更新停车位设备占用状态
                    updateParkingStatus(insert);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    private void updateParkingStatus(List<CarRecordCreateReqVO> insert) {
        Map<Integer, List<CarRecordCreateReqVO>> groupStatus = insert.stream().collect(Collectors.groupingBy(CarRecordCreateReqVO::getVehicleOut));

        int in  = 0;
        if (groupStatus.get(0) != null) {
            in = groupStatus.get(0).size();
        }
        int out = 0;
        if (groupStatus.get(1) != null) {
            in = groupStatus.get(1).size();
        }
        CommonResult<Boolean> booleanCommonResult = deviceApi.updateParkingStatus(out - in);
    }

    @Override
    public String getDeviceType(){
        return "parking";
    }

    @Override
    public void executeBatch(List<BizDataChangeEvent> event) {
        try {
            List<CarChargeRecord> carChargeRecords = new ArrayList<>();
//            List<CarRecord> carRecords = new ArrayList<>();
            for (BizDataChangeEvent bizDataChangeEvent : event) {
                String response = bizDataChangeEvent.getData();
                //判断通行  收费记录
                if("CHARGE_BUSINESS_DATA".equals(bizDataChangeEvent.getType())){
                    CarChargeRecord carChargeRecord = JSONUtil.toBean(response, CarChargeRecord.class);
                    carChargeRecords.add(carChargeRecord);
                }else {
                    CrossRecordVo crossRecordVo = JSONUtil.toBean(response, CrossRecordVo.class);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();

        }

    }
}