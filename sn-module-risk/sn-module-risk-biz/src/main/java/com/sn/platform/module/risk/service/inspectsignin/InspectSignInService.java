package com.sn.platform.module.risk.service.inspectsignin;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectsignin.InspectSignInDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 检查人员签到 Service 接口
 *
 * @author 广西文船
 */
public interface InspectSignInService {

    /**
     * 创建检查人员签到
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectSignIn(@Valid InspectSignInCreateReqVO createReqVO);

    /**
     * 更新检查人员签到
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectSignIn(@Valid InspectSignInUpdateReqVO updateReqVO);

    /**
     * 删除检查人员签到
     *
     * @param id 编号
     */
    void deleteInspectSignIn(Long id);

    /**
    * 批量删除检查人员签到
    * @param ids ids
    */
    void deleteBatchInspectSignIn(Set<Long> ids);

    /**
     * 获得检查人员签到
     *
     * @param id 编号
     * @return 检查人员签到
     */
    InspectSignInDO getInspectSignIn(Long id);

    /**
     * 获得检查人员签到列表
     *
     * @param ids 编号
     * @return 检查人员签到列表
     */
    List<InspectSignInDO> getInspectSignInList(Collection<Long> ids);

    /**
     * 获得检查人员签到分页
     *
     * @param pageReqVO 分页查询
     * @return 检查人员签到分页
     */
    PageResult<InspectSignInDO> getInspectSignInPage(InspectSignInPageReqVO pageReqVO);

    /**
     * 获得检查人员签到列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 检查人员签到列表
     */
    List<InspectSignInDO> getInspectSignInList(InspectSignInExportReqVO exportReqVO);


    /**
    * 获得所有检查人员签到列表
    *
    * @return 检查人员签到列表
    */
    List<InspectSignInDO> getAllInspectSignInList();
    
    /**
     * 通过检查记录ID获取人员签到表
     * @param recordId 检查记录ID
     * @return 人员签到表
     */
    List<InspectSignInDO> getInspectSignInListByRecordId(Long recordId);
    
    /**
     * 通过检查记录ID删除检察人员签名绑定关系
     */
    Integer deleteByRecord(Long recordId);
}
