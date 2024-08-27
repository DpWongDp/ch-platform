package com.sn.platform.module.maintenance.controller.admin.rotaduty.excel.listen;

import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyImportVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeExportReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import com.sn.platform.module.maintenance.dal.mysql.rotaduty.RotaDutyMapper;
import com.sn.platform.module.maintenance.service.rotatype.RotaTypeService;
import com.sn.platform.module.maintenance.utils.CheckParametersUtil;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

@Slf4j
public class RotaDutyImportListener extends AnalysisEventListener<RotaDutyImportVO> {
    private AdminUserApi  adminUserApi;

    private DeptApi deptApi;

    private RotaDutyDO rotaDuty;

    private RotaTypeService rotaTypeService;

    private RotaDutyMapper rotaDutyMapper;
    private List<RotaDutyDO> list = new ArrayList<>();

    private List<String> execlDeviceCodeList = new ArrayList<>();
    /**
     * 批处理阈值500
     */
    private static final int BATCH_COUNT = 100;

    private static boolean unImport = true;
    private static StringBuffer exceptionStringBuffer = new StringBuffer();

    public RotaDutyImportListener(AdminUserApi adminUserApi, DeptApi deptApi, RotaDutyDO rotaDuty, RotaDutyMapper rotaDutyMapper, RotaTypeService rotaTypeService) {
        this.adminUserApi = adminUserApi;
        this.deptApi = deptApi;
        this.rotaDuty = rotaDuty;
        this.rotaDutyMapper = rotaDutyMapper;
        this.rotaTypeService = rotaTypeService;
    }

    @Override
    public void invoke(RotaDutyImportVO dutyImportVO, AnalysisContext analysisContext) {
        try {
            CheckParametersUtil.getInstance()
                    .put(dutyImportVO.getDutyTime(), "排班时间")
                    .put(dutyImportVO.getDutyUser(), "值班人员")
                    .put(dutyImportVO.getTypeId(), "值班班次").checkParameter();
            if (StringUtils.isNotBlank(dutyImportVO.getDutyTime())) {
                rotaDuty.setDutyTime(DateUtil.parse(dutyImportVO.getDutyTime().replace("/", "-").concat(" 00:00:00"), "yyyy-MM-dd HH:mm:ss"));
            }
            BeanUtils.copyProperties(dutyImportVO, rotaDuty);
            RotaDutyDO importDevice = new RotaDutyDO();
            BeanUtils.copyProperties(rotaDuty, importDevice);
            AdminUserRespDTO admin= adminUserApi.getFromNickName(dutyImportVO.getDutyUser()).getCheckedData();
            if (admin.getDeptId()!=null ) {
                importDevice.setDutyUser(admin.getId());
                importDevice.setDutyUserName(admin.getNickname());
                importDevice.setDutyUserNumber(admin.getMobile());
                if (admin.getDeptId()!=null){
                    DeptRespDTO dept = deptApi.getDept(admin.getDeptId()).getCheckedData();
                    importDevice.setDutyUserDepartment(String.valueOf(dept.getName()));
                }
            }else {
                exceptionStringBuffer.append(dutyImportVO.getDutyUser()).append("用户名称不存在!\n");
                unImport = false;
            }
            RotaTypeExportReqVO exportReqVO = new RotaTypeExportReqVO();
            exportReqVO.setName(dutyImportVO.getTypeId());
            List<RotaTypeDO> rotaTypeList = rotaTypeService.getRotaTypeList(exportReqVO);
            if (rotaTypeList.size() > 0) {
                importDevice.setTypeId(String.valueOf(rotaTypeList.get(0).getId()));
            }
            //检验数据是否存在
            RotaTypeExportReqVO exportTotalReqVO = new RotaTypeExportReqVO();
            exportTotalReqVO.setName(dutyImportVO.getTypeId());
            exportTotalReqVO.setIsEnable((byte) 0);
            List<RotaTypeDO> rotaTypeTotalList = rotaTypeService.getRotaTypeList(exportTotalReqVO);
            if (rotaTypeTotalList.size()>0){
                exceptionStringBuffer.append(dutyImportVO.getDutyUser()).append("该班次未启用,请重新选择班次\n");
                unImport = false;
            }
            //检验数据是否存在
            LambdaQueryWrapper<RotaDutyDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true,RotaDutyDO::getDutyUser,importDevice.getDutyUser());
            lqw.eq(true,RotaDutyDO::getDutyTime,importDevice.getDutyTime());
            lqw.eq(true,RotaDutyDO::getTypeId,importDevice.getTypeId());
            Long total = rotaDutyMapper.selectCount(lqw);
            if (total > 0){
                exceptionStringBuffer.append(dutyImportVO.getDutyUser()).append("该用户的值班信息已存在,请勿重复新增！!\n");
                unImport = false;
            }
            //将数据添加到List集合
            list.add(importDevice);
        } catch (Exception e) {
            releaseResources();
            e.printStackTrace();
            throw new ServiceException(300, e.getMessage());
        }
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        try {
            //验证导入表数据是否存在重复
            Set<RotaDutyDO> set=new HashSet<>(list);
            if (set.size() != list.size()){
                exceptionStringBuffer.append("表中存在重复数据.");
                throw exception( exceptionStringBuffer.toString());
            }
            log.debug("开始保存数据");
            if (list.size() > 0 && unImport) {
                list = list.stream().filter(Objects::nonNull).collect(Collectors.toList());
                rotaDutyMapper.insertBatch(list);
                return;
            }
            exceptionStringBuffer.append("请重新检查文件后再导入");
            throw exception( exceptionStringBuffer.toString());
        } finally {
            releaseResources();
        }
    }
    /**
     *
     * */
    private void releaseResources(){
        exceptionStringBuffer.delete(0, exceptionStringBuffer.length());
        unImport = true;
        this.list.clear();
    }
}
