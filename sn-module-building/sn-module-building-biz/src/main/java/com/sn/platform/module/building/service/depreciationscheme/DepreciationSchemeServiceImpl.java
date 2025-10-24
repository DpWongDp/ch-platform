package com.sn.platform.module.building.service.depreciationscheme;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemePageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemeSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.depreciationscheme.DepreciationSchemeMapper;
import com.sn.platform.module.building.dal.mysql.rcategoryconfig.RcategoryConfigMapper;
import com.sn.platform.module.building.enums.depreciationscheme.DepreciationSchemeTypeEnums;
import com.sn.platform.module.building.event.DepreciationDetailCreateEvent;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.stream.Streams;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEPRECIATION_SCHEME_NOT_EXISTS;

/**
 * 资产折旧方案 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
public class DepreciationSchemeServiceImpl implements DepreciationSchemeService {

    @Resource
    private DepreciationSchemeMapper depreciationSchemeMapper;
    @Resource
    private ApplicationEventPublisher eventPublisher;
    @Resource
    private RcategoryConfigMapper rcategoryConfigMapper;
    @Resource
    private AccountMapper accountMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createDepreciationScheme(DepreciationSchemeSaveReqVO createReqVO) {
        // 插入
        DepreciationSchemeDO depreciationScheme = BeanUtils.toBean(createReqVO, DepreciationSchemeDO.class);
        depreciationSchemeMapper.insert(depreciationScheme);

        // 当状态为【启动】
        if (depreciationScheme.getEnabled() == 1) {
            //更新资产品类【是否有折旧方案】状态->是
            String categoryCode = depreciationScheme.getCategoryCode();
            List<String> categoryCodeList = Arrays.stream(categoryCode.split(StrUtil.COMMA))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .distinct()
                    .toList();
            RcategoryConfigDO rcategoryConfigDO = new RcategoryConfigDO();
            rcategoryConfigDO.setHasDepreciationScheme(1);
            rcategoryConfigMapper.update(
                    rcategoryConfigDO,
                    new LambdaQueryWrapper<RcategoryConfigDO>()
                            .in(RcategoryConfigDO::getRcategoryCode, categoryCodeList));
            if (DepreciationSchemeTypeEnums.CURRENT_MONTH.getCode().equals(depreciationScheme.getFirstTimeDepreciation())){
                //首次折旧时间为【采购登记当月】 推送创建折旧明细事件
                eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(depreciationScheme));
            }
        }

        // 返回
        return depreciationScheme.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDepreciationScheme(DepreciationSchemeSaveReqVO updateReqVO) {
        // 获取旧对象
        DepreciationSchemeDO oldScheme = validateDepreciationSchemeExists(updateReqVO.getId());
        String categoryCode = updateReqVO.getCategoryCode();
        List<String> categoryCodeList = Arrays.stream(categoryCode.split(StrUtil.COMMA))
                .map(String::trim)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();
        if (1 == oldScheme.getEnabled() && 0 == updateReqVO.getEnabled()) {
            // 【启用】->【停用】
            if (CollUtil.isNotEmpty(categoryCodeList)) {
                //根据资产品类code查出资产品类id
                List<AccountDO> accountList = categoryCodeList.stream()
                        .map(code -> rcategoryConfigMapper.selectOne(RcategoryConfigDO::getRcategoryCode, code))
                        .filter(ObjectUtil::isNotEmpty)
                        .map(RcategoryConfigDO::getId)
                        .map(categoryId -> accountMapper.selectList(AccountDO::getPropertyTypeId, categoryId))
                        .filter(CollUtil::isNotEmpty)
                        .flatMap(Collection::stream)
                        .toList();
                if (CollUtil.isNotEmpty(accountList)) {
                    throw exception("当前资产品类存在资产，不允许停用！");
                }
                //允许停用
                //更新资产品类【是否有折旧方案】状态->否
                RcategoryConfigDO rcategoryConfigDO = new RcategoryConfigDO();
              /*  rcategoryConfigDO.setHasDepreciationScheme(0);
                rcategoryConfigMapper.update(
                        rcategoryConfigDO,
                        new LambdaQueryWrapper<RcategoryConfigDO>()
                                .in(RcategoryConfigDO::getRcategoryCode, categoryCodeList));*/
            }
        } else if (0 == oldScheme.getEnabled() && 1 == updateReqVO.getEnabled()) {
            //【停用】->【启用】
            //校验当前资产品类是否都没有折旧方案
            List<RcategoryConfigDO> exitList = categoryCodeList.stream()
                    .map(code -> rcategoryConfigMapper.selectOne(RcategoryConfigDO::getRcategoryCode, code))
                    .filter(category -> category.getHasDepreciationScheme() == 1)
                    .toList();
            if (CollUtil.isNotEmpty(exitList)) {
                throw exception("当前所选资产品类存在折旧方案，不允许启用！");
            }
            //更新资产品类【是否有折旧方案】状态->是
            RcategoryConfigDO rcategoryConfigDO = new RcategoryConfigDO();
            rcategoryConfigDO.setHasDepreciationScheme(1);
            rcategoryConfigMapper.update(
                    rcategoryConfigDO,
                    new LambdaQueryWrapper<RcategoryConfigDO>()
                            .in(RcategoryConfigDO::getRcategoryCode, categoryCodeList));
        }
        // 更新
        DepreciationSchemeDO updateObj = BeanUtils.toBean(updateReqVO, DepreciationSchemeDO.class);
        depreciationSchemeMapper.updateById(updateObj);

        // 当状态为【启动】且首次折旧时间为【采购登记当月】 推送创建折旧明细事件
        if (updateObj.getEnabled() == 1
                && DepreciationSchemeTypeEnums.CURRENT_MONTH.getCode().equals(updateObj.getFirstTimeDepreciation())) {
            eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(updateObj));
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDepreciationScheme(String id) {
        // 校验存在
        var entity = depreciationSchemeMapper.selectById(id);
        if (entity == null) {
            throw exception(DEPRECIATION_SCHEME_NOT_EXISTS);
        }
        // 删除
        depreciationSchemeMapper.deleteById(id);

        // 查询未被删除的所有折旧方案的资产品类
        LambdaQueryWrapper<DepreciationSchemeDO> lqw = new LambdaQueryWrapper<DepreciationSchemeDO>()
                .eq(DepreciationSchemeDO::getDeleted, 0);
        List<DepreciationSchemeDO> schemeDOList = depreciationSchemeMapper.selectList(lqw);
        Set<String> categorySet = schemeDOList.stream()
                .flatMap(sche -> {
                    String category = sche.getCategoryCode();
                    String[] categories = category.split(",");
                    return Streams.of(categories);
                })
                .collect(Collectors.toSet());

        Set<String> categoryCode = Arrays.stream(entity.getCategoryCode().split(",")).collect(Collectors.toSet());
        categoryCode.removeAll(categorySet);
        if (categoryCode.isEmpty()) {
            return;
        }
        // 新增未启用的是否折旧方案为 否

        // 如果没有折旧方案关联，将是否折旧方案更新为 否
        LambdaQueryWrapper<RcategoryConfigDO> rcLqw = new LambdaQueryWrapper<RcategoryConfigDO>()
                .in(RcategoryConfigDO::getRcategoryCode, categoryCode);
        RcategoryConfigDO configDO = new RcategoryConfigDO()
                .setHasDepreciationScheme(0);
        rcategoryConfigMapper.update(configDO, rcLqw);
    }

    private DepreciationSchemeDO validateDepreciationSchemeExists(String id) {
        var entity = depreciationSchemeMapper.selectById(id);
        if (entity == null) {
            throw exception(DEPRECIATION_SCHEME_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public DepreciationSchemeDO getDepreciationScheme(String id) {
        return depreciationSchemeMapper.selectById(id);
    }

    @Override
    public PageResult<DepreciationSchemeDO> getDepreciationSchemePage(DepreciationSchemePageReqVO pageReqVO) {
        return depreciationSchemeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DepreciationSchemeDO> getAllDepreciationSchemeList(DepreciationSchemePageReqVO pageReqVO) {
        return depreciationSchemeMapper.selectAllList(pageReqVO);
    }

}