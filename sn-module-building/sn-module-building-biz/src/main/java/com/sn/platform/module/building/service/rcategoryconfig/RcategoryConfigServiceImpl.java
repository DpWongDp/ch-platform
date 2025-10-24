package com.sn.platform.module.building.service.rcategoryconfig;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigRealTimeRespVO;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.depreciationscheme.DepreciationSchemeMapper;
import com.sn.platform.module.building.dal.mysql.rcategoryconfig.RcategoryConfigMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.stream.Streams;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.thymeleaf.expression.Sets;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.RCATEGORY_CONFIG_NOT_EXISTS;

/**
 * 资产品类管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class RcategoryConfigServiceImpl implements RcategoryConfigService {

    @Resource
    private RcategoryConfigMapper rcategoryConfigMapper;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private DepreciationSchemeMapper depreciationSchemeMapper;

    @Override
    public Long createRcategoryConfig(RcategoryConfigSaveReqVO createReqVO) {
        // 插入
        RcategoryConfigDO rcategoryConfig = BeanUtils.toBean(createReqVO, RcategoryConfigDO.class);
        RcategoryConfigDO rcategoryConfigDO = rcategoryConfigMapper
                .selectOne(RcategoryConfigDO::getRcategoryCode, rcategoryConfig.getRcategoryCode());
        if (ObjectUtil.isNotNull(rcategoryConfigDO)) {
            throw exception("品类编码已存在，请重新输入！");
        }
        rcategoryConfigMapper.insert(rcategoryConfig);
        // 返回
        return rcategoryConfig.getId();
    }

    @Override
    public void updateRcategoryConfig(RcategoryConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateRcategoryConfigExists(updateReqVO.getId());
        // 更新
        RcategoryConfigDO updateObj = BeanUtils.toBean(updateReqVO, RcategoryConfigDO.class);
        rcategoryConfigMapper.updateById(updateObj);
    }

    @Override
    public void updateRcategoryConfigStatus(RcategoryConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateRcategoryConfigExists(updateReqVO.getId());
        // 更新
        RcategoryConfigDO updateObj = BeanUtils.toBean(updateReqVO, RcategoryConfigDO.class);
        LambdaQueryWrapper<RcategoryConfigDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(true, RcategoryConfigDO::getId, updateReqVO.getStatus());
        rcategoryConfigMapper.update(updateObj, wrapper);
    }

    @Override
    public void deleteRcategoryConfig(Long id) {
        // 校验存在
        validateRcategoryConfigExists(id);
        // 删除
        rcategoryConfigMapper.deleteById(id);
    }

    private void validateRcategoryConfigExists(Long id) {
        if (rcategoryConfigMapper.selectById(id) == null) {
            throw exception(RCATEGORY_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public RcategoryConfigDO getRcategoryConfig(Long id) {
        return rcategoryConfigMapper.selectById(id);
    }

    @Override
    public List<RcategoryConfigDO> getRcategoryConfigBatch(List<Long> idList) {
       return Lists.partition(idList, 500).stream().map(ids -> rcategoryConfigMapper.selectBatchIds(ids)).flatMap(Collection::stream).toList();
    }

    @Override
    public RcategoryConfigRealTimeRespVO getRcategoryReadTimeConfig(Long id) {
        RcategoryConfigDO rcategoryConfigDO = rcategoryConfigMapper.selectById(id);
        RcategoryConfigRealTimeRespVO respVO = BeanUtils.toBean(rcategoryConfigDO, RcategoryConfigRealTimeRespVO.class);
        //资产数据的列表
        LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, AccountDO::getPropertyTypeId, id)
                .eq(true, AccountDO::getStoreStatus, 1);
        List<AccountDO> accountDOS = accountMapper.selectList(lqw);
        accountDOS.forEach(e -> {
            e.setRcategoryConfigDO(rcategoryConfigMapper.selectById(e.getPropertyTypeId()));
        });
        respVO.setList(accountDOS);
        respVO.setCurrentInventory(accountDOS.size());
        return respVO;
    }

    @Override
    public PageResult<RcategoryConfigDO> getRcategoryConfigPage(RcategoryConfigPageReqVO pageReqVO) {
        return rcategoryConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RcategoryConfigDO> getAllRcategoryConfigList(RcategoryConfigPageReqVO pageReqVO) {
        return rcategoryConfigMapper.selectAllList(pageReqVO);
    }

    @Override
    public PageResult<RcategoryConfigRealTimeRespVO> getRcategoryRealTimeConfigPage(RcategoryConfigPageReqVO pageReqVO) {
        PageResult<RcategoryConfigDO> page = rcategoryConfigMapper.selectPage(pageReqVO);
        PageResult<RcategoryConfigRealTimeRespVO> pageResult = BeanUtils.toBean(page, RcategoryConfigRealTimeRespVO.class);

        if (CollUtil.isNotEmpty(pageResult.getList())) {
            pageResult.getList().forEach(e -> {
                //获取当前的库存
                LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true, AccountDO::getPropertyTypeId, e.getId()).
                        eq(true, AccountDO::getStoreStatus, DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                Long total = accountMapper.selectCount(lqw);
                e.setCurrentInventory(total.intValue());
            });
        }
        return pageResult;
    }

    @Override
    public List<RcategoryConfigRealTimeRespVO> getRcategoryRealTimeConfigList(RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> list = rcategoryConfigMapper.selectListByReqVO(pageReqVO);
        List<RcategoryConfigRealTimeRespVO> pageResult = BeanUtils.toBean(list, RcategoryConfigRealTimeRespVO.class);
        if (pageResult != null && pageResult.size() > 0) {
            pageResult.stream().forEach(e -> {
                //获取当前的库存
                LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true, AccountDO::getPropertyTypeId, e.getId());
                Long total = accountMapper.selectCount(lqw);
                e.setCurrentInventory(total.intValue());
            });
        }
        return pageResult;
    }

    @Override
    public List<RcategoryConfigDO> getRcategoryConfigList(RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> list = rcategoryConfigMapper.selectListByReqVO(pageReqVO);
        return list;
    }

    @Override
    public Boolean insertBatch(List<RcategoryConfigDO> devices) {
        return rcategoryConfigMapper.insertBatch(devices);
    }

    @Override
    public List<RcategoryConfigDO> getAllRcategoryConfigWithDepreciationList(RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> resultList = rcategoryConfigMapper.selectListByReqVO(pageReqVO);
        if (CollectionUtils.isEmpty(resultList)) {
            return List.of();
        }
        List<DepreciationSchemeDO> schemeDOList = depreciationSchemeMapper.selectList(
                Wrappers.<DepreciationSchemeDO>lambdaQuery()
                        .eq(DepreciationSchemeDO::getEnabled, 1)
        );
        if (CollectionUtils.isEmpty(schemeDOList)) {
            return resultList;
        }
        Set<String> categorySet = schemeDOList.stream()
                .flatMap(sche -> {
                    String category = sche.getCategoryCode();
                    String[] categories = category.split(",");
                    return Streams.of(categories);
                })
                .collect(Collectors.toSet());
        return resultList.stream()
                .filter(sche -> categorySet.contains(sche.getRcategoryCode()))
                .toList();
    }

    @Override
    public List<RcategoryConfigDO> getAllRcategoryConfigNoRelatedList(RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> resultList = rcategoryConfigMapper.selectListByReqVO(pageReqVO);
        if (CollectionUtils.isEmpty(resultList)) {
            return List.of();
        }
        LambdaQueryWrapper<DepreciationSchemeDO> lqw = new LambdaQueryWrapper<DepreciationSchemeDO>()
                .eq(DepreciationSchemeDO::getDeleted, 0);
        List<DepreciationSchemeDO> schemeDOList = depreciationSchemeMapper.selectList(lqw);

        if (CollectionUtils.isEmpty(schemeDOList)) {
            return resultList;
        }
        Set<String> categorySet = schemeDOList.stream()
                .flatMap(sche -> {
                    String category = sche.getCategoryCode();
                    String[] categories = category.split(",");
                    return Streams.of(categories);
                })
                .collect(Collectors.toSet());
        return resultList.stream()
                .filter(sche -> !categorySet.contains(sche.getRcategoryCode()))
                .toList();
    }

}