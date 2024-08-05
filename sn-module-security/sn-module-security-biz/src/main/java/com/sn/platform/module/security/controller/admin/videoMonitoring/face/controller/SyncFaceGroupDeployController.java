package com.sn.platform.module.security.controller.admin.videoMonitoring.face.controller;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeployVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceGroupDeployFactory;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ZHH
 * @date 2023/8/3
 */

@Tag(name = "/视频监控/同步人脸组布控")
@Slf4j
@RequestMapping(value = "/security/videoMonitoring/faceGroupDeploy")
@RestController
public class SyncFaceGroupDeployController {

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;

    @Operation(summary ="同步新增人脸组布控")
    @PostMapping("/syncAddFaceGroupDeploy")
    public CommonResult<Boolean> syncAddFaceGroupDeploy(@RequestBody FaceGroupDeployVO faceGroupDeploy) throws Exception {
        FaceGroupDeployFactory.create(factoryCode).addFaceGroupDeploy(faceGroupDeploy);
        return CommonResult.success(true);
    }


    @Operation(summary ="同步删除人脸组布控")
    @PostMapping("/syncDelFaceGroupDeploy")
    public CommonResult<Boolean> syncDelFaceGroupDeploy(@RequestBody FaceGroupDeployVO faceGroupDeploy) throws Exception {
        FaceGroupDeployFactory.create(factoryCode).deleteFaceGroupDeploy(faceGroupDeploy);
        return CommonResult.success(true);
    }



    @Operation(summary ="同步修改人脸组布控")
    @PostMapping("/syncUpdateFaceGroupDeploy")
    public CommonResult<Boolean> syncUpdateFaceGroupDeploy(@RequestBody FaceGroupDeployVO faceGroupDeploy) throws Exception {
        FaceGroupDeployFactory.create(factoryCode).updateFaceGroupDeploy(faceGroupDeploy);
        return CommonResult.success(true);
    }
}
