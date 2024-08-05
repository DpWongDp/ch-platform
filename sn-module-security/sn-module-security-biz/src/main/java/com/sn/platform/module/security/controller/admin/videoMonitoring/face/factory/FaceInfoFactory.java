package com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory;

import com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.SyncFaceInfoService;

import java.util.HashMap;
import java.util.Map;

/**
 * 人脸 工厂类
 * @author ZHH
 * @date 2023/7/29
 */

public class FaceInfoFactory {

    private static Map<String, SyncFaceInfoService> MAP = new HashMap<>();

    public static void register(String code, SyncFaceInfoService faceInfoService) {
        if (null != code) {
            MAP.put(code, faceInfoService);
        }
    }

    public static SyncFaceInfoService create(String code) {
        return MAP.get(code);
    }

}
