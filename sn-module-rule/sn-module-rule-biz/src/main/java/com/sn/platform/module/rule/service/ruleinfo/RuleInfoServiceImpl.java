package com.sn.platform.module.rule.service.ruleinfo;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoPageReqVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.dal.mysql.ruleinfo.RuleInfoMapper;
import com.sn.platform.module.rule.dal.redis.RedisKeyConstants;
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
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private DeviceApi deviceApi;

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

        if(ObjectUtil.isNull(updateReqVO.getEnabled()) || !updateReqVO.getEnabled()){
            // 禁用删除所有缓存规则
            delCacheRule(updateObj);
        }
    }

    @Override
    public void deleteInfo(String id) {
        // 校验存在
        RuleInfoDO ruleInfoDO = validateInfoExists(id);
        // 删除所有缓存规则
        delCacheRule(ruleInfoDO);
        // 删除
        infoMapper.deleteById(id);
    }

    /**
     * 删除所有缓存的产品规则
     * @param ruleInfo 规则信息
     */
    private void delCacheRule(RuleInfoDO ruleInfo){
        if(ObjectUtil.isNotNull(ruleInfo) && StrUtil.isNotBlank(ruleInfo.getProductId())){
            DeviceQueryRespDTO deviceQueryRespDTO = DeviceQueryRespDTO.of();
            deviceQueryRespDTO.setProductId(ruleInfo.getProductId());
            List<DeviceRespDTO> deviceList = deviceApi.getDeviceList(deviceQueryRespDTO).getUncheckedData();
            if(CollectionUtil.isNotEmpty(deviceList)){
                for (DeviceRespDTO deviceRespDTO : deviceList) {
                    redisUtil.del(RedisKeyConstants.CACHE_PREFIX_RULE_INFO + deviceRespDTO.getThirdId());
                }
            }
        }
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
    public List<RuleInfoDO> getLegalRuleInfoList(String productId, String thingId) {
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
                        .last(String.format("and JSON_CONTAINS(devices, JSON_OBJECT('code', '%s'))", thingId))
        );
        // 组装 list
        List<RuleInfoDO> resultList = new ArrayList<>();
        CollectionUtil.addAll(resultList, ruleInfosByProduct);
        CollectionUtil.addAll(resultList, ruleInfosByDevice);
        return resultList;
    }
    
}