package com.sn.platform.module.security.service.blacklistwhitelist;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistExportReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistPageReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistUpdateReqVO;
import com.sn.platform.module.security.convert.blacklistwhitelist.BlacklistWhitelistConvert;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.dal.dataobject.blacklistwhitelist.BlacklistWhitelistDO;
import com.sn.platform.module.security.dal.mysql.blacklistwhitelist.BlacklistWhitelistMapper;
import com.sn.platform.module.security.enums.security.BlackWhiteListGenderEnum;
import com.sn.platform.module.security.enums.security.BlackWhiteListGroupEnum;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.BLACKLIST_WHITELIST_NOT_EXISTS;

/**
 * 黑白名单管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class BlacklistWhitelistServiceImpl implements BlacklistWhitelistService {

    @Resource
    private BlacklistWhitelistMapper blacklistWhitelistMapper;
    @Resource
    private AlarmEventService alarmEventService;

    @Override
    public Long createBlacklistWhitelist(BlacklistWhitelistCreateReqVO createReqVO) {
        // 插入
        BlacklistWhitelistDO blacklistWhitelist = BlacklistWhitelistConvert.INSTANCE.convert(createReqVO);
        blacklistWhitelistMapper.insert(blacklistWhitelist);
        // 返回
        return blacklistWhitelist.getId();
    }

    @Override
    public void updateBlacklistWhitelist(BlacklistWhitelistUpdateReqVO updateReqVO) {
        // 校验存在
        validateBlacklistWhitelistExists(updateReqVO.getId());
        // 更新
        BlacklistWhitelistDO updateObj = BlacklistWhitelistConvert.INSTANCE.convert(updateReqVO);
        blacklistWhitelistMapper.updateById(updateObj);
    }

    @Override
    public void deleteBlacklistWhitelist(Long id) {
        // 校验存在
        validateBlacklistWhitelistExists(id);
        // 删除
        blacklistWhitelistMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private BlacklistWhitelistDO validateBlacklistWhitelistExists(Long id) {
        BlacklistWhitelistDO result = blacklistWhitelistMapper.selectById(id);
        if (result == null) {
            throw exception(BLACKLIST_WHITELIST_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchBlacklistWhitelist(Set<Long> ids) {
        // 校验存在
        validateBlacklistWhitelistExists(ids);
        // 删除
        blacklistWhitelistMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<BlacklistWhitelistDO> validateBlacklistWhitelistExists(Set<Long> ids) {
        List<BlacklistWhitelistDO> resultList = blacklistWhitelistMapper
            .selectList(BlacklistWhitelistDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(BlacklistWhitelistDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            BLACKLIST_WHITELIST_NOT_EXISTS.getCode(),
            BLACKLIST_WHITELIST_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public BlacklistWhitelistDO getBlacklistWhitelist(Long id) {
        return blacklistWhitelistMapper.selectById(id);
    }

    @Override
    public List<BlacklistWhitelistDO> getBlacklistWhitelistList(Collection<Long> ids) {
        return blacklistWhitelistMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BlacklistWhitelistDO> getBlacklistWhitelistPage(BlacklistWhitelistPageReqVO pageReqVO) {
        return blacklistWhitelistMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BlacklistWhitelistDO> getBlacklistWhitelistList(BlacklistWhitelistExportReqVO exportReqVO) {
        return blacklistWhitelistMapper.selectList(exportReqVO);
    }

    @Override
    public List<BlacklistWhitelistDO> getAllBlacklistWhitelistList() {
        return blacklistWhitelistMapper.selectList(new BlacklistWhitelistExportReqVO());
    }
    
    @Override
    public Set<Long> createBlacklistWhitelistByEventAlarmIds(String groupName, Set<String> eventAlarmIds) {
        if (!BlackWhiteListGroupEnum.contains(groupName)) {
            throw ServiceExceptionUtil.exception("分组错误(blackList,whiteList)");
        }
        if (eventAlarmIds.stream().allMatch(StrUtil::isBlankIfStr)) {
            throw ServiceExceptionUtil.exception("EventAlarm ID 不能为空");
        }
        BaseMapper<AlarmEventDO> alarmEventMapper = alarmEventService.getBaseMapper();
        List<AlarmEventDO> alarmEventDOS = alarmEventMapper.selectList(
                Wrappers.lambdaQuery(AlarmEventDO.class)
                        .in(AlarmEventDO::getId, eventAlarmIds)
        );
        return alarmEventDOS.stream()
                .map(alarm -> {
                    BlacklistWhitelistCreateReqVO createReqVO = new BlacklistWhitelistCreateReqVO();
                    createReqVO.setAlarmRecordId(alarm.getId());
                    createReqVO.setPhotoUrl(alarm.getPhotoUrl());
                    createReqVO.setGroupName(groupName);
                    createReqVO.setGender(BlackWhiteListGenderEnum.unknown.getId());
                    return createReqVO;
                })
                .map(this::createBlacklistWhitelist)
                .collect(Collectors.toSet());
    }
    
}
