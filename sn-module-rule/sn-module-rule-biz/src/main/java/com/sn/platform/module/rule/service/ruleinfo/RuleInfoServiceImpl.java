package com.sn.platform.module.rule.service.ruleinfo;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoPageReqVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.dal.mysql.ruleinfo.RuleInfoMapper;
import com.sn.platform.module.rule.enums.RuleTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.INFO_NOT_EXISTS;

/**
 * 规则 Service 实现类
 *
 * @author laona
 */
@Service
@Validated
public class RuleInfoServiceImpl extends ServiceImpl<RuleInfoMapper, RuleInfoDO> implements RuleInfoService {

    @Resource
    private RuleInfoMapper infoMapper;

    @Override
    public String createInfo(RuleInfoSaveReqVO createReqVO) {
        // 插入
        RuleInfoDO info = BeanUtils.toBean(createReqVO, RuleInfoDO.class);
        infoMapper.insert(info);
        // 返回
        return info.getId();
    }

    @Override
    public void updateInfo(RuleInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateInfoExists(updateReqVO.getId());
        // 更新
        RuleInfoDO updateObj = BeanUtils.toBean(updateReqVO, RuleInfoDO.class);
        infoMapper.updateById(updateObj);
    }

    @Override
    public void deleteInfo(String id) {
        // 校验存在
        validateInfoExists(id);
        // 删除
        infoMapper.deleteById(id);
    }

    private RuleInfoDO validateInfoExists(String id) {
        var entity = infoMapper.selectById(id);
        if (entity == null) {
            throw exception(INFO_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public RuleInfoDO getInfo(String id) {
        return infoMapper.selectById(id);
    }

    @Override
    public PageResult<RuleInfoDO> getInfoPage(RuleInfoPageReqVO pageReqVO) {
        return infoMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<RuleInfoDO> getInfoList(RuleInfoPageReqVO listReqVO) {
        return infoMapper.selectList(listReqVO);
    }
    
    @Override
    public List<RuleInfoDO> getLegalRuleInfoList(String productId, String deviceCode) {
        // 所有设备
        List<RuleInfoDO> ruleInfosByProduct = infoMapper.selectList(
                Wrappers.<RuleInfoDO>lambdaQuery()
                        .eq(RuleInfoDO::getProductId, productId)
                        .eq(RuleInfoDO::getType, RuleTypeEnum.product.getId())
                        .eq(RuleInfoDO::getEnabled, true)
        );
        // 部分设备
        List<RuleInfoDO> ruleInfosByDevice = infoMapper.selectList(
                Wrappers.<RuleInfoDO>lambdaQuery()
                        .eq(RuleInfoDO::getProductId, productId)
                        .eq(RuleInfoDO::getType, RuleTypeEnum.device.getId())
                        .eq(RuleInfoDO::getEnabled, true)
                        .last(String.format("and JSON_CONTAINS(devices, JSON_OBJECT('code', '%s'))", deviceCode))
        );
        // 组装 list
        List<RuleInfoDO> resultList = new ArrayList<>();
        CollectionUtil.addAll(resultList, ruleInfosByProduct);
        CollectionUtil.addAll(resultList, ruleInfosByDevice);
        return resultList;
    }
    
}