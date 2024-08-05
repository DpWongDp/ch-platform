package com.sn.platform.module.security.service.defaultvideobind;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.*;
import com.sn.platform.module.security.convert.defaultvideobind.DefaultVideoBindConvert;
import com.sn.platform.module.security.dal.dataobject.defaultvideobind.DefaultVideoBindDO;
import com.sn.platform.module.security.dal.mysql.defaultvideobind.DefaultVideoBindMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.DEFAULT_VIDEO_BIND_NOT_EXISTS;

/**
 * 安全管理默认摄像选择 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class DefaultVideoBindServiceImpl implements DefaultVideoBindService {

    @Resource
    private DefaultVideoBindMapper defaultVideoBindMapper;

    @Override
    public String createDefaultVideoBind(DefaultVideoBindCreateReqVO createReqVO) {
        // 插入
        DefaultVideoBindDO defaultVideoBind = DefaultVideoBindConvert.INSTANCE.convert(createReqVO);
        defaultVideoBind.setId(IdGenerator.getGeneratorId());
        defaultVideoBindMapper.insert(defaultVideoBind);
        // 返回
        return defaultVideoBind.getId();
    }

    @Override
    public void updateDefaultVideoBind(DefaultVideoBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateDefaultVideoBindExists(updateReqVO.getId());
        // 更新
        DefaultVideoBindDO updateObj = DefaultVideoBindConvert.INSTANCE.convert(updateReqVO);
        defaultVideoBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteDefaultVideoBind(String id) {
        // 校验存在
        validateDefaultVideoBindExists(id);
        // 删除
        defaultVideoBindMapper.deleteById(id);
    }

    private void validateDefaultVideoBindExists(String id) {
        if (defaultVideoBindMapper.selectById(id) == null) {
            throw exception(DEFAULT_VIDEO_BIND_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchDefaultVideoBind(Set<String> ids) {
        // 校验存在
        validateDefaultVideoBindExists(ids);
        // 删除
        defaultVideoBindMapper.deleteBatchIds(ids);
    }

    private void validateDefaultVideoBindExists(Set<String> ids) {
        Set<String> idResult = defaultVideoBindMapper
            .selectList(DefaultVideoBindDO::getId, ids)
            .stream()
            .map(DefaultVideoBindDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DEFAULT_VIDEO_BIND_NOT_EXISTS.getCode(),
            DEFAULT_VIDEO_BIND_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public DefaultVideoBindDO getDefaultVideoBind(String id) {
        return defaultVideoBindMapper.selectById(id);
    }

    @Override
    public List<DefaultVideoBindDO> getDefaultVideoBindList(Collection<String> ids) {
        return defaultVideoBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DefaultVideoBindDO> getDefaultVideoBindPage(DefaultVideoBindPageReqVO pageReqVO) {
        return defaultVideoBindMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DefaultVideoBindDO> getDefaultVideoBindList(DefaultVideoBindExportReqVO exportReqVO) {
        return defaultVideoBindMapper.selectList(exportReqVO);
    }

    @Override
    public void updateDefaultVideoBindConfig(DefaultVideoBindConfigReqVO updateReqVO) {
        List<DefaultVideoBindDO> defaultVideoBindDOS = defaultVideoBindMapper.selectList(DefaultVideoBindDO::getOrderType, updateReqVO.getOrderType());
        if (defaultVideoBindDOS.size()>0) {
            // 更新
            DefaultVideoBindDO updateObj = DefaultVideoBindConvert.INSTANCE.convert(updateReqVO);
            updateObj.setId(defaultVideoBindDOS.get(0).getId());
            defaultVideoBindMapper.updateById(updateObj);
        } else {
            DefaultVideoBindDO defaultVideoBind = DefaultVideoBindConvert.INSTANCE.convert(updateReqVO);
            defaultVideoBind.setId(IdGenerator.getGeneratorId());
            defaultVideoBindMapper.insert(defaultVideoBind);
        }
    }

}
