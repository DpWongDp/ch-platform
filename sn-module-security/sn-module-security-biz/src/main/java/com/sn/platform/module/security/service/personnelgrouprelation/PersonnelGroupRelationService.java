package com.sn.platform.module.security.service.personnelgrouprelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 人员与人脸组关系 Service 接口
 *
 * @author ZhangHH
 */
public interface PersonnelGroupRelationService {

    /**
     * 创建人员与人脸组关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createPersonnelGroupRelation(@Valid PersonnelGroupRelationCreateReqVO createReqVO);

    /**
     * 更新人员与人脸组关系
     *
     * @param updateReqVO 更新信息
     */
    void updatePersonnelGroupRelation(@Valid PersonnelGroupRelationUpdateReqVO updateReqVO);

    /**
     * 删除人员与人脸组关系
     *
     * @param id 编号
     */
    void deletePersonnelGroupRelation(String id);

    /**
     * 获得人员与人脸组关系
     *
     * @param id 编号
     * @return 人员与人脸组关系
     */
    PersonnelGroupRelationDO getPersonnelGroupRelation(String id);

    /**
     * 获得人员与人脸组关系列表
     *
     * @param ids 编号
     * @return 人员与人脸组关系列表
     */
    List<PersonnelGroupRelationDO> getPersonnelGroupRelationList(Collection<String> ids);

    /**
     * 获得人员与人脸组关系分页
     *
     * @param pageReqVO 分页查询
     * @return 人员与人脸组关系分页
     */
    PageResult<PersonnelGroupRelationDO> getPersonnelGroupRelationPage(PersonnelGroupRelationPageReqVO pageReqVO);

    /**
     * 获得人员与人脸组关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 人员与人脸组关系列表
     */
    List<PersonnelGroupRelationDO> getPersonnelGroupRelationList(PersonnelGroupRelationExportReqVO exportReqVO);

}
