package com.sn.platform.module.building.service.depreciationscheme;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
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
import jodd.util.StringUtil;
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
        // 检查资产品类方案
        existsLegalSchemeOnCategory(depreciationScheme.getCategoryCode());
        depreciationSchemeMapper.insert(depreciationScheme);

        // 当状态为【启动】且首次折旧时间为【采购登记当月】 推送创建折旧明细事件
        if (depreciationScheme.getEnabled() == 1
                && DepreciationSchemeTypeEnums.CURRENT_MONTH.getCode().equals(depreciationScheme.getFirstTimeDepreciation())) {
            eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(depreciationScheme));
        }

        // 返回
        return depreciationScheme.getId();
    }

    /**
     * 判断是否存在生效的资产品类的方案
     */
    void existsLegalSchemeOnCategory(String category) {
        if (StringUtil.isBlank(category)) {
            throw exception("资产分类不能为空!");
        }
        //例如传入："a,b,e"
        List<String> categoryList = Arrays.stream(category.split(StrUtil.COMMA))
                .map(String::trim)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();
        if (CollUtil.isEmpty(categoryList)) {
            throw exception("资产分类不能为空!");
        }
        //已存在的资产分类code
        //可能查出 “a,c,d” "d,b"
        List<String> existCodeList = depreciationSchemeMapper.findExistCategoryCode(categoryList);
        if (CollUtil.isEmpty(existCodeList)) {
            //没有已存在的资产
            return;
        }
        //拆分并去重
        //结果："a" "b" "c" "d"
        Set<String> collectSet = existCodeList.stream()
                .flatMap(e -> Arrays.stream(e.split(StrUtil.COMMA)))
                .map(String::trim)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toSet());
        //筛选出重复的code
        //结果: "a" "b"
        List<String> existList = categoryList.stream()
                .filter(collectSet::contains)
                .toList();

        if (CollUtil.isNotEmpty(existList)) {
            List<String> categoryNameList = existList.stream().map(categoryCode -> {
                RcategoryConfigDO rcategoryConfigDO = rcategoryConfigMapper.selectOne(
                        RcategoryConfigDO::getRcategoryCode, categoryCode
                );
                if (ObjectUtil.isNotNull(rcategoryConfigDO)) {
                    return rcategoryConfigDO.getRcategoryName();
                }
                return null;
            }).toList();
            throw exception("存在正在生效的资产分类,该资产分类为:[{}]", categoryNameList.toString());
        }

    }

    @Override
    public void updateDepreciationScheme(DepreciationSchemeSaveReqVO updateReqVO) {
        // 校验存在
        DepreciationSchemeDO oldScheme = validateDepreciationSchemeExists(updateReqVO.getId());
        if (1 == oldScheme.getEnabled()) {
            //当前方案的状态为【启用】，只允许禁用，不允许有其他修改
            if (0 == updateReqVO.getEnabled()){
                //停用 需要校验当前资产品类下是否有资产，只有没有资产，才可以停用
                String categoryCode = oldScheme.getCategoryCode();
                if (StrUtil.isNotBlank(categoryCode)){
                    List<String> categoryCodeList = Arrays.stream(categoryCode.split(StrUtil.COMMA))
                            .map(String::trim)
                            .filter(StrUtil::isNotBlank)
                            .distinct()
                            .toList();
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
                    }
                }
            }
        }
        // 检查资产品类方案
        if (ObjectUtil.isNotNull(updateReqVO.getCategoryCode())
                && !updateReqVO.getCategoryCode().equals(oldScheme.getCategoryCode())) {
            //资产品类更新需要先校验
            String oldCategoryCode = oldScheme.getCategoryCode();
            String newCategoryCode = updateReqVO.getCategoryCode();
            if (StrUtil.isNotBlank(oldCategoryCode)) {
                //如果旧code包含新code则不需要检查
                if (!oldCategoryCode.contains(newCategoryCode)) {
                    //将旧有的资产品类拆分
                    List<String> oldCategoryCodeList = Arrays.stream(oldCategoryCode.split(StrUtil.COMMA))
                            .map(String::trim)
                            .filter(StrUtil::isNotBlank)
                            .distinct()
                            .toList();
                    if (CollUtil.isNotEmpty(oldCategoryCodeList)) {
                        // 在新的资产品类code中移除掉原有的
                        String finalCode = oldCategoryCodeList.stream()
                                .reduce(newCategoryCode, (current, code) -> current.replace(code, ""));
                        existsLegalSchemeOnCategory(finalCode);
                    }

                }
            }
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
    public void deleteDepreciationScheme(String id) {
        // 校验存在
        validateDepreciationSchemeExists(id);
        // 删除
        depreciationSchemeMapper.deleteById(id);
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