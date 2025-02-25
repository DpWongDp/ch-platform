package com.sn.platform.module.building.service.detachbill;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillPageReqVO;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.detachbill.DetachBillDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.detachbill.DetachBillMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DETACH_BILL_NOT_EXISTS;

/**
 * 资产安装拆卸管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class DetachBillServiceImpl implements DetachBillService {

    @Resource
    private DetachBillMapper detachBillMapper;

    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private RfidConfigMapper rfidConfigMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDetachBill(DetachBillSaveReqVO createReqVO) {
        // 插入
        DetachBillDO detachBill = BeanUtils.toBean(createReqVO, DetachBillDO.class);
        //生成一张入库单，更改当前资产的状态
        if (DictTypeConstants.AZ_STATUS == detachBill.getType().intValue()) {
            String attr = PropertyEnum.AZ.getAttr();
            detachBill.setInstallNumber(redisUtil.getCode(attr));
        } else {
            String attr = PropertyEnum.CK.getAttr();
            detachBill.setInstallNumber(redisUtil.getCode(attr));
        }
        detachBill.setNumbers(createReqVO.getAccountDOList().size());
        detachBillMapper.insert(detachBill);
        //将工单编号和资产列表信息存入到中间表
        List<StoreResourceDO> accountDOList = createReqVO.getAccountDOList();
        if (ObjectUtil.isNotEmpty(accountDOList) && accountDOList.size() > 0) {
            //更改资产状态
            accountDOList.stream().forEach(e -> {
                e.setUseNumber(detachBill.getInstallNumber());
                e.setPropertyId(e.getId());
                if (e.getRfidId() != null) {
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(e.getRfidId());
                    if (ObjectUtil.isNotEmpty(rfidConfigDO)) {
                        e.setRfidCode(rfidConfigDO.getRfidCode());
                    }
                }
                e.setId(null);
                AccountDO accountDO = new AccountDO();
                if (PropertyEnum.AZ.getValue().equals(detachBill.getType().toString())) {
                    accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_NO_STATUS);
                    accountDO.setStatus(DictTypeConstants.PROPERTY_USE_INSTALL_STATUS);
                    accountDO.setSpaceId(e.getNewSpaceId());
                    accountDO.setSpaceName(e.getNewSpaceName());
                    e.setType(PropertyEnum.AZ.getDescribe());
                    e.setSpaceName(e.getNewSpaceName());
                } else {
                    accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                    accountDO.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                    accountDO.setSpaceId(e.getNewSpaceId());
                    accountDO.setSpaceName(e.getNewSpaceName());
                    e.setType(PropertyEnum.CX.getDescribe());
                    e.setSpaceName(e.getNewSpaceName());
                }
                //插入数据
                storeResourceMapper.insert(e);
                LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true, AccountDO::getId, e.getPropertyId());
                accountMapper.update(accountDO, lqw);

            });
        }
        // 返回
        return detachBill.getId();
    }

    @Override
    public void updateDetachBill(DetachBillSaveReqVO updateReqVO) {
        // 校验存在
        validateDetachBillExists(updateReqVO.getId());
        // 更新
        DetachBillDO updateObj = BeanUtils.toBean(updateReqVO, DetachBillDO.class);
        detachBillMapper.updateById(updateObj);
    }

    @Override
    public void deleteDetachBill(Long id) {
        // 校验存在
        validateDetachBillExists(id);
        // 删除
        detachBillMapper.deleteById(id);
    }

    private void validateDetachBillExists(Long id) {
        if (detachBillMapper.selectById(id) == null) {
            throw exception(DETACH_BILL_NOT_EXISTS);
        }
    }

    @Override
    public DetachBillDO getDetachBill(Long id) {
        DetachBillDO detachBillDO = detachBillMapper.selectById(id);
        if (StringUtils.isNotEmpty(detachBillDO.getInstallNumber())) {
            detachBillDO.setAccountDOList(accountMapper.selectListByStoreId(detachBillDO.getInstallNumber()));
        }
        return detachBillDO;
    }

    @Override
    public PageResult<DetachBillDO> getDetachBillPage(DetachBillPageReqVO pageReqVO) {
        return detachBillMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DetachBillDO> getDetachBillList(DetachBillPageReqVO pageReqVO) {
        List<DetachBillDO> detachBillDOS = detachBillMapper.selectListByReqVO(pageReqVO);
        if (CollUtil.isNotEmpty(detachBillDOS)) {
            //转换
            detachBillDOS.forEach(e -> {
                if (pageReqVO.getType() == DictTypeConstants.AZ_STATUS.longValue()) {
                    CommonResult<DictDataRespDTO> propertyStoreBillType = dictDataApi.getDictData(DictTypeConstants.PROPERTY_INSTALL_BILL_TYPE, e.getInstallType().toString());
                    if (propertyStoreBillType.isSuccess()) {
                        e.setInstallTypeName(propertyStoreBillType.getData().getLabel());
                    }
                } else {
                    CommonResult<DictDataRespDTO> propertyStoreBillType = dictDataApi.getDictData(DictTypeConstants.PROPERTY_DISASSEMBLE_BILL_TYPE, e.getInstallType().toString());
                    if (propertyStoreBillType.isSuccess()) {
                        e.setInstallTypeName(propertyStoreBillType.getData().getLabel());
                    }
                }
                if (StringUtils.isNotEmpty(e.getCreator())) {
                    CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                    if (user.isSuccess() && ObjectUtil.isNotEmpty(user.getData())) {
                        e.setCreatorName(user.getData().getNickname());
                    }
                }
            });
        }
        return detachBillDOS;
    }

}