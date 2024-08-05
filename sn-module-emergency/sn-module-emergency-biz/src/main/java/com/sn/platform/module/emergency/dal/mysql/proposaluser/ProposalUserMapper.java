package com.sn.platform.module.emergency.dal.mysql.proposaluser;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalDetailsPageReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserExportReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应急预案关联人员 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ProposalUserMapper extends BaseMapperX<ProposalUserDO> {

    default PageResult<ProposalUserDO> selectPage(ProposalUserPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProposalUserDO>()
                .betweenIfPresent(ProposalUserDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProposalUserDO::getEmergencyProposalId, reqVO.getEmergencyProposalId())
                .eqIfPresent(ProposalUserDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ProposalUserDO::getUserTel, reqVO.getUserTel())
                .likeIfPresent(ProposalUserDO::getJoinUnitName, reqVO.getJoinUnitName())
                .eqIfPresent(ProposalUserDO::getJoinUnitUser, reqVO.getJoinUnitUser())
                .eqIfPresent(ProposalUserDO::getType, reqVO.getType())
                .eqIfPresent(ProposalUserDO::getJoinUnitTel, reqVO.getJoinUnitTel())
                .eqIfPresent(ProposalUserDO::getRelationId, reqVO.getRelationId())
                .orderByDesc(ProposalUserDO::getId));
    }

    default List<ProposalUserDO> selectList(ProposalUserExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProposalUserDO>()
                .betweenIfPresent(ProposalUserDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProposalUserDO::getEmergencyProposalId, reqVO.getEmergencyProposalId())
                .eqIfPresent(ProposalUserDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ProposalUserDO::getUserTel, reqVO.getUserTel())
                .likeIfPresent(ProposalUserDO::getJoinUnitName, reqVO.getJoinUnitName())
                .eqIfPresent(ProposalUserDO::getJoinUnitUser, reqVO.getJoinUnitUser())
                .eqIfPresent(ProposalUserDO::getType, reqVO.getType())
                .eqIfPresent(ProposalUserDO::getJoinUnitTel, reqVO.getJoinUnitTel())
                .eqIfPresent(ProposalUserDO::getRelationId, reqVO.getRelationId())
                .orderByDesc(ProposalUserDO::getId));
    }
    default PageResult<TeamDO> selectPageTeamDO(ProposalDetailsPageReqVO reqVO) {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<TeamDO>()
                .selectAll(TeamDO.class)//查询表2的全部字段
                .leftJoin(TeamDO.class, TeamDO::getId, ProposalUserDO::getRelationId)//左查询表2条件为表二的productId=表一的id
                .eq(true,ProposalUserDO::getEmergencyProposalId,reqVO.getId())
                .eq(true,ProposalUserDO::getType,4);
        IPage<TeamDO> page = this.selectJoinPage(new Page<TeamDO>(reqVO.getPageNo(), reqVO.getPageSize()), TeamDO.class, mpjLambdaWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }
    default PageResult<SuppliesDO> selectPageSuppliesDO(ProposalDetailsPageReqVO reqVO) {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<SuppliesDO>()
                .selectAll(SuppliesDO.class)//查询表2的全部字段
                .leftJoin(SuppliesDO.class, SuppliesDO::getId, ProposalUserDO::getRelationId)//左查询表2条件为表二的productId=表一的id
                .eq(true,ProposalUserDO::getEmergencyProposalId,reqVO.getId())
                .eq(true,ProposalUserDO::getType,3);
        IPage<SuppliesDO> page = this.selectJoinPage(new Page<SuppliesDO>(reqVO.getPageNo(), reqVO.getPageSize()), SuppliesDO.class, mpjLambdaWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }
    default List<TeamDO> selectListTeamDO(Long id) {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<TeamDO>()
                .select(ProposalDO::getEmergencyProposalCode)
                .select(ProposalDO::getEmergencyProposalName)
                .selectAll(TeamDO.class)//查询表2的全部字段
                .leftJoin(TeamDO.class, TeamDO::getId, ProposalUserDO::getRelationId)//左查询表2条件为表二的productId=表一的id
                .leftJoin(ProposalDO.class,ProposalDO::getId,ProposalUserDO::getEmergencyProposalId)
                .eq(true,ProposalUserDO::getEmergencyProposalId,id)
                .eq(true,ProposalUserDO::getType,4);
        List<TeamDO> list = this.selectJoinList(TeamDO.class,mpjLambdaWrapper);
        return list;
    }
    default List<SuppliesDO> selectListSuppliesDO(Long id) {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<SuppliesDO>()
                .select(ProposalDO::getEmergencyProposalCode)
                .select(ProposalDO::getEmergencyProposalName)
                .selectAll(SuppliesDO.class)//查询表2的全部字段
                .leftJoin(SuppliesDO.class, SuppliesDO::getId, ProposalUserDO::getRelationId)//左查询表2条件为表二的productId=表一的id
                .leftJoin(ProposalDO.class,ProposalDO::getId,ProposalUserDO::getEmergencyProposalId)
                .eq(true,ProposalUserDO::getEmergencyProposalId,id)
                .eq(true,ProposalUserDO::getType,3);
        List<SuppliesDO> suppliesDOList = this.selectJoinList(SuppliesDO.class,mpjLambdaWrapper);
        return suppliesDOList;
    }
}
