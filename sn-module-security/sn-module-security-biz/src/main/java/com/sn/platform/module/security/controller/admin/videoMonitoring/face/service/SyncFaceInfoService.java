package com.sn.platform.module.security.controller.admin.videoMonitoring.face.service;

import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo.CaptureEventData;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo.CaptureSearchRequestVo;

import java.util.HashMap;
import java.util.List;

/**
 * 人员信息
 * @author ZHH
 * @date 2023/7/22
 */

public interface SyncFaceInfoService {


    /**
     * 新增人脸信息至人脸组
     * @param personnelId 人员信息 (海康的人脸信息对应平台的人员信息)
     * @param personnelId 人脸组
     * @return
     * @throws Exception
     */
    void addPersonnelToGroup(String personnelId, String groupId) throws Exception;


    /**
     * 删除人脸信息
     *
     * @param personnelIds 人员id,多个用逗号隔开
     * @param groupId 人脸组id
     * @throws Exception
     */
    void removePersonnelFromGroup(String personnelIds,String groupId) throws Exception;


    /**
     * 修改人脸信息
     *
     * @param personnel 人脸信息
     * @throws Exception
     */
    void updatePersonnel(PersonnelUpdateReqVO personnel) throws Exception;


    /**
     * 以图搜图
     *
     * @param requestVo
     * @return
     * @throws Exception
     */
    HashMap<String, Object> captureSearch(CaptureSearchRequestVo requestVo) throws Exception;


    /**
     * 查询人脸抓拍事件
     * @param startTime
     * @param endTime
     * @return
     * @throws  Exception
     */
    List<CaptureEventData> getCaptureEvent(String startTime, String endTime) throws Exception;
}
