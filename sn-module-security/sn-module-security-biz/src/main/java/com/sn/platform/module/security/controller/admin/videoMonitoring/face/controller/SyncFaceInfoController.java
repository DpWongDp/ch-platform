package com.sn.platform.module.security.controller.admin.videoMonitoring.face.controller;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceInfoFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo.CaptureEventData;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo.CaptureSearchRequestVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

/**
 * @author ZHH
 * @date 2023/8/3
 */


@Tag(name = "/视频监控/同步人脸信息管理")
@Slf4j
@RequestMapping(value = "/security/videoMonitoring/faceInfo")
@RestController
public class SyncFaceInfoController {

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;

    @Operation(summary = "同步新增人脸信息")
    @PostMapping("/syncAddFaceInfo")
    public CommonResult<Boolean> syncAddFaceInfo(String personnelId, String groupId) throws Exception {
        FaceInfoFactory.create(factoryCode).addPersonnelToGroup(personnelId, groupId);
        return CommonResult.success(true);
    }


    @Operation(summary = "同步删除人脸信息")
    @PostMapping("/syncDelFaceInfo")
    public CommonResult<Boolean> syncDelFaceInfo(String personnelIds, String groupId) throws Exception {
        FaceInfoFactory.create(factoryCode).removePersonnelFromGroup(personnelIds, groupId);
        return CommonResult.success(true);
    }


    @Operation(summary = "同步修改人脸信息")
    @PostMapping("/syncUpdateFaceInfo")
    public CommonResult<Boolean> syncUpdateFaceInfo(@RequestBody PersonnelUpdateReqVO personnel) throws Exception {
        FaceInfoFactory.create(factoryCode).updatePersonnel(personnel);
        return CommonResult.success(true);
    }


    @Operation(summary = "以图搜图")
    @PostMapping("/captureSearch")
    public CommonResult<HashMap<String, Object>> captureSearch(@RequestBody CaptureSearchRequestVo requestVo) throws Exception {
        return CommonResult.success(FaceInfoFactory.create(factoryCode).captureSearch(requestVo));
    }


    @Operation(summary = "查询人脸抓拍事件")
    @PostMapping("/getCaptureEvent")
    public CommonResult<List<CaptureEventData>> getCaptureEvent(String startTime, String endTime) throws Exception {
        return CommonResult.success(FaceInfoFactory.create(factoryCode).getCaptureEvent(startTime, endTime));
    }

}
