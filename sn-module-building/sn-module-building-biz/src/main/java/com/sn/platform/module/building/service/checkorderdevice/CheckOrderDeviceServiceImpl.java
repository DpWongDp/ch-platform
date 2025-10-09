package com.sn.platform.module.building.service.checkorderdevice;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckDeviceExcelRespVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDeviceExcelRespVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.checkorderdevice.CheckOrderDeviceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.CHECK_ORDER_DEVICE_NOT_EXISTS;

/**
 * 资产盘点设备 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class CheckOrderDeviceServiceImpl implements CheckOrderDeviceService {

    @Resource
    private CheckOrderDeviceMapper checkOrderDeviceMapper;
    @Resource
    private AccountService accountService;
    @Resource
    private CheckOrderService checkOrderService;
    @Resource
    private DictDataApi dictDataApi;
    @Override
    public Long createCheckOrderDevice(CheckOrderDeviceSaveReqVO createReqVO) {
        // 插入
        CheckOrderDeviceDO checkOrderDevice = BeanUtils.toBean(createReqVO, CheckOrderDeviceDO.class);
        checkOrderDeviceMapper.insert(checkOrderDevice);
        // 返回
        return checkOrderDevice.getId();
    }

    @Override
    public void updateCheckOrderDevice(CheckOrderDeviceSaveReqVO updateReqVO) {
        // 校验存在
        validateCheckOrderDeviceExists(updateReqVO.getId());
        // 更新
        CheckOrderDeviceDO updateObj = BeanUtils.toBean(updateReqVO, CheckOrderDeviceDO.class);
        checkOrderDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteCheckOrderDevice(Long id) {
        // 校验存在
        validateCheckOrderDeviceExists(id);
        // 删除
        checkOrderDeviceMapper.deleteById(id);
    }

    private void validateCheckOrderDeviceExists(Long id) {
        if (checkOrderDeviceMapper.selectById(id) == null) {
            throw exception(CHECK_ORDER_DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public CheckOrderDeviceDO getCheckOrderDevice(Long id) {
        return checkOrderDeviceMapper.selectById(id);
    }

    @Override
    public PageResult<CheckOrderDeviceDO> getCheckOrderDevicePage(CheckOrderDevicePageReqVO pageReqVO) {
        PageResult<CheckOrderDeviceDO> orderDeviceDOPageResult = checkOrderDeviceMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(orderDeviceDOPageResult.getList())&&orderDeviceDOPageResult.getList().size()>0){
            orderDeviceDOPageResult.getList().forEach(e->{
                AccountDO accountDO = accountService.getAccount(Long.valueOf(e.getPropertyId()));
                e.setAccountDO(accountDO);
                if (DictTypeConstants.ALARM_HANDLE_NOT_STATUS.toString().equals(e.getStatus().toString())){
                    e.setCheckStatus(DictTypeConstants.ALARM_HANDLE_NOT_STATUS);
                }else{
                    e.setCheckStatus(DictTypeConstants.ALARM_HANDLE_STATUS);
                }

            });
        }
        return orderDeviceDOPageResult;
    }

    @Override
    public PageResult<CheckOrderDeviceDO> getCheckDevicePage(CheckOrderDevicePageReqVO pageReqVO) {
        PageResult<CheckOrderDeviceDO> checkOrderDeviceDOPageResult = checkOrderDeviceMapper.selectLeftPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(checkOrderDeviceDOPageResult.getList())&&checkOrderDeviceDOPageResult.getList().size()>0){
            checkOrderDeviceDOPageResult.getList().stream().forEach(e->{
                CheckOrderDO checkOrderDeviceDO = checkOrderService.getCheckOrder(e.getOrderId());
                if (ObjectUtil.isNotEmpty(checkOrderDeviceDO)){
                    e.setStartTime(checkOrderDeviceDO.getCompleteStartTime());
                    e.setEndTime(checkOrderDeviceDO.getCompleteEndTime());
                }
                e.setCheckOrderDO(checkOrderDeviceDO);
                AccountDO account = accountService.getAccount(Long.valueOf(e.getPropertyId()));
                e.setAccountDO(account);
            });
        }
        return checkOrderDeviceDOPageResult;
    }
    @Override
    public List<CheckDeviceExcelRespVO> getCheckOrderDeviceList(CheckOrderDevicePageReqVO pageReqVO) {
       List<CheckDeviceExcelRespVO> list=new ArrayList<>();
        List<CheckOrderDeviceDO> checkOrderDeviceDOPageResult = checkOrderDeviceMapper.selectCheckOrderList(pageReqVO);
        if (ObjectUtil.isNotEmpty(checkOrderDeviceDOPageResult)&&checkOrderDeviceDOPageResult.size()>0){
            checkOrderDeviceDOPageResult.stream().forEach(e->{
                CheckDeviceExcelRespVO checkDeviceExcelRespVO=new CheckDeviceExcelRespVO();
                AccountDO account = accountService.getAccount(Long.valueOf(e.getPropertyId()));
                if (ObjectUtil.isNotEmpty(account)){
                    if (ObjectUtil.isNotEmpty(account.getRcategoryConfigDO())){
                        checkDeviceExcelRespVO.setPropertyCode(account.getPropertyCode());
                        checkDeviceExcelRespVO.setBrand(account.getRcategoryConfigDO().getBrand());
                        checkDeviceExcelRespVO.setSpecificationModel(account.getRcategoryConfigDO().getSpecificationModel());
                        checkDeviceExcelRespVO.setPropertyName(account.getPropertyName());
                        checkDeviceExcelRespVO.setSpaceName(account.getSpaceName());
                        RcategoryConfigDO rcategoryConfigDO = account.getRcategoryConfigDO();
                        if (ObjectUtil.isNotNull(rcategoryConfigDO)) {
                            checkDeviceExcelRespVO.setPropertyType(rcategoryConfigDO.getTypeName());
                        }
                        CommonResult<DictDataRespDTO> propertyCheckDeviceStatus = dictDataApi.getDictData("property_check_device_status", e.getStatus().toString());
                        if (propertyCheckDeviceStatus.isSuccess()){
                            checkDeviceExcelRespVO.setStatusName(propertyCheckDeviceStatus.getData().getLabel());
                        }
                        checkDeviceExcelRespVO.setRemarks(e.getRemarks());
                    }
                    list.add(checkDeviceExcelRespVO);
                }

                CheckOrderDO checkOrderDeviceDO = checkOrderService.getCheckOrder(e.getOrderId());
                e.setCheckOrderDO(checkOrderDeviceDO);
                e.setAccountDO(account);
            });
        }
        return list;
    }

    @Override
    public List<CheckOrderDeviceExcelRespVO> getCheckDeviceList(CheckOrderDevicePageReqVO pageReqVO) {
        List<CheckOrderDeviceExcelRespVO> voList=new ArrayList<>();
        PageResult<CheckOrderDeviceDO> checkOrderDeviceDOPageResult = checkOrderDeviceMapper.selectLeftPage(pageReqVO);
        List<CheckOrderDeviceDO> list = checkOrderDeviceDOPageResult.getList();
        if (ObjectUtil.isNotEmpty(list)&& !list.isEmpty()){
            list.forEach(e->{
                CheckOrderDeviceExcelRespVO excelRespVO=new CheckOrderDeviceExcelRespVO();
                CheckOrderDO checkOrderDeviceDO = checkOrderService.getCheckOrder(e.getOrderId());
                if (ObjectUtil.isNotEmpty(checkOrderDeviceDO)){
                    excelRespVO.setStartTime(checkOrderDeviceDO.getCompleteStartTime());
                    excelRespVO.setEndTime(checkOrderDeviceDO.getCompleteEndTime());
                    excelRespVO.setOrderNumberName(checkOrderDeviceDO.getPlanName());
                    excelRespVO.setOrderNumber(checkOrderDeviceDO.getOrderNumber());
                }
                AccountDO account = accountService.getAccount(Long.valueOf(e.getPropertyId()));
                if (ObjectUtil.isNotEmpty(account)){
                    excelRespVO.setBrand(account.getRcategoryConfigDO().getBrand());
                    excelRespVO.setSpaceName(account.getSpaceName());
                    excelRespVO.setSpecificationModel(account.getRcategoryConfigDO().getSpecificationModel());
                    excelRespVO.setPropertyCode(account.getPropertyCode());
                    excelRespVO.setPropertyName(account.getPropertyName());
                    excelRespVO.setTypeName(account.getRcategoryConfigDO().getTypeName());
                    if (ObjectUtil.isNotEmpty(account.getRfidConfigDO())){
                        //excelRespVO.setRfidCode(account.getRfidConfigDO().getRfidCode());
                    }

                    CommonResult<DictDataRespDTO> propertyCheckDeviceStatus = dictDataApi.getDictData("property_check_device_status", e.getStatus().toString());
                    if (propertyCheckDeviceStatus.isSuccess()){
                        excelRespVO.setStatusName(propertyCheckDeviceStatus.getData().getLabel());
                    }
                }
                voList.add(excelRespVO);
            });
        }
        return voList;
    }
}