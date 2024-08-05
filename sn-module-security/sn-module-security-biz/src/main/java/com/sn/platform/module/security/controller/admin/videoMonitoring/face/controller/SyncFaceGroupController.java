package com.sn.platform.module.security.controller.admin.videoMonitoring.face.controller;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeleteReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceGroupFactory;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZHH
 * @date 2023/8/3
 */

@Tag(name = "/视频监控/同步人脸组管理")
@Slf4j
@RequestMapping(value = "/security/videoMonitoring/faceGroup")
@RestController
public class SyncFaceGroupController {

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;


    @Operation(summary ="同步新增人脸组")
    @PostMapping("/syncAddFaceGroup")
    public CommonResult<Boolean> syncAddFaceGroup(@RequestBody FaceGroupCreateReqVO faceGroup) {
        try {
            FaceGroupFactory.create(factoryCode).addFaceGroup(faceGroup);
            return success(true);
        } catch (Exception e) {
            log.error("同步新增人脸组失败",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"同步新增人脸组失败");
        }
    }


    @Operation(summary ="同步删除人脸组")
    @PostMapping("/syncDelFaceGroup")
    public CommonResult<Boolean> syncDelFaceGroup(@RequestBody FaceGroupDeleteReqVO faceGroup) {
        try {
            FaceGroupFactory.create(factoryCode).deleteFaceGroup(faceGroup);
            return success(true);
        } catch (Exception e) {
            log.error("同步删除人脸组失败",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"同步删除人脸组失败");
        }
    }


    @Operation(summary ="同步修改人脸组")
    @PostMapping("/syncUpdateFaceGroup")
    public CommonResult<Boolean> syncUpdateFaceGroup(@RequestBody FaceGroupUpdateReqVO faceGroup) {
        try {
            FaceGroupFactory.create(factoryCode).updateFaceGroup(faceGroup);
            return success(true);
        } catch (Exception e) {
            log.error("同步修改人脸组失败",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"同步修改人脸组失败");
        }
    }




}
