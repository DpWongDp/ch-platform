package com.sn.platform.module.building.util.excel.listen;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountSaveReqVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountTemplateExcelRespVO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.rcategoryconfig.RcategoryConfigMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.util.CheckParametersUtil;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author lg
 */
@Slf4j
public class AccountImportListener extends AnalysisEventListener<AccountTemplateExcelRespVO> {
    private AccountService accountService;
    private AdminUserApi adminUserApi;
    private List<String> deviceCodeList;
    private DeptApi deptApi;

    private List<String> execlDeviceCodeList = new ArrayList<>();
    private List<AccountSaveReqVO> list = new ArrayList<>();
    /**
     * 批处理阈值500
     */
    private static final int BATCH_COUNT = 100;

    private static boolean unImport = true;
    private static StringBuffer exceptionStringBuffer = new StringBuffer();
    private RcategoryConfigMapper rcategoryConfigMapper;
    public AccountImportListener(AccountService accountService, List<String> deviceCodeList, RcategoryConfigMapper rcategoryConfigMapper,AdminUserApi adminUserApi,DeptApi deptApi) {
        this.accountService = accountService;
        this.deviceCodeList=deviceCodeList;
        this.rcategoryConfigMapper=rcategoryConfigMapper;
        this.adminUserApi=adminUserApi;
        this.deptApi=deptApi;
    }

    @Override
    public void invoke(AccountTemplateExcelRespVO categoryVO, AnalysisContext analysisContext) {
        try {
            CheckParametersUtil.getInstance()
                    .put(categoryVO.getPropertyCode(), "资产编号")
                    .put(categoryVO.getPropertyName(), "资产名称")
                    .put(categoryVO.getPropertyTypeName(), "资产品类")
                    .put(categoryVO.getConfigName(), "配置")
                    .put(categoryVO.getOriginalValue(), "原值")
                    .put(categoryVO.getPurchaseTime(), "采购日期")
                    .put(categoryVO.getWarrantyTime(),"保修期(月)")
                    .put(categoryVO.getRemarks(), "选件描述")
                    .put(categoryVO.getUserName(),"挂账人账号").checkParameter();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-M-d H:m:s");
            AccountSaveReqVO accountSaveReqVO = BeanUtils.toBean(categoryVO, AccountSaveReqVO.class);
            if (StringUtils.isNotBlank(categoryVO.getPurchaseTime())) {
                accountSaveReqVO.setPurchaseTime(LocalDateTime.parse(categoryVO.getPurchaseTime().replace("/","-").concat(" 00:00:00"), formatter));
            }
            boolean contains = deviceCodeList.contains(categoryVO.getPropertyCode());
            if (contains) {
                exceptionStringBuffer.append(categoryVO.getPropertyCode()).append("设备编号已存在!\n");
                unImport = false;
            }
            if (execlDeviceCodeList.contains(categoryVO.getPropertyCode())) {
                exceptionStringBuffer.append(categoryVO.getPropertyCode()).append("设备编号已重复存在文件中!\n");
                unImport = false;
            } else {
                execlDeviceCodeList.add(categoryVO.getPropertyCode());
            }

            //根据品类名称查询品类信息
            LambdaQueryWrapper<RcategoryConfigDO> lqw= Wrappers.lambdaQuery();
            lqw.eq(true,RcategoryConfigDO::getRcategoryName,categoryVO.getPropertyTypeName());

            RcategoryConfigDO rcategoryConfigDO=rcategoryConfigMapper.selectOne(lqw);
            accountSaveReqVO.setStatus(DictTypeConstants.PROPERTY_USE_LEAVE_STATUS);
            accountSaveReqVO.setStoreStatus(0);
            //如果查询出数据,则有
            if (ObjectUtil.isNotEmpty(rcategoryConfigDO)){
                accountSaveReqVO.setPropertyTypeId(rcategoryConfigDO.getId());
            }else{
                exceptionStringBuffer.append(categoryVO.getPropertyCode()).append("设备品类未找到!\n");
                unImport = false;
            }

            //查找挂账人信息
            CommonResult<AdminUserRespDTO> fromName = adminUserApi.getFromName(categoryVO.getUserName());
            if (ObjectUtil.isNotEmpty(fromName)&&ObjectUtil.isNotEmpty(fromName.getData())){
                accountSaveReqVO.setUserId(fromName.getData().getId());
                accountSaveReqVO.setUserName(categoryVO.getUserName());
                accountSaveReqVO.setNickname(fromName.getData().getNickname());
                accountSaveReqVO.setUserDeptId(fromName.getData().getDeptId());
                CommonResult<DeptRespDTO> dept = deptApi.getDept(fromName.getData().getDeptId());
                if (ObjectUtil.isNotEmpty(dept)&&ObjectUtil.isNotEmpty(dept.getData())){
                    accountSaveReqVO.setUserDeptName(dept.getData().getName());
                }

            }else{
                exceptionStringBuffer.append(categoryVO.getPropertyCode()).append("挂账信息未找到!\n");
                unImport = false;
            }


            //将数据添加到List集合
            list.add(accountSaveReqVO);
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
            log.debug("开始保存数据");
            if (list.size() > 0 && unImport) {
                list = list.stream().filter(Objects::nonNull).collect(Collectors.toList());
                Boolean insert = accountService.insertBatch(list);
                return;
            }
            exceptionStringBuffer.append("请重新检查文件后再导入");
            throw exception(exceptionStringBuffer.toString());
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
