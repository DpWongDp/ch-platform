package com.sn.platform.module.security.service.facegroup;

import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupExportReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupPageReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 人脸组管理 Service 接口
 *
 * @author ZhangHH
 */
public interface FaceGroupService {

    /**
     * 创建人脸组管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createFaceGroup(@Valid FaceGroupCreateReqVO createReqVO);

    /**
     * 更新人脸组管理
     *
     * @param updateReqVO 更新信息
     */
    void updateFaceGroup(@Valid FaceGroupUpdateReqVO updateReqVO);

    /**
     * 删除人脸组管理
     *
     * @param id 编号
     */
    void deleteFaceGroup(String id);

    /**
     * 获得人脸组管理
     *
     * @param id 编号
     * @return 人脸组管理
     */
    FaceGroupDO getFaceGroup(String id);

    /**
     * 获得人脸组管理列表
     *
     * @param ids 编号
     * @return 人脸组管理列表
     */
    List<FaceGroupDO> getFaceGroupList(Collection<String> ids);

    /**
     * 获得人脸组管理分页
     *
     * @param pageReqVO 分页查询
     * @return 人脸组管理分页
     */
    PageResult<FaceGroupDO> getFaceGroupPage(FaceGroupPageReqVO pageReqVO);

    /**
     * 获得人脸组管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 人脸组管理列表
     */
    List<FaceGroupDO> getFaceGroupList(FaceGroupExportReqVO exportReqVO);

    /**
     * 查询所有人脸组
     * @param faceGroup 人脸组参数
     * @param pageModel 分页参数
     * @return 分页结果
     */
    PageResult findList(FaceGroupDO faceGroup, PageParam pageModel);


    /**
     * 根据id查询人脸组
     * @param id id
     * @return 人脸组
     */
    FaceGroupDO getById(String id);


    /**
     * 新增人脸组
     * @param faceGroup
     */
    String addFaceGroup(FaceGroupDO faceGroup) throws Exception;

    /**
     * 删除人脸组
     * @param id id
     */
    void deleteFaceGroupById(String id);


    /**
     * 修改人脸组
     * @param faceGroup
     */
    void updateFaceGroup(FaceGroupDO faceGroup);


    /**
     * 添加人员至人脸组
     * @param personnelIds 人员id
     * @param faceGroupId 人脸组id
     */
    void addPersonnelToGroup(String personnelIds, String faceGroupId);


    /**
     * 从人脸组中移除人员
     * @param personnelIds 人员id
     * @param faceGroupId 人脸组id
     */
    void deletePersonnelFromGroup(String personnelIds, String faceGroupId);

    /**
     * 查询人脸组中的人员
     * @param relation
     * @param pageModel
     * @return
     */
    PageResult findAllPersonInGroup(PersonnelGroupRelationDO relation, PageParam pageModel);

}
