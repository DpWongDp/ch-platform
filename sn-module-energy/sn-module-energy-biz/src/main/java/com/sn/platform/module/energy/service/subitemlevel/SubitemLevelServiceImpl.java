package com.sn.platform.module.energy.service.subitemlevel;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.*;
import com.sn.platform.module.energy.convert.subitemlevel.SubitemLevelConvert;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.dal.mysql.subitemlevel.SubitemLevelMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.SUBITEM_LEVEL_NOT_EXISTS;

/**
 * 分项层级配置 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class SubitemLevelServiceImpl implements SubitemLevelService {
    
    @Resource
    private SubitemLevelMapper subitemLevelMapper;
    
    @Override
    public Long createSubitemLevel(SubitemLevelCreateReqVO createReqVO) {
        // 通过编号检查分项是否存在
        validateSubitemLevelExists(createReqVO.getCode());
        // 插入
        SubitemLevelDO subitemLevel = SubitemLevelConvert.INSTANCE.convert(createReqVO);
        subitemLevelMapper.insert(subitemLevel);
        // 返回
        return subitemLevel.getId();
    }
    
    /**
     * 判断当前编码是否重复，如果重复则抛出异常
     *
     * @param code 当前编码
     */
    private void validateSubitemLevelExists(String code) {
        boolean isExists = subitemLevelMapper.exists(Wrappers.<SubitemLevelDO>lambdaQuery()
                .eq(SubitemLevelDO::getCode, code));
        if (isExists) {
            throw ServiceExceptionUtil.exception("当前 code 已经存在");
        }
    }
    
    @Override
    public void updateSubitemLevel(SubitemLevelUpdateReqVO updateReqVO) {
        // 校验存在
        SubitemLevelDO existsSubitemLevelDO = validateSubitemLevelExists(updateReqVO.getId());
        if (!StrUtil.equals(existsSubitemLevelDO.getCode(), updateReqVO.getCode())) {
            validateSubitemLevelExists(updateReqVO.getCode());
        }
        List<SubitemLevelTreeRepVO> allTree = subitemLevelMapper.getAllTree();
        List<Long> idsList = new ArrayList<>();
        idsList.add(updateReqVO.getId());
        getSubSubitemLevelIds(idsList, allTree, updateReqVO.getId());
        if(ObjUtil.isNotNull(updateReqVO.getParentId()) && idsList.contains(updateReqVO.getParentId())){
            throw exception("上级不能是自己和自己子级，请重新选择");
        }

        // 更新
        SubitemLevelDO updateObj = SubitemLevelConvert.INSTANCE.convert(updateReqVO);
        subitemLevelMapper.updateById(updateObj);
    }

    private void getSubSubitemLevelIds(List<Long> idsList,List<SubitemLevelTreeRepVO> list, Long parentId) {
        if (ArrayUtil.isNotEmpty(list)) {
            for (SubitemLevelTreeRepVO vo : list) {
                if (null != parentId && parentId.equals(vo.getParentId())) {
                    if (vo.getTreeCount() > 0) {
                        getSubSubitemLevelIds(idsList, list, vo.getId());
                    }
                    idsList.add(vo.getId());
                }
            }
        }
    }

    @Override
    public void deleteSubitemLevel(Long id) {
        // 校验存在
        validateSubitemLevelExists(id);
        Long count = subitemLevelMapper.selectCount(Wrappers.<SubitemLevelDO>lambdaQuery()
                .eq(SubitemLevelDO::getParentId, id));
        if(count > 0){
            throw exception("存在子级绑定关系，无法删除");
        }

        // 删除
        subitemLevelMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private SubitemLevelDO validateSubitemLevelExists(Long id) {
        SubitemLevelDO result = subitemLevelMapper.selectById(id);
        if (result == null) {
            throw exception(SUBITEM_LEVEL_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchSubitemLevel(Set<Long> ids) {
        // 校验存在
        validateSubitemLevelExists(ids);
        // 删除
        subitemLevelMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<SubitemLevelDO> validateSubitemLevelExists(Set<Long> ids) {
        List<SubitemLevelDO> resultList = subitemLevelMapper
                .selectList(SubitemLevelDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(SubitemLevelDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    SUBITEM_LEVEL_NOT_EXISTS.getCode(),
                    SUBITEM_LEVEL_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public SubitemLevelDO getSubitemLevel(Long id) {
        return subitemLevelMapper.selectById(id);
    }
    
    @Override
    public List<SubitemLevelDO> getSubitemLevelList(Collection<Long> ids) {
        return subitemLevelMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<SubitemLevelDO> getSubitemLevelPage(SubitemLevelPageReqVO pageReqVO) {
        return subitemLevelMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<SubitemLevelDO> getSubitemLevelList(SubitemLevelExportReqVO exportReqVO) {
        return subitemLevelMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<SubitemLevelDO> getAllSubitemLevelList() {
        return subitemLevelMapper.selectList(new SubitemLevelExportReqVO());
    }
    
    @Override
    public BaseMapperX<SubitemLevelDO> getBaseMapper() {
        return subitemLevelMapper;
    }
    
    @Override
    public List<SubitemLevelDO> getSubitemLevelListByParentId(Long parentId) {
        return subitemLevelMapper.selectList(new LambdaQueryWrapperX<SubitemLevelDO>()
                .eq(SubitemLevelDO::getParentId, parentId)
                .or()
                .eq(SubitemLevelDO::getId, parentId));
    }

    @Override
    public List<SubitemLevelDO> getDirectChildren() {
        return subitemLevelMapper.selectDirectChildren();
    }
}
