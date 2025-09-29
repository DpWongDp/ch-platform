package com.sn.platform.module.building.service.account;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.esotericsoftware.minlog.Log;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountExcelRespVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountPageReqVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.labelconfig.LabelConfigDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.labelconfig.LabelConfigMapper;
import com.sn.platform.module.building.dal.mysql.rcategoryconfig.RcategoryConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.dal.mysql.typeconfig.TypeConfigMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.service.rcategoryconfig.RcategoryConfigService;
import com.sn.platform.module.building.service.rfidconfig.RfidConfigService;
import com.sn.platform.module.building.util.qrcode.QRcodeImageFont;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ACCOUNT_NOT_EXISTS;

/**
 * 资产台账管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class AccountServiceImpl implements AccountService {

    @Resource
    private AccountMapper accountMapper;
    @Resource
    private RcategoryConfigService rcategoryConfigService;
    @Resource
    private RfidConfigService rfidConfigService;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private RcategoryConfigMapper rcategoryConfigMapper;
    @Resource
    private TypeConfigMapper typeConfigMapper;

    @Resource
    private LabelConfigMapper labelConfigMapper;

    private final String PROPERTY_USE_TYPE = "property_use_status";
    @Value("classpath:QG.png")
    org.springframework.core.io.Resource QG;
    @Value("classpath:QF.png")
    org.springframework.core.io.Resource QF;
    @Resource
    private FileApi fileApi;

    @Override
    public Long createAccount(AccountSaveReqVO createReqVO) {
        //资产编号唯一
        List<AccountDO> accountDOList = accountMapper.selectList(AccountDO::getPropertyCode, createReqVO.getPropertyCode());
        if (CollUtil.isNotEmpty(accountDOList)) {
            throw exception("新增失败！当前资产编号已存在！");
        }
        // 插入
        AccountDO account = BeanUtils.toBean(createReqVO, AccountDO.class);
        // 区分是否入库
        //资产状态：若是原始资产则为”已登记“；若不是则为”待采购“
        if (ObjectUtil.isNotNull(createReqVO.getOriginalAccount()) && 0 == createReqVO.getOriginalAccount()) {
            //采购资产
            account.setStatus(DictTypeConstants.PROPERTY_USE_AWAITING_PURCHASE_STATUS);
        }else{
            //原始资产
            account.setStatus(DictTypeConstants.PROPERTY_USE_LEAVE_STATUS);
        }
        //入库状态（是否已入库）
        account.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_NO_STATUS);
        //是否正在执行
        account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
        //摊销时间(月)-如果入参为null，则设置默认值为1
        if (ObjectUtil.isNull(account.getAmortizationTime())){
            account.setAmortizationTime(1);
        }
        //保修期(月)-如果入参为null，则设置默认值为1
        if (ObjectUtil.isNull(account.getWarrantyTime())){
            account.setWarrantyTime(1);
        }
        accountMapper.insert(account);
        // 返回
        return account.getId();
    }

    @Override
    public Long createAccountData(AccountSaveReqVO createReqVO) {
        //如果采购日期为1970-01-01 08:00:00 就把它刷成null
        if (ObjectUtil.isNotNull(createReqVO.getPurchaseTime())){
            LocalDateTime purchaseTime = createReqVO.getPurchaseTime();
            ZonedDateTime zonedDateTime = purchaseTime.atZone(ZoneId.systemDefault());
            Instant instant = zonedDateTime.toInstant();
            long timestamp = instant.toEpochMilli();
            if (0 == timestamp){
                createReqVO.setPurchaseTime(null);
            }
        }

        // 插入
        Long accountId = this.createAccount(createReqVO);
        StoreResourceDO resourceDO = new StoreResourceDO();
        resourceDO.setPropertyId(accountId);
        resourceDO.setSpaceName(createReqVO.getSpaceName());
        resourceDO.setSpaceId(createReqVO.getSpaceId());
        if (createReqVO.getRfidId() != null) {
            RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(createReqVO.getRfidId());
            resourceDO.setRfidCode(rfidConfig.getRfidCode());
        }
        // 将新增资产轨迹信息
        resourceDO.setType(PropertyEnum.XZ.getDescribe());
        resourceDO.setUseNumber(createReqVO.getPropertyCode());
        resourceDO.setIsDisplay(1);
        storeResourceMapper.insert(resourceDO);
        // 生成标签图
        if (createReqVO.getPropertyLabelId() != null) {
            LabelConfigDO labelConfigDO = labelConfigMapper.selectById(createReqVO.getPropertyLabelId());
            if (ObjectUtil.isNotEmpty(labelConfigDO)) {
                this.createQRCodeById(accountId, labelConfigDO.getLabelType().intValue());
            }
        }
        return accountId;
    }

    @Override
    public void updateAccount(AccountSaveReqVO updateReqVO) {
        // 校验存在
        validateAccountExists(updateReqVO.getId());
        // 更新
        AccountDO updateObj = BeanUtils.toBean(updateReqVO, AccountDO.class);
        accountMapper.updateById(updateObj);
        // 生成标签图
        if (updateReqVO.getPropertyLabelId() != null) {
            LabelConfigDO labelConfigDO = labelConfigMapper.selectById(updateReqVO.getPropertyLabelId());
            if (ObjectUtil.isNotEmpty(labelConfigDO)) {
                this.createQRCodeById(updateReqVO.getId(), labelConfigDO.getLabelType().intValue());
            }
        }
    }

    @Override
    public void deleteAccount(Long id) {
        // 校验存在
        validateAccountExists(id);
        //查询资产是否在流程中，若在则不允许删除
        AccountDO accountDO = accountMapper.selectById(id);
        if (!DictTypeConstants.CURRENT_PROCESS_STATUS_NULL.equals(accountDO.getExecuteStatus())) {
            throw exception("当前资产存在正在处理的流程，不允许删除！");
        }
        // 删除
        accountMapper.deleteById(id);
    }

    @Override
    public void deleteBatchAccount(Set<Long> ids) {
        // 校验存在
        validateDeviceModelHisExists(ids);
        // 删除
        accountMapper.deleteByIds(ids);
    }

    private void validateAccountExists(Long id) {
        if (accountMapper.selectById(id) == null) {
            throw exception(ACCOUNT_NOT_EXISTS);
        }
    }

    @SuppressWarnings("ALL")
    private List<AccountDO> validateDeviceModelHisExists(Set<Long> ids) {
        List<AccountDO> resultList = accountMapper
                .selectList(AccountDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(AccountDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    ACCOUNT_NOT_EXISTS.getCode(),
                    ACCOUNT_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public AccountDO getAccount(Long id) {
        AccountDO accountDO = accountMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(accountDO)) {
            if (accountDO.getPropertyTypeId() != null) {
                RcategoryConfigDO rcategoryConfig = rcategoryConfigService.getRcategoryConfig(accountDO.getPropertyTypeId());
                accountDO.setRcategoryConfigDO(rcategoryConfig);
            }
            if (accountDO.getRfidId() != null) {
                RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(accountDO.getRfidId());
                accountDO.setRfidConfigDO(rfidConfig);
            }
            // 查询摄像头的数据
            if (StringUtils.isNotEmpty(accountDO.getCameraIds())) {
                List<DeviceRespDTO> respDTOList = new ArrayList<>();
                String[] split = accountDO.getCameraIds().split(",");
                for (String s : split) {
                    CommonResult<DeviceRespDTO> device = deviceApi.getDevice(s);
                    respDTOList.add(device.getData());
                }
                accountDO.setAssetsList(respDTOList);
            }
        }
        return accountDO;
    }

    @Override
    public PageResult<AccountDO> getAccountPage(AccountPageReqVO pageReqVO) {
        PageResult<AccountDO> accountDOPageResult = new PageResult<>();
        if (ObjectUtil.isEmpty(pageReqVO.getIsBoundCamera())) {
            pageReqVO.setIsBoundCamera(false);
        }
        if (ObjectUtil.isEmpty(pageReqVO.getIsBoundRfid())) {
            pageReqVO.setIsBoundRfid(false);
        }
        if (ObjectUtil.isEmpty(pageReqVO.getIsScrap())) {
            pageReqVO.setIsScrap(false);
        }
        if (ObjectUtil.isEmpty(pageReqVO.getIsReportLoss())) {
            pageReqVO.setIsReportLoss(false);
        }
        if (ObjectUtil.isEmpty(pageReqVO.getIsTransfer())) {
            pageReqVO.setIsTransfer(false);
        }
        if (StrUtil.isNotBlank(pageReqVO.getPropertyTypeCodeList())){
            //将资产分类code集合处理
        }
        //资产分类id
        if (ObjectUtil.isNotNull(pageReqVO.getTypeId())) {
            //根据资产分类id查询资产品类id集合
            List<Long> categoryIdList = rcategoryConfigMapper.selectListByTypeParentId(pageReqVO.getTypeId());
            if (CollUtil.isEmpty(categoryIdList)) {
                return accountDOPageResult;
            }
            pageReqVO.setCategoryIdList(categoryIdList);
        }
        //资产分类code集合 -> 资产品类id集合
        if (StrUtil.isNotBlank(pageReqVO.getPropertyTypeCodeList())){
            //资产分类code集合
            List<String> typeCodeList = StrUtil.split(pageReqVO.getPropertyTypeCodeList(), StrUtil.COMMA);
            List<Long> categoryIdList = new ArrayList<>();
            if (CollUtil.isNotEmpty(typeCodeList)) {
                typeCodeList.forEach(typeCode -> {
                    //1. 根据资产分类code查资产分类id
                    TypeConfigDO typeConfigDO = typeConfigMapper.selectOne(TypeConfigDO::getTypeCode, typeCode);
                    //2. 根据资产分类id查询该资产分类及其子分类下的资产品类id集合
                    if (ObjectUtil.isNotNull(typeConfigDO)) {
                        List<Long> idList = rcategoryConfigMapper.selectListByTypeParentId(typeConfigDO.getId());
                        if (CollUtil.isNotEmpty(idList)) {
                            categoryIdList.addAll(idList);
                        }
                    }
                });
            }
            pageReqVO.setCategoryIdList(categoryIdList);
        }
        accountDOPageResult = accountMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(accountDOPageResult) && CollectionUtil.isNotEmpty(accountDOPageResult.getList())) {
            List<AccountDO> accountList = accountDOPageResult.getList();
            //判断是否是盘点待选资产
            if (ObjectUtil.isNotNull(pageReqVO.getIsCheck()) && pageReqVO.getIsCheck()){
                accountList = accountList.stream()
                        .filter(accountDO -> ObjectUtil.isNotNull(accountDO.getRfidId()))
                        .toList();
            }
            accountList.forEach(e -> {
                RcategoryConfigDO rcategoryConfig = rcategoryConfigService.getRcategoryConfig(e.getPropertyTypeId());
                e.setRcategoryConfigDO(rcategoryConfig);
            });
        }
        return accountDOPageResult;
    }

    @Override
    public List<StoreResourceDO> getAccountInfo(Long id) {
        LambdaQueryWrapper<StoreResourceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, StoreResourceDO::getPropertyId, id);
        lqw.eq(true, StoreResourceDO::getIsDisplay, 1);
        lqw.orderByDesc(true, StoreResourceDO::getUpdateTime);
        List<StoreResourceDO> list = storeResourceMapper.selectList(lqw);
        if (CollectionUtil.isNotEmpty(list)) {
            list.forEach(e -> {
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getUpdater()));
                if (user.isSuccess()) {
                    if (ObjectUtil.isNotNull(user.getData())) {
                        e.setUpdaterName(user.getData().getNickname());
                    }
                }
            });
        }
        return list;
    }

    @Override
    public List<AccountExcelRespVO> getAccountList(AccountPageReqVO pageReqVO) {
        List<AccountExcelRespVO> respVOList = new ArrayList<>();
        //根据资产类型id查询资产品类
        if (ObjectUtil.isNotNull(pageReqVO.getTypeId())) {
            //根据资产分类id查询资产品类id集合
            List<Long> typeIds = rcategoryConfigMapper.selectListByTypeParentId(pageReqVO.getTypeId());
            if (CollUtil.isEmpty(typeIds)) {
                return respVOList;
            }
            pageReqVO.setCategoryIdList(typeIds);
        }
        List<AccountDO> list = accountMapper.selectListByReqVO(pageReqVO);
        List<Long> propertyTypeIdList = list.stream().map(AccountDO::getPropertyTypeId).distinct().filter(ObjectUtil::isNotNull).toList();
        List<Integer> statusList = list.stream().map(AccountDO::getStatus).distinct().filter(ObjectUtil::isNotNull).toList();
        Map<Integer, DictDataRespDTO> statusMap = statusList.stream().map(status -> {
            CommonResult<DictDataRespDTO> dictData = dictDataApi.getDictData(PROPERTY_USE_TYPE, status.toString());
            return dictData.getData();
        }).collect(Collectors.toMap(DictDataRespDTO::getStatus, s -> s, (existing, replacement) -> existing));

        List<RcategoryConfigDO> rcategoryConfigBatch = rcategoryConfigService.getRcategoryConfigBatch(propertyTypeIdList);
        Map<Long, RcategoryConfigDO> rcategoryConfigMap = rcategoryConfigBatch.stream().collect(Collectors.toMap(RcategoryConfigDO::getId, s -> s));
        if (CollectionUtil.isNotEmpty(list)) {
            list.forEach(e -> {
                AccountExcelRespVO accountExcelRespVO = new AccountExcelRespVO();
                accountExcelRespVO.setPropertyCode(e.getPropertyCode());
                accountExcelRespVO.setPropertyName(e.getPropertyName());
                accountExcelRespVO.setNickname(e.getNickname());
                accountExcelRespVO.setUserName(e.getUserName());
                accountExcelRespVO.setUserDeptName(e.getUserDeptName());
                accountExcelRespVO.setSpaceName(e.getSpaceName());
                RcategoryConfigDO rcategoryConfig = rcategoryConfigMap.get(e.getPropertyTypeId());
                if (ObjectUtil.isNotEmpty(rcategoryConfig)) {
                    accountExcelRespVO.setBrand(rcategoryConfig.getBrand());
                    accountExcelRespVO.setTypeName(rcategoryConfig.getTypeName());
                    accountExcelRespVO.setSpecificationModel(rcategoryConfig.getSpecificationModel());
                }
                DictDataRespDTO dictData = statusMap.get(e.getStatus());
                if (ObjectUtil.isNotNull(dictData)) {
                    accountExcelRespVO.setStatusName(dictData.getLabel());
                }
                respVOList.add(accountExcelRespVO);
            });

        }


        return respVOList;
    }



    @Override
    public List<DeviceRespDTO> getDeviceInfo(Long id) {
        List<DeviceRespDTO> respDTOList = new ArrayList<>();
        AccountDO accountDO = accountMapper.selectById(id);
        // 查询摄像头的数据
        if (StringUtils.isNotEmpty(accountDO.getCameraIds())) {
            String[] split = accountDO.getCameraIds().split(",");
            for (String s : split) {
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(s);
                respDTOList.add(device.getData());
            }
            accountDO.setAssetsList(respDTOList);
        }
        return respDTOList;
    }

    @Override
    public AccountDO getAccountById(Long id) {
        AccountDO accountDO = accountMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(accountDO)) {
            if (accountDO.getPropertyTypeId() != null) {
                RcategoryConfigDO rcategoryConfig = rcategoryConfigService.getRcategoryConfig(accountDO.getPropertyTypeId());
                accountDO.setRcategoryConfigDO(rcategoryConfig);
            }
            if (accountDO.getRfidId() != null) {
                RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(accountDO.getRfidId());
                accountDO.setRfidConfigDO(rfidConfig);
            }
            // 查询摄像头的数据
            if (StringUtils.isNotEmpty(accountDO.getCameraIds())) {
                List<DeviceRespDTO> respDTOList = new ArrayList<>();
                String[] split = accountDO.getCameraIds().split(",");
                for (String s : split) {
                    CommonResult<DeviceRespDTO> device = deviceApi.getDevice(s);
                    respDTOList.add(device.getData());
                }
                accountDO.setAssetsList(respDTOList);
            }
            // 获取标签
            if (accountDO.getPropertyLabelId() != null) {
                LabelConfigDO labelConfigDO = labelConfigMapper.selectById(accountDO.getPropertyLabelId());
                String[] split = labelConfigDO.getLabelFields().split(",");
                List<String> list = new ArrayList<>();
                if (split.length > 0) {
                    for (String key : split) {
                        CommonResult<DictDataRespDTO> propertyLabelType = dictDataApi.getDictData("property_label_type", key);
                        if (propertyLabelType.isSuccess()) {
                            list.add(propertyLabelType.getData().getLabel());
                        }
                    }
                    labelConfigDO.setLabelFieName(list);
                    accountDO.setLabelConfigDO(labelConfigDO);
                }

            }
        }
        return accountDO;
    }

    @Override
    public void createQRCodeById(Long id, Integer type) {
        try {
            // 标签类型(0:二维码,1:条形码)
            byte[] bytes;
            if (type == 0) {
                InputStream pngInStream = QF.getInputStream();
                bytes = IOUtils.toByteArray(pngInStream);
            } else {
                InputStream pngInStream = QG.getInputStream();
                bytes = IOUtils.toByteArray(pngInStream);
            }
            AccountDO device = this.getAccountById(id);
            fileApi.deleteByName(device.getId() + ".png");
            InputStream pingfangFontInputStream = ResourceUtil.getStreamSafe("classpath:PingFangSCRegular.ttf");
            BufferedImage imageBuff = QRcodeImageFont.convert(device, bytes, pingfangFontInputStream);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ImageIO.write(imageBuff, "png", outputStream);
            InputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());
            FileCreateReqDTO createReqDTO = new FileCreateReqDTO();
            createReqDTO.setName(device.getId() + ".png");
            createReqDTO.setPath(device.getId() + ".png");
            createReqDTO.setContent(IOUtils.toByteArray(inputStream));
            CommonResult<String> fileCommonResult = fileApi.createFile(createReqDTO);
            fileCommonResult.getCheckedData();
        } catch (Exception e) {
            Log.error("[createQRCodeById] 创建二维码失败: [{}]", e.getLocalizedMessage(), e);
        }
    }

    @Override
    public Boolean insertBatch(List<AccountSaveReqVO> devices) {
        if (ObjectUtil.isNotEmpty(devices)) {
            for (AccountSaveReqVO accountDO : devices) {
                this.createAccountData(accountDO);
            }
        }
        return true;
    }

    @Override
    public List<AccountRespVO> getAllAccounts(AccountPageReqVO pageReqVO) {
        List<AccountDO> accountDOList = accountMapper.selectListByReqVO(pageReqVO);
        List<AccountRespVO> resultList = BeanUtils.toBean(accountDOList, AccountRespVO.class);
        if (CollectionUtil.isNotEmpty(resultList)) {
            resultList.forEach(respVO ->
                    respVO.setRcategoryConfigDO(rcategoryConfigService.getRcategoryConfig(respVO.getPropertyTypeId()))
            );
        }
        return resultList;
    }

    @Override
    public BaseMapperX<AccountDO> getBaseMapperX() {
        return accountMapper;
    }

    @Override
    public AccountRespVO getAccountRespVO(Long id) {
        return accountMapper.selectAccountRespVO(id);
    }

    @Override
    public AccountDO getAccountByPropertyCode(String propertyCode) {
        AccountDO accountDO = accountMapper.selectByPropertyCode(propertyCode);
        if (ObjectUtil.isNotEmpty(accountDO)) {
            if (accountDO.getPropertyTypeId() != null) {
                RcategoryConfigDO rcategoryConfig = rcategoryConfigService.getRcategoryConfig(accountDO.getPropertyTypeId());
                accountDO.setRcategoryConfigDO(rcategoryConfig);
            }
            if (accountDO.getRfidId() != null) {
                RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(accountDO.getRfidId());
                accountDO.setRfidConfigDO(rfidConfig);
            }
            // 查询摄像头的数据
            if (StringUtils.isNotEmpty(accountDO.getCameraIds())) {
                List<DeviceRespDTO> respDTOList = new ArrayList<>();
                String[] split = accountDO.getCameraIds().split(",");
                for (String s : split) {
                    CommonResult<DeviceRespDTO> device = deviceApi.getDevice(s);
                    respDTOList.add(device.getData());
                }
                accountDO.setAssetsList(respDTOList);
            }
        }
        return accountDO;
    }
}