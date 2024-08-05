package com.sn.platform.module.emergency.service.proposal;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyInfoRespDTO;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.*;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesExcelVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamExcelVO;
import com.sn.platform.module.emergency.convert.proposal.ProposalConvert;
import com.sn.platform.module.emergency.convert.supplies.SuppliesConvert;
import com.sn.platform.module.emergency.convert.team.TeamConvert;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import com.sn.platform.module.emergency.dal.mysql.drilllogs.DrillLogsMapper;
import com.sn.platform.module.emergency.dal.mysql.proposal.ProposalMapper;
import com.sn.platform.module.emergency.dal.mysql.proposaluser.ProposalUserMapper;
import com.sn.platform.module.emergency.dal.mysql.supplies.SuppliesMapper;
import com.sn.platform.module.emergency.dal.mysql.team.TeamMapper;
import com.sn.platform.module.emergency.dal.mysql.teamuser.TeamUserMapper;
import com.sn.platform.module.emergency.enums.BimTypeConstants;
import com.sn.platform.module.emergency.enums.DataTypeConstants;
import com.sn.platform.module.emergency.enums.DictTypeConstants;
import com.sn.platform.module.emergency.service.supplies.SuppliesService;
import com.sn.platform.module.emergency.service.team.TeamService;
import com.sn.platform.module.emergency.utils.RpcUtils;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.PROPOSAL_CODE_REPEAT;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.PROPOSAL_NOT_EXISTS;

/**
 * 应急预案管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ProposalServiceImpl implements ProposalService {

    @Resource
    private ProposalMapper proposalMapper;
    @Resource
    private ProposalUserMapper  proposalUserMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private RpcUtils rpcUtils;
    @Resource
    private FileApi fileApi;
    @Resource
    private TeamUserMapper teamUserMapper;
    @Resource
    private TeamService teamService;
    @Resource
    private SuppliesService suppliesService;
    @Resource
    private DrillLogsMapper drillLogsMapper;
    @Resource
    private SuppliesMapper suppliesMapper;
    @Resource
    private TeamMapper teamMapper;


    @Override
    public Long createProposal(ProposalCreateReqVO createReqVO) {
        LambdaQueryWrapper<ProposalDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,ProposalDO::getEmergencyProposalCode,createReqVO.getEmergencyProposalCode());
        if (proposalMapper.selectCount(lqw)>0){
            throw exception(PROPOSAL_CODE_REPEAT);
        }
        // 插入
        ProposalDO proposal = ProposalConvert.INSTANCE.convert(createReqVO);
        proposalMapper.insert(proposal);
        List<ProposalUserDO> list=new ArrayList<>();
        list.addAll(createReqVO.getDeputPeopleList());
        list.addAll(createReqVO.getOrderPeopleList());
        list.addAll(createReqVO.getJoinUnitList());
        list.addAll(createReqVO.getSuppliesList());
        list.addAll(createReqVO.getTeamList());
        list.stream().forEach(e->{
            e.setEmergencyProposalId(proposal.getId());
        });
        //插入人员数据
        proposalUserMapper.insertBatch(list);
        // 返回
        return proposal.getId();
    }

    @Override
    public void updateProposal(ProposalUpdateReqVO updateReqVO) {
        // 校验存在
        validateProposalExists(updateReqVO.getId());
        LambdaQueryWrapper<ProposalDO> lqws=Wrappers.lambdaQuery();
//        //验证应急预案编号重复
//        lqws.eq(true,ProposalDO::getEmergencyProposalCode,updateReqVO.getEmergencyProposalCode());
//        if (proposalMapper.selectCount(lqws)>0){
//            throw exception(PROPOSAL_CODE_REPEAT);
//        }
        // 更新
        ProposalDO updateObj = ProposalConvert.INSTANCE.convert(updateReqVO);
        proposalMapper.updateById(updateObj);
        List<ProposalUserDO> list=proposalUserList(updateReqVO);
        LambdaQueryWrapper<ProposalUserDO> lqw=Wrappers.lambdaQuery();
        proposalUserMapper.delete(lqw.eq(true,ProposalUserDO::getEmergencyProposalId,updateReqVO.getId()));
        //插入人员数据
        proposalUserMapper.insertBatch(list);
    }
    public List<ProposalUserDO> proposalUserList(ProposalUpdateReqVO updateReqVO){
        List<ProposalUserDO> list=new ArrayList<>();
       if(ObjectUtils.isNotEmpty(updateReqVO.getDeputPeopleList())) {
            list.addAll(updateReqVO.getDeputPeopleList());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getOrderPeopleList())){
            list.addAll(updateReqVO.getOrderPeopleList());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getJoinUnitList())){
            list.addAll(updateReqVO.getJoinUnitList());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getSuppliesList())){
            list.addAll(updateReqVO.getSuppliesList());
        }
        if (ObjectUtils.isNotEmpty(updateReqVO.getTeamList())){
            list.addAll(updateReqVO.getTeamList());
        }
        if (list.size()>0){
            list.stream().forEach(e->{
                e.setEmergencyProposalId(updateReqVO.getId());
            });
        }
        return list;
    }

    @Override
    public void deleteProposal(Long id) {
        // 校验存在
        validateProposalExists(id);
        // 删除
        proposalMapper.deleteById(id);
        //删除相关人员,物资,队伍
        LambdaQueryWrapper<ProposalUserDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,ProposalUserDO::getEmergencyProposalId,id);
        proposalUserMapper.delete(lqw);
    }

    @Override
    public void deleteTeamByBatchIds(String ids) {
        try {
            if (StringUtils.isNotEmpty(ids)) {
                String[] idArray = ids.split(",");
                for (String id : idArray) {
                    this.deleteProposal(Long.valueOf(id));
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void validateProposalExists(Long id) {
        if (proposalMapper.selectById(id) == null) {
            throw exception(PROPOSAL_NOT_EXISTS);
        }
    }

    @Override
    public ProposalDO getProposal(Long id) {
        ProposalDO proposalDO=proposalMapper.selectById(id);
        System.out.println(proposalDO);
        if (proposalDO!=null){
            LambdaQueryWrapper<ProposalUserDO> lqw= Wrappers.lambdaQuery();
            lqw.eq(true,ProposalUserDO::getEmergencyProposalId,id);
            lqw.eq(true,ProposalUserDO::getDeleted,0);
            List<ProposalUserDO> userDOList=proposalUserMapper.selectList(lqw);
            if (userDOList.size()>0){
                userDOList.stream().collect(Collectors.groupingBy(ProposalUserDO::getType, Collectors.toList()))
                        .forEach((accountId, shopProductVoList) -> {
                            System.out.println(accountId);
                            switch (accountId){
                                case DataTypeConstants.PERSONNEL_DEPUT_PEOPLE_TYPE:proposalDO.setDeputPeopleList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_ORDER_PEOPLE_TYPE:proposalDO.setOrderPeopleList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_JOIN_UNIT_TYPE:proposalDO.setJoinUnitList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_TEAM_PROPLE_TYPE:proposalDO.setOrderPeopleList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_MATERIALS_PROPLE_TYPE:proposalDO.setJoinUnitList(shopProductVoList);break;
                                default:break;
                            }
                        });
            }
            //获取fileList
                proposalDO.setFileList(fileApi.getFileData(proposalDO.getFileUrl()).getData());
        }
        return proposalDO;
    }

    @Override
    public ProposalRespVO getProposalByRespVO(Long id) {
        ProposalDO proposalDO=proposalMapper.selectById(id);
        ProposalRespVO respVO=ProposalConvert.INSTANCE.convert(proposalDO);
        if (respVO!=null){
            LambdaQueryWrapper<ProposalUserDO> lqw= Wrappers.lambdaQuery();
            lqw.eq(true,ProposalUserDO::getEmergencyProposalId,id);
            lqw.eq(true,ProposalUserDO::getDeleted,0);
            List<ProposalUserDO> userDOList=proposalUserMapper.selectList(lqw);
            if (userDOList.size()>0){
                userDOList.stream().collect(Collectors.groupingBy(ProposalUserDO::getType, Collectors.toList()))
                        .forEach((accountId, shopProductVoList) -> {
                            System.out.println(accountId);
                            switch (accountId){
                                case DataTypeConstants.PERSONNEL_DEPUT_PEOPLE_TYPE:respVO.setDeputPeopleList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_ORDER_PEOPLE_TYPE:respVO.setOrderPeopleList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_JOIN_UNIT_TYPE:respVO.setJoinUnitList(shopProductVoList);break;
                                case DataTypeConstants.PERSONNEL_TEAM_PROPLE_TYPE:respVO.setSuppliesList(this.coventSupplies(shopProductVoList));break;
                                case DataTypeConstants.PERSONNEL_MATERIALS_PROPLE_TYPE:respVO.setTeamList(this.coventTeam(shopProductVoList));break;
                                default:break;
                            }
                        });
            }
            //获取fileList
            respVO.setFileList(fileApi.getFileData(proposalDO.getFileUrl()).getData());
        }
        return respVO;
    }

    @Override
    public List<ProposalDO> getProposalList(Collection<Long> ids) {
        return proposalMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProposalDO> getProposalPage(ProposalPageReqVO pageReqVO) {
        PageResult<ProposalDO> pageResult=proposalMapper.selectPage(pageReqVO);
        pageResult.setList(proposalRefactorList(pageResult.getList()));
        return pageResult;
    }

    @Override
    public List<ProposalDO> getProposalList(ProposalExportReqVO exportReqVO) {
        return proposalMapper.selectList(exportReqVO);
    }
    @Override
    public CommonResult getDeByProposalId(ProposalDetailsPageReqVO pageReqVO) {
        if (DictTypeConstants.EMERGENCY_SUPPLIES_TYPE.equals(pageReqVO.getType())){
            PageResult<SuppliesDO> suppliesResult=proposalUserMapper.selectPageSuppliesDO(pageReqVO);
            suppliesResult.setList(rpcUtils.suppliesRefactorList(suppliesResult.getList()));
            return CommonResult.success(suppliesResult);
        }else{
            PageResult<TeamDO> teamResult=proposalUserMapper.selectPageTeamDO(pageReqVO);
            teamResult.setList(rpcUtils.teamRefactorList(teamResult.getList()));
            return CommonResult.success(proposalUserMapper.selectPageTeamDO(pageReqVO));
        }

    }

    @Override
    public void exportExcel(ProposalExportReqVO exportReqVO, HttpServletResponse response) {
       List<ProposalDO> list=new ArrayList<>();
        ProposalDO proposalDO=proposalMapper.selectById(exportReqVO.getId());
        list.add(proposalDO);
           //处理关联的物资和队伍
           List<TeamDO> teamDOList=proposalUserMapper.selectListTeamDO(proposalDO.getId());
           List<SuppliesDO> suppliesDOList=proposalUserMapper.selectListSuppliesDO(proposalDO.getId());
          //处理关联的队员
           proposal(proposalDO);
        ExcelWriter excelWriter = null;
        try {
            List<ProposalExcelVO> datas = ProposalConvert.INSTANCE.convertList02(this.proposalRefactorList(list));
            excelWriter = EasyExcel.write(response.getOutputStream(), ProposalExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
         WriteSheet sheet = EasyExcel.writerSheet(0, "应急预案管理").build();
            excelWriter.write(datas,sheet);
            List<SuppliesExcelVO> suppliesExcelVOList = SuppliesConvert.INSTANCE.convertList02(rpcUtils.suppliesRefactorLists(suppliesDOList,proposalDO.getEmergencyProposalCode()));

            WriteSheet sheet3 = EasyExcel.writerSheet(1, "应急物资").head(SuppliesExcelVO.class).build();
            excelWriter.write(suppliesExcelVOList,sheet3);
       List<TeamExcelVO> teamExcelVOList = TeamConvert.INSTANCE.convertList02(teamDOLists(teamDOList,proposalDO.getEmergencyProposalCode()));
      WriteSheet sheet2 = EasyExcel.writerSheet(2, "应急队伍").head(TeamExcelVO.class).build();
            excelWriter.write(teamExcelVOList,sheet2);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
    }

    @Override
    public List<EmergencyInfoRespDTO> getEmergencyInfo() {
        List<EmergencyInfoRespDTO> list=new ArrayList<>();
        EmergencyInfoRespDTO emergencyInfoRespDTO=new EmergencyInfoRespDTO();
        emergencyInfoRespDTO.setFrom(BimTypeConstants.EMERGENCY_PROPOSAL);
        emergencyInfoRespDTO.setType(proposalMapper.selectCount()+BimTypeConstants.INDIVIDUAL);
        emergencyInfoRespDTO.setName("");
        emergencyInfoRespDTO.setTime("");
        EmergencyInfoRespDTO emergencyInfoRespDTO1=new EmergencyInfoRespDTO();
        emergencyInfoRespDTO1.setFrom(BimTypeConstants.EMERGENCY_SUPPLIES);
        emergencyInfoRespDTO1.setType(suppliesMapper.selectCount()+BimTypeConstants.PIECE);
        emergencyInfoRespDTO1.setName("");
        emergencyInfoRespDTO1.setTime("");
        EmergencyInfoRespDTO emergencyInfoRespDTO2=new EmergencyInfoRespDTO();
        emergencyInfoRespDTO2.setFrom(BimTypeConstants.EMERGENCY_TEAM);
        emergencyInfoRespDTO2.setType(teamMapper.selectCount()+BimTypeConstants.BRANCH);
        emergencyInfoRespDTO2.setName("");
        emergencyInfoRespDTO2.setTime("");
        list.add(emergencyInfoRespDTO);
        list.add(emergencyInfoRespDTO1);
        list.add(emergencyInfoRespDTO2);
        return list;
    }

    public List<ProposalDO> proposalRefactorList(List<ProposalDO> list){
        if (list.size()>0){
            list.stream().forEach(e->{
                AdminUserRespDTO data = adminUserApi.getUser(e.getMajorPeopleId()).getData();
                e.setMajorPeopleName(ObjectUtils.isNotEmpty(data)?data.getNickname():null);
                if (e.getStatus()!=0){
                    e.setStatusName("是");
                }else {
                    e.setStatusName("否");
                }

                e.setEmergencyProposalTypeName(dictDataApi.getDictData(DictTypeConstants.EMERGENCY_PROPOSAL_TYPE,String.valueOf(e.getEmergencyProposalType())).getData().getLabel());
                e.setAccidentTypeName(dictDataApi.getDictData(DictTypeConstants.KNOWL_INCIDENT_TYPE,String.valueOf(e.getAccidentType())).getData().getLabel());
            });
        }
        return list;
    }

    public ProposalDO proposal(ProposalDO proposalDO){
        LambdaQueryWrapper<ProposalUserDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,ProposalUserDO::getEmergencyProposalId,proposalDO.getId());
        List<ProposalUserDO> userDOList= proposalUserMapper.selectList(lqw);
        if (userDOList.size()>0){
            userDOList.stream().collect(Collectors.groupingBy(ProposalUserDO::getType, Collectors.toList()))
                    .forEach((accountId, shopProductVoList) -> {
                        switch (accountId){
                            case DataTypeConstants.PERSONNEL_DEPUT_PEOPLE_TYPE:proposalDO.setDeputPeopleExcelList(voListToString(shopProductVoList, DataTypeConstants.DEPUT_PEOPLE_EXCEL_LIST));break;
                            case DataTypeConstants.PERSONNEL_ORDER_PEOPLE_TYPE:proposalDO.setOrderPeopleExcelList(voListToString(shopProductVoList,DataTypeConstants.ORDER_PEOPLE_EXCEL_LIST));break;
                            case DataTypeConstants.PERSONNEL_JOIN_UNIT_TYPE:proposalDO.setJoinUnitExcelList(voListToString(shopProductVoList,DataTypeConstants.JOIN_UNIT_EXCEL_LIST));break;
                            default:break;
                        }
                    });
        }
        return proposalDO;
    }

    public List<TeamDO> coventTeam(List<ProposalUserDO> list){
        List<TeamDO> userDOList=new ArrayList<>();
        list.stream().forEach(e->{
         TeamDO teamDO=   teamService.getTeam(e.getRelationId());
            if (teamDO!=null){
                userDOList.add(teamService.getTeam(e.getRelationId()));
            }

        });
        return rpcUtils.teamRefactorList(userDOList);
    }
    public List<SuppliesDO> coventSupplies(List<ProposalUserDO> list){
        List<SuppliesDO> suppliesDOList=new ArrayList<>();
        list.stream().forEach(e->{
            SuppliesDO suppliesDO=suppliesService.getSupplies(e.getRelationId());
            if (suppliesDO!=null){
                suppliesDOList.add(suppliesDO);
            }

        });
        return rpcUtils.suppliesRefactorList(suppliesDOList);
    }
    public List<TeamDO> teamDOLists(List<TeamDO> list,String emergencyProposalCode){
        list.stream().forEach(e->{
            e.setEmergencyProposalId(emergencyProposalCode);
            DictDataRespDTO dictDataRespDTO=dictDataApi.getDictData(DictTypeConstants.EMERGENCY_TEAM_TYPE,String.valueOf(e.getTeamType())).getData();
            e.setTeamTypeName(dictDataRespDTO!=null?dictDataRespDTO.getLabel():null);
            AdminUserRespDTO data = adminUserApi.getUser(e.getMajorPeopleId()).getData();
            e.setMajorPeopleName(data!=null?data.getNickname():null);
            AdminUserRespDTO dataDeputy = adminUserApi.getUser(e.getDeputyPeopleId()).getData();
            e.setDeputyPeopleName(dataDeputy!=null?dataDeputy.getNickname():null);
            LambdaQueryWrapper<TeamUserDO> lqw=Wrappers.lambdaQuery();
            lqw.eq(true,TeamUserDO::getEmergencyTeamId,e.getId());
            List<TeamUserDO> teamUserDOList=teamUserMapper.selectList(lqw);
           StringBuffer stringBuffer=new StringBuffer();
            if (teamUserDOList.size()>0){
                for (int i=0;i<teamUserDOList.size();i++){
                    int k=i+1;
                    stringBuffer.append(DataTypeConstants.TEAM_PROPLE_EXCEL_LIST+k).append("的名字:")
                            .append(ObjectUtils.isNotEmpty(adminUserApi.getUser(Long.valueOf(teamUserDOList.get(i).getUserId())).getData())?adminUserApi.getUser(Long.valueOf(teamUserDOList.get(i).getUserId())).getData().getNickname():null)
                            .append(",")
                            .append(DataTypeConstants.TEAM_PROPLE_EXCEL_LIST+k)
                            .append("的电话:")
                            .append(StringUtils.isNotEmpty(teamUserDOList.get(i).getUserTel())?teamUserDOList.get(i).getUserTel():"无"+"。")
                            .append("\n");
                }
             e.setTeamPropleExcelList(stringBuffer.toString());
            }

        });
        return list;
    }
    public String voListToString(List<ProposalUserDO> productVoList,String type){
       StringBuffer stringBuffer=new StringBuffer();
       if (productVoList.size()>0){
           for (int i=0;i<productVoList.size();i++){
               int k=i+1;
               stringBuffer.append(type+k).append("的名字:");
               if (!DataTypeConstants.JOIN_UNIT_EXCEL_LIST.equals(type)){
                   stringBuffer.append(ObjectUtils.isNotEmpty(adminUserApi.getUser(productVoList.get(i).getUserId()).getData())?adminUserApi.getUser(productVoList.get(i).getUserId()).getData().getNickname():null)
                           .append(",")
                           .append(type+k)
                           .append("的电话:")
                           .append(StringUtils.isNotEmpty(productVoList.get(i).getUserTel())?productVoList.get(i).getUserTel():"无"+"。");
               }else {
                   stringBuffer.append(productVoList.get(i).getJoinUnitName()+",")
                           .append(DataTypeConstants.JOIN_UNIT_EXCEL_LIST+k)
                           .append("的主要负责人:")
                           .append(productVoList.get(i).getJoinUnitUser()+",")
                           .append(DataTypeConstants.JOIN_UNIT_EXCEL_LIST+k)
                           .append("的电话:")
                           .append(StringUtils.isNotEmpty(productVoList.get(i).getJoinUnitTel())?productVoList.get(i).getJoinUnitTel():"无"+"。");
               }
               stringBuffer.append("\n");
           }
       }
       return stringBuffer.toString();
    }
    /**
     * 单元格样式策略
     */
    public  HorizontalCellStyleStrategy getHorizontalCellStyleStrategy(Short fontHeightInPoints) {
        // 内容的策略
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
        // 设置边框
        contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
        contentWriteCellStyle.setBorderTop(BorderStyle.NONE);

        // 配置字体
        WriteFont contentWriteFont = new WriteFont();
        // 字体
        contentWriteFont.setFontName("宋体");
        // 字体大小
        contentWriteFont.setFontHeightInPoints(fontHeightInPoints);
        // 设置加粗
        contentWriteFont.setBold(false);
        contentWriteCellStyle.setWriteFont(contentWriteFont);

        // 【水平居中需要使用以下两行】
        // 设置文字左右居中
        contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        // 设置文字上下居中
        contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        // 设置 自动换行
        contentWriteCellStyle.setWrapped(true);

        // 样式策略
        return new HorizontalCellStyleStrategy(null, contentWriteCellStyle);
    }
}
