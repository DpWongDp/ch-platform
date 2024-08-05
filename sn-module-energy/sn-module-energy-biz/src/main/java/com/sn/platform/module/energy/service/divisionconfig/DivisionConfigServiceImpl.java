package com.sn.platform.module.energy.service.divisionconfig;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.*;
import com.sn.platform.module.energy.convert.divisionconfig.DivisionConfigConvert;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import com.sn.platform.module.energy.dal.mysql.divisionconfig.DivisionConfigMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.*;

/**
 * 产值录入管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DivisionConfigServiceImpl implements DivisionConfigService {

    @Resource
    private DivisionConfigMapper divisionConfigMapper;
    @Resource
    private SpaceApi spaceApi;
    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDivisionConfig(DivisionConfigCreateReqVO createReqVO) {
        // 插入
        LambdaQueryWrapper<DivisionConfigDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,DivisionConfigDO::getConvertTime,createReqVO.getStatisticsTime().format(dateTimeFormatter));
        lqw.eq(true,DivisionConfigDO::getSpaceId,createReqVO.getSpaceId());
        Long aLong = divisionConfigMapper.selectCount(lqw);
        if (aLong>0){
            throw exception(DIVISION_CONFIG_EXISTS);
        }
        createReqVO.setConvertTime(createReqVO.getStatisticsTime().format(dateTimeFormatter));
        DivisionConfigDO divisionConfig = DivisionConfigConvert.INSTANCE.convert(createReqVO);
        divisionConfigMapper.insert(divisionConfig);
        // 返回
        return divisionConfig.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDivisionConfig(DivisionConfigUpdateReqVO updateReqVO) {
        // 校验存在
        validateDivisionOnlyExists(updateReqVO);
        // 更新
        updateReqVO.setConvertTime(updateReqVO.getStatisticsTime().format(dateTimeFormatter));
        DivisionConfigDO updateObj = DivisionConfigConvert.INSTANCE.convert(updateReqVO);
        divisionConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteDivisionConfig(Long id) {
        // 校验存在
        validateDivisionConfigExists(id);
        // 删除
        divisionConfigMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DivisionConfigDO validateDivisionConfigExists(Long id) {
        DivisionConfigDO result = divisionConfigMapper.selectById(id);
        if (result == null) {
            throw exception(DIVISION_CONFIG_NOT_EXISTS);
        }
        return result;
    }
    @SuppressWarnings("ALL")
    private DivisionConfigDO validateDivisionOnlyExists(DivisionConfigUpdateReqVO updateReqVO) {
        DivisionConfigDO result = divisionConfigMapper.selectById(updateReqVO.getId());
        if (result == null) {
            throw exception(DIVISION_CONFIG_NOT_EXISTS);
        }
        LambdaQueryWrapper<DivisionConfigDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,DivisionConfigDO::getConvertTime,updateReqVO.getStatisticsTime().format(dateTimeFormatter));
        lqw.eq(true,DivisionConfigDO::getSpaceId,updateReqVO.getSpaceId());
        lqw.ne(true,DivisionConfigDO::getId,updateReqVO.getId());
        Long aLong = divisionConfigMapper.selectCount(lqw);
        if (aLong>0){
            throw exception(DIVISION_CONFIG_EXIT_EXISTS);
        }
        return result;
    }
    @Override
    public void deleteBatchDivisionConfig(Set<Long> ids) {
        // 校验存在
        validateDivisionConfigExists(ids);
        // 删除
        divisionConfigMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DivisionConfigDO> validateDivisionConfigExists(Set<Long> ids) {
        List<DivisionConfigDO> resultList = divisionConfigMapper
            .selectList(DivisionConfigDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(DivisionConfigDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DIVISION_CONFIG_NOT_EXISTS.getCode(),
            DIVISION_CONFIG_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DivisionConfigDO getDivisionConfig(Long id) {
        return divisionConfigMapper.selectById(id);
    }

    @Override
    public List<DivisionConfigDO> getDivisionConfigList(Collection<Long> ids) {
        return divisionConfigMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DivisionConfigRespVO> getDivisionConfigPage(DivisionConfigPageReqVO pageReqVO) {
        PageResult<DivisionConfigDO> pageResult = divisionConfigMapper.selectPage(pageReqVO);
        PageResult<DivisionConfigRespVO> result = DivisionConfigConvert.INSTANCE.convertPage(pageResult);
        if (result!=null&&result.getList().size()>0){
            result.getList().forEach(e->{
                if (e.getSpaceId()!=null){
                    SpaceRespDTO data = spaceApi.getSpaceById(e.getSpaceId()).getData();
                    e.setSpaceInfo(data);
                }
            });
        }
        return result;
    }

    @Override
    public List<DivisionConfigDO> getDivisionConfigList(DivisionConfigExportReqVO exportReqVO) {
        return divisionConfigMapper.selectList(exportReqVO);
    }

    @Override
    public List<DivisionConfigDO> getAllDivisionConfigList() {
        return divisionConfigMapper.selectList(new DivisionConfigExportReqVO());
    }

}
