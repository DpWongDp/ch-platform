package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 停车场
 * @author KahoChan
 */
public class Carport implements Serializable {
    private static final long serialVersionUID = 3012963705812621635L;
    private String id;
    private String carportId; //车位编号
    private Integer carNum;    //停车数量
    private Integer entranceNum;    //入口总数
    private Integer exitusNum;  //出口总数
    private Integer idleLot;    //余位数
    private Integer ledNum; //led绑定数量
    private String parkingLot;  //场区名称
    private String parkingLotCode;  //场区编号
    private Integer totalLot;   //总车位数
    private Integer usedLot;    //已用车位数
    private LocalDateTime dataTime; //采集时间

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCarportId() {
        return carportId;
    }

    public void setCarportId(String carportId) {
        this.carportId = carportId;
    }

    public Integer getCarNum() {
        return carNum;
    }

    public void setCarNum(Integer carNum) {
        this.carNum = carNum;
    }

    public Integer getEntranceNum() {
        return entranceNum;
    }

    public void setEntranceNum(Integer entranceNum) {
        this.entranceNum = entranceNum;
    }

    public Integer getExitusNum() {
        return exitusNum;
    }

    public void setExitusNum(Integer exitusNum) {
        this.exitusNum = exitusNum;
    }

    public Integer getIdleLot() {
        return idleLot;
    }

    public void setIdleLot(Integer idleLot) {
        this.idleLot = idleLot;
    }

    public Integer getLedNum() {
        return ledNum;
    }

    public void setLedNum(Integer ledNum) {
        this.ledNum = ledNum;
    }

    public String getParkingLot() {
        return parkingLot;
    }

    public void setParkingLot(String parkingLot) {
        this.parkingLot = parkingLot;
    }

    public String getParkingLotCode() {
        return parkingLotCode;
    }

    public void setParkingLotCode(String parkingLotCode) {
        this.parkingLotCode = parkingLotCode;
    }

    public Integer getTotalLot() {
        return totalLot;
    }

    public void setTotalLot(Integer totalLot) {
        this.totalLot = totalLot;
    }

    public Integer getUsedLot() {
        return usedLot;
    }

    public void setUsedLot(Integer usedLot) {
        this.usedLot = usedLot;
    }

    public LocalDateTime getDataTime() {
        return dataTime;
    }

    public void setDataTime(LocalDateTime dataTime) {
        this.dataTime = dataTime;
    }
}
