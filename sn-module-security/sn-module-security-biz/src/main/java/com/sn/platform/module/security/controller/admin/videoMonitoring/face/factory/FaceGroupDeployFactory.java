package com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory;

import com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.SyncFaceGroupDeployService;

import java.util.HashMap;
import java.util.Map;

/**
 * 人脸 工厂类
 * @author ZHH
 * @date 2023/7/29
 */

public class FaceGroupDeployFactory {

    private static Map<String, SyncFaceGroupDeployService> MAP = new HashMap<>();

    public static void register(String code, SyncFaceGroupDeployService faceGroupDeployService) {
        if (null != code) {
            MAP.put(code, faceGroupDeployService);
        }
    }

    public static SyncFaceGroupDeployService create(String code) {
        return MAP.get(code);
    }

}
