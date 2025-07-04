package com.sn.platform.module.energy.api.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

/**
 * 分项能源使用统计响应类
 */
public class LocationSubitemEnergyUsageRespVO implements Serializable, Comparable<LocationSubitemEnergyUsageRespVO> {

    @Schema(description = "区域ID")
    private String locationId;

    @Schema(description = "区域名称")
    private String locationName;

    @Schema(description = "分项能源统计数据")
    private SubitemDeviceBannerRespVO bannerRespVO;

    public LocationSubitemEnergyUsageRespVO() {}

    public LocationSubitemEnergyUsageRespVO(String locationId, String locationName, SubitemDeviceBannerRespVO bannerRespVO) {
        this.locationId = locationId;
        this.locationName = locationName;
        this.bannerRespVO = bannerRespVO;
    }

    @Override
    public int compareTo(LocationSubitemEnergyUsageRespVO other) {
        if (this.bannerRespVO == null || this.bannerRespVO.getCurrentMonthTotal() == null) {
            return 1;
        }
        if (other.bannerRespVO == null || other.bannerRespVO.getCurrentMonthTotal() == null) {
            return -1;
        }
        return other.bannerRespVO.getCurrentMonthTotal().compareTo(this.bannerRespVO.getCurrentMonthTotal());
    }

    public static LocationSubitemEnergyUsageRespVO of(String locationId, String locationName, SubitemDeviceBannerRespVO bannerRespVO) {
        return new LocationSubitemEnergyUsageRespVO(locationId, locationName, bannerRespVO);
    }

    // getter和setter方法
    public String getLocationId() { return locationId; }
    public void setLocationId(String locationId) { this.locationId = locationId; }

    public String getLocationName() { return locationName; }
    public void setLocationName(String locationName) { this.locationName = locationName; }

    public SubitemDeviceBannerRespVO getBannerRespVO() { return bannerRespVO; }
    public void setBannerRespVO(SubitemDeviceBannerRespVO bannerRespVO) { this.bannerRespVO = bannerRespVO; }
}

