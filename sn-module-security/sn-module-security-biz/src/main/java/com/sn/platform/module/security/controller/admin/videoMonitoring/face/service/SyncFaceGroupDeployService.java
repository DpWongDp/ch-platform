package com.sn.platform.module.security.controller.admin.videoMonitoring.face.service;

import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeployVO;
/**
 * 人脸组布控
 * @author ZHH
 * @date 2023/7/22
 */
public interface SyncFaceGroupDeployService {


    /**
     * 新增人脸组布控
     * @param faceGroupDeploy
     */
    void addFaceGroupDeploy(FaceGroupDeployVO faceGroupDeploy) throws Exception;


    /**
     * 删除人脸组布控
     * @param faceGroupDeploy
     */
    void deleteFaceGroupDeploy(FaceGroupDeployVO faceGroupDeploy) throws Exception;


    /**
     * 修改人脸组布控
     * @param faceGroupDeploy
     */
    void updateFaceGroupDeploy(FaceGroupDeployVO faceGroupDeploy) throws Exception;
}
