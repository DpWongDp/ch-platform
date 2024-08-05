package com.sn.platform.module.security.service.personnel;

import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelExportReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelPageReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 人员信息 Service 接口
 *
 * @author ZhangHH
 */
public interface PersonnelService {

    /**
     * 创建人员信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createPersonnel(@Valid PersonnelCreateReqVO createReqVO) throws Exception;

    /**
     * 更新人员信息
     *
     * @param updateReqVO 更新信息
     */
    void updatePersonnel(@Valid PersonnelUpdateReqVO updateReqVO) throws Exception;

    /**
     * 删除人员信息
     *
     * @param id 编号
     */
    void deletePersonnel(String id, String groupId) throws Exception;

    /**
     * 获得人员信息
     *
     * @param id 编号
     * @return 人员信息
     */
    PersonnelDO getPersonnel(String id);

    /**
     * 获得人员信息列表
     *
     * @param ids 编号
     * @return 人员信息列表
     */
    List<PersonnelDO> getPersonnelList(Collection<String> ids);

    /**
     * 获得人员信息分页
     *
     * @param pageReqVO 分页查询
     * @return 人员信息分页
     */
    PageResult<PersonnelDO> getPersonnelPage(PersonnelPageReqVO pageReqVO);

    /**
     * 获得人员信息列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 人员信息列表
     */
    List<PersonnelDO> getPersonnelList(PersonnelExportReqVO exportReqVO);

    PageResult<PersonnelDO> findListPage(PersonnelPageReqVO personnel, PageParam pageModel);
    boolean synPersonnel(PersonnelUpdateReqVO personnel);
}
