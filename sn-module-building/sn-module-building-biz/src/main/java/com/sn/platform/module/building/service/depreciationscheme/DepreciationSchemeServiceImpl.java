package com.sn.platform.module.building.service.depreciationscheme;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemePageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemeSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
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

import java.util.List;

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

    @Override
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
        List<String> categoryList = StrUtil.split(category, StrUtil.COMMA);
        if (CollUtil.isEmpty(categoryList)) {
            throw exception("资产分类不能为空!");
        }
        //已存在的资产分类code
        List<String> existList = categoryList.stream().filter(categoryCode ->
                depreciationSchemeMapper.exists(
                        Wrappers.lambdaQuery(DepreciationSchemeDO.class)
                                .like(DepreciationSchemeDO::getCategoryCode, categoryCode)
                                .eq(DepreciationSchemeDO::getEnabled, 1)
                )
        ).toList();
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
        validateDepreciationSchemeExists(updateReqVO.getId());
        // 检查资产品类方案
        existsLegalSchemeOnCategory(updateReqVO.getCategoryCode());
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