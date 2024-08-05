package com.sn.platform.module.security.service.facelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeployVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistExportReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistPageReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.facelist.FacelistDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 人脸列 Service 接口
 *
 * @author ZhangHH
 */
public interface FacelistService {

    /**
     * 创建人脸列
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createFacelist(@Valid FacelistCreateReqVO createReqVO);

    /**
     * 更新人脸列
     *
     * @param updateReqVO 更新信息
     */
    void updateFacelist(@Valid FacelistUpdateReqVO updateReqVO);

    /**
     * 删除人脸列
     *
     * @param id 编号
     */
    void deleteFacelist(String id);

    /**
     * 获得人脸列
     *
     * @param id 编号
     * @return 人脸列
     */
    FacelistDO getFacelist(String id);

    /**
     * 获得人脸列列表
     *
     * @param ids 编号
     * @return 人脸列列表
     */
    List<FacelistDO> getFacelistList(Collection<String> ids);

    /**
     * 获得人脸列分页
     *
     * @param pageReqVO 分页查询
     * @return 人脸列分页
     */
    PageResult<FacelistDO> getFacelistPage(FacelistPageReqVO pageReqVO);

    /**
     * 获得人脸列列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 人脸列列表
     */
    List<FacelistDO> getFacelistList(FacelistExportReqVO exportReqVO);

    String insertFaceList(FaceGroupDeployVO faceGroupDeploy);

    void updateFaceList(FaceGroupDeployVO faceGroupDeploy);

    Boolean deleteFaceList(String id);
}
