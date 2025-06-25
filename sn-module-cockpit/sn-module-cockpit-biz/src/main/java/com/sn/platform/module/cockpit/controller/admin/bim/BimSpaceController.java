package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceOfflineStatusDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatusBimDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "BIM驾驶舱-空间信息")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@AllArgsConstructor
public class BimSpaceController {

    private SpaceApi spaceApi;

    private DeviceApi deviceApi;

    /**
     * 空间树查询
     * @param spaceId 空间ID
     * @return JSON字符串格式的空间信息
     */
    @Operation(summary = "根据设备id查询下级楼层信息", description = "根据设备id查询下级楼层信息")
    @PermitAll
    @PostMapping(value="/findLocationById")
    public String findLocationById(@RequestParam(value = "spaceId") String spaceId){
        List<SpaceRespDTO> spaceRespDTOList = spaceApi.getTree(spaceId).getCheckedData();
        return JSONUtil.toJsonStr(spaceRespDTOList);
    }

    /**
     * 根据空间id和产品分类查询设备信息与在离线故障数
     * @param spaceId 空间ID
     * @return JSON字符串格式的设备信息
     */
    @Operation(summary = "根据空间id查询设备信息与在离线故障数", description = "根据空间id查询设备信息与在离线故障数")
    @PermitAll
    @PostMapping(value="/findDeviceBySpaceIdAndCategoryCode")
    public String findDeviceBySpaceIdAndCategoryCode(@RequestParam(value = "spaceId") Long spaceId,
                                                     @RequestParam(value = "categoryCode") String categoryCode){
        DeviceStatusBimDTO bimDTO = deviceApi.getDeviceBySpaceAndCategoryCode(spaceId, categoryCode).getCheckedData();
        return JSONUtil.toJsonStr(bimDTO);
    }

    /**
     * 获取离线设备列表
     * @param pageNum 页码
     * @param pageSize 每页显示条数
     * @param categoryCode 分类编号
     * @return JSON字符串格式的设备信息
     */
    @Operation(summary = "分页离线设备列表", description = "可以根据产品分类过滤")
    @PermitAll
    @PostMapping(value="/offlineDevicePage")
    public String offlineDevicePage(@RequestParam(value = "pageNum") Integer pageNum,
                                                     @RequestParam(value = "pageSize") Integer pageSize,
                                                     @RequestParam(value = "categoryCode", required = false) String categoryCode){
        PageResult<DeviceOfflineStatusDTO> pageResult = deviceApi.deviceOfflineList(categoryCode, pageNum, pageSize).getCheckedData();
        return JSONUtil.toJsonStr(pageResult);
    }

    /**
     * 各楼栋所有设备排行
     * @return JSON字符串格式的设备信息
     */
    @Operation(summary = "楼栋设备统计", description = "各楼栋所有设备排行")
    @PermitAll
    @GetMapping(value="/rankDeviceCount")
    public String rankDeviceCount(){
        Map<String, Object> resultMap = deviceApi.getDeviceNumsByBuilding().getCheckedData();
        return JSONUtil.toJsonStr(resultMap);
    }
}
