package com.sn.platform.module.energy.api.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

/**
 * 区域能源使用统计响应类
 */
public class LocationEnergyUsageRespVO implements Serializable, Comparable<LocationEnergyUsageRespVO> {

    @Schema(description = "区域ID")
    private String locationId;

    @Schema(description = "区域名称")
    private String locationName;

    @Schema(description = "区域能源统计数据")
    private LocationDeviceBannerRespVO bannerRespVO;

    public LocationEnergyUsageRespVO() {}

    public LocationEnergyUsageRespVO(String locationId, String locationName, LocationDeviceBannerRespVO bannerRespVO) {
        this.locationId = locationId;
        this.locationName = locationName;
        this.bannerRespVO = bannerRespVO;
    }

    /**
     * 按currentMonthTotal倒序排序
     */
    @Override
    public int compareTo(LocationEnergyUsageRespVO other) {
        if (this.bannerRespVO == null || this.bannerRespVO.getCurrentMonthTotal() == null) {
            return 1;
        }
        if (other.bannerRespVO == null || other.bannerRespVO.getCurrentMonthTotal() == null) {
            return -1;
        }
        // 倒序排序：大的在前
        return other.bannerRespVO.getCurrentMonthTotal().compareTo(this.bannerRespVO.getCurrentMonthTotal());
    }

    public static LocationEnergyUsageRespVO of() {
        return new LocationEnergyUsageRespVO();
    }

    public static LocationEnergyUsageRespVO of(String locationId, String locationName, LocationDeviceBannerRespVO bannerRespVO) {
        return new LocationEnergyUsageRespVO(locationId, locationName, bannerRespVO);
    }

    // getter和setter方法
    public String getLocationId() { return locationId; }
    public void setLocationId(String locationId) { this.locationId = locationId; }

    public String getLocationName() { return locationName; }
    public void setLocationName(String locationName) { this.locationName = locationName; }

    public LocationDeviceBannerRespVO getBannerRespVO() { return bannerRespVO; }
    public void setBannerRespVO(LocationDeviceBannerRespVO bannerRespVO) { this.bannerRespVO = bannerRespVO; }
}

