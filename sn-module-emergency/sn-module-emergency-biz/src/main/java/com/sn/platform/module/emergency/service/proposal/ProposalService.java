package com.sn.platform.module.emergency.service.proposal;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyInfoRespDTO;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.*;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 应急预案管理 Service 接口
 *
 * @author 广西文船
 */
public interface ProposalService {

    /**
     * 创建应急预案管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProposal(@Valid ProposalCreateReqVO createReqVO);

    /**
     * 更新应急预案管理
     *
     * @param updateReqVO 更新信息
     */
    void updateProposal(@Valid ProposalUpdateReqVO updateReqVO);

    /**
     * 删除应急预案管理
     *
     * @param id 编号
     */
    void deleteProposal(Long id);
    /**
     * 批量删除应急队伍
     *
     * @param id 编号
     */
    void deleteTeamByBatchIds(String id);
    /**
     * 获得应急预案管理
     *
     * @param id 编号
     * @return 应急预案管理
     */
    ProposalDO getProposal(Long id);
    /**
     * 获得应急预案管理
     *
     * @param id 编号
     * @return 应急预案管理
     */
    ProposalRespVO getProposalByRespVO(Long id);
    /**
     * 获得应急预案管理列表
     *
     * @param ids 编号
     * @return 应急预案管理列表
     */
    List<ProposalDO> getProposalList(Collection<Long> ids);

    /**
     * 获得应急预案管理分页
     *
     * @param pageReqVO 分页查询
     * @return 应急预案管理分页
     */
    PageResult<ProposalDO> getProposalPage(ProposalPageReqVO pageReqVO);

    /**
     * 获得应急预案管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急预案管理列表
     */
    List<ProposalDO> getProposalList(ProposalExportReqVO exportReqVO);
    /**
     * 根据字典类型获得应急预案关联的队伍列表或者物资列表
     *
     * @param pageReqVO 参数
     * @return 应急预案管理
     */
    CommonResult getDeByProposalId(ProposalDetailsPageReqVO pageReqVO);

    /**
     * 根据字典类型获得应急预案关联的队伍列表或者物资列表
     *
     * @param exportReqVO 参数
     * @return 应急预案管理
     */
    void exportExcel(ProposalExportReqVO exportReqVO, HttpServletResponse response);
    /**
     * BIM应急资源管理
     *
     * @param
     * @return 应急预案管理
     */
    List<EmergencyInfoRespDTO> getEmergencyInfo();
}
