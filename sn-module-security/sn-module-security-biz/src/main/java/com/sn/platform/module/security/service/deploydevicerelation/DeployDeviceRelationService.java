package com.sn.platform.module.security.service.deploydevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationUpdateReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FaceGroupDeployPage;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistRespVO;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 人员与人脸组关系 Service 接口
 *
 * @author ZhangHH
 */
public interface DeployDeviceRelationService {

    /**
     * 创建人员与人脸组关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createDeployDeviceRelation(@Valid DeployDeviceRelationCreateReqVO createReqVO);

    /**
     * 更新人员与人脸组关系
     *
     * @param updateReqVO 更新信息
     */
    void updateDeployDeviceRelation(@Valid DeployDeviceRelationUpdateReqVO updateReqVO);

    /**
     * 删除人员与人脸组关系
     *
     * @param id 编号
     */
    void deleteDeployDeviceRelation(String id);

    /**
     * 获得人员与人脸组关系
     *
     * @param id 编号
     * @return 人员与人脸组关系
     */
    DeployDeviceRelationDO getDeployDeviceRelation(String id);

    /**
     * 获得人员与人脸组关系列表
     *
     * @param ids 编号
     * @return 人员与人脸组关系列表
     */
    List<DeployDeviceRelationDO> getDeployDeviceRelationList(Collection<String> ids);

    /**
     * 获得人员与人脸组关系分页
     *
     * @param pageReqVO 分页查询
     * @return 人员与人脸组关系分页
     */
    PageResult<DeployDeviceRelationDO> getDeployDeviceRelationPage(DeployDeviceRelationPageReqVO pageReqVO);

    /**
     * 获得人员与人脸组关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 人员与人脸组关系列表
     */
    List<DeployDeviceRelationDO> getDeployDeviceRelationList(DeployDeviceRelationExportReqVO exportReqVO);

    /**
     * 新增布控和设备关系
     * @param deviceRelation
     */
    void insertDeployDeviceRel(DeployDeviceRelationDO deviceRelation);

    /**
     * 删除人脸组布控与设备关系
     * @param deviceRelation
     */
    void deleteDeployDeviceRel(DeployDeviceRelationDO deviceRelation);

    PageResult<FacelistRespVO> syncDeployPage(FaceGroupDeployPage faceGroupDeploy);
}
