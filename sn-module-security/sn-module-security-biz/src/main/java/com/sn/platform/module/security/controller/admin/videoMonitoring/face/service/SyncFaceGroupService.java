package com.sn.platform.module.security.controller.admin.videoMonitoring.face.service;

import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeleteReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;

/**
 * 人脸分组
 * @author ZHH
 * @date 2023/7/22
 */
public interface SyncFaceGroupService {

    /**
     * 新增人脸组
     * @param faceGroup
     * @throws Exception
     */
    void addFaceGroup(FaceGroupCreateReqVO faceGroup) throws Exception;


    /**
     * 删除人脸分组
     * @param faceGroup 人脸分组
     * @throws Exception
     */
    void deleteFaceGroup(FaceGroupDeleteReqVO faceGroup) throws Exception;


    /**
     * 修改人脸分组
     *
     * @param faceGroup
     * @throws Exception
     */
    void updateFaceGroup(FaceGroupUpdateReqVO faceGroup) throws Exception;


}
