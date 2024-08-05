package com.sn.platform.module.security.service.faceinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoCreateReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoExportReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 人脸信息 Service 接口
 *
 * @author ZhangHH
 */
public interface FaceInfoService {

    /**
     * 创建人脸信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createFaceInfo(@Valid FaceInfoCreateReqVO createReqVO);

    /**
     * 更新人脸信息
     *
     * @param updateReqVO 更新信息
     */
    void updateFaceInfo(@Valid FaceInfoUpdateReqVO updateReqVO);

    /**
     * 删除人脸信息
     *
     * @param id 编号
     */
    void deleteFaceInfo(String id);

    /**
     * 获得人脸信息
     *
     * @param id 编号
     * @return 人脸信息
     */
    FaceInfoDO getFaceInfo(String id);

    /**
     * 获得人脸信息列表
     *
     * @param ids 编号
     * @return 人脸信息列表
     */
    List<FaceInfoDO> getFaceInfoList(Collection<String> ids);

    /**
     * 获得人脸信息分页
     *
     * @param pageReqVO 分页查询
     * @return 人脸信息分页
     */
    PageResult<FaceInfoDO> getFaceInfoPage(FaceInfoPageReqVO pageReqVO);

    /**
     * 获得人脸信息列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 人脸信息列表
     */
    List<FaceInfoDO> getFaceInfoList(FaceInfoExportReqVO exportReqVO);

}
