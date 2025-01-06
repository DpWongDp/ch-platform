package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-根据区域统计设备数
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeDeviceCountBySpaceRespVO {

    @Schema(description = "空间区域信息列表")
    private List<DeviceSpaceData> data;

    @Data
    @Builder
    public static class DeviceSpaceData {

        @Schema(description = "区域id")
        private String spaceId;

        @Schema(description = "区域名称")
        private String spaceName;

        @Schema(description = "总数")
        private Long count;

    }

    public static HomeDeviceCountBySpaceRespVO of(List<SpaceDO> spaceList) {
        List<DeviceSpaceData> list = spaceList.stream()
                .map(space -> DeviceSpaceData.builder()
                        .spaceId(space.getId())
                        .spaceName(space.getSpaceName())
                        .count(0L).build())
                .toList();
        return HomeDeviceCountBySpaceRespVO.builder()
                .data(list).build();
    }

}
