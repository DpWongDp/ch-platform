package com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory;

import com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.SyncFaceGroupService;

import java.util.HashMap;
import java.util.Map;

/**
 * 人脸 工厂类
 * @author ZHH
 * @date 2023/7/29
 */

public class FaceGroupFactory {

    private static Map<String, SyncFaceGroupService> MAP = new HashMap<>();

    public static void register(String code, SyncFaceGroupService faceGroupService) {
        if (null != code) {
            MAP.put(code, faceGroupService);
        }
    }

    public static SyncFaceGroupService create(String code) {
        return MAP.get(code);
    }

}
