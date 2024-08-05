package com.sn.platform.module.energy.service.standard;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardCreateReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardExportReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardPageReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardUpdateReqVO;
import com.sn.platform.module.energy.convert.standard.StandardConvert;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.dal.mysql.standard.StandardMapper;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.STANDARD_NOT_EXISTS;

/**
 * 基准值配置 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class StandardServiceImpl implements StandardService {

    @Resource
    private StandardMapper standardMapper;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Long createStandard(StandardCreateReqVO createReqVO) {
        // 插入
        StandardDO standard = StandardConvert.INSTANCE.convert(createReqVO);
        standardMapper.insert(standard);
        // 返回
        return standard.getId();
    }

    @Override
    public void updateStandard(StandardUpdateReqVO updateReqVO) {
        // 校验存在
        validateStandardExists(updateReqVO.getId());
        // 更新
        StandardDO updateObj = StandardConvert.INSTANCE.convert(updateReqVO);
        standardMapper.updateById(updateObj);
    }

    @Override
    public void deleteStandard(Long id) {
        // 校验存在
        validateStandardExists(id);
        // 删除
        standardMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private StandardDO validateStandardExists(Long id) {
        StandardDO result = standardMapper.selectById(id);
        if (result == null) {
            throw exception(STANDARD_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchStandard(Set<Long> ids) {
        // 校验存在
        validateStandardExists(ids);
        // 删除
        standardMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<StandardDO> validateStandardExists(Set<Long> ids) {
        List<StandardDO> resultList = standardMapper
            .selectList(StandardDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(StandardDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            STANDARD_NOT_EXISTS.getCode(),
            STANDARD_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public StandardDO getStandard(Long id) {
        return standardMapper.selectById(id);
    }

    @Override
    public List<StandardDO> getStandardList(Collection<Long> ids) {
        return standardMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<StandardDO> getStandardPage(StandardPageReqVO pageReqVO) {
        PageResult<StandardDO> pageResult=standardMapper.selectPage(pageReqVO);
        if (pageResult.getList().size()>0) {
            pageResult.getList().stream().forEach(e -> {
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                if (ObjectUtil.isNotEmpty(user.getData())) {

                    e.setCreator(user.getData().getNickname());
                }
            });
        }

        return pageResult;
    }

    @Override
    public List<StandardDO> getStandardList(StandardExportReqVO exportReqVO) {
        return standardMapper.selectList(exportReqVO);
    }

    @Override
    public List<StandardDO> getAllStandardList() {
        return standardMapper.selectList(new StandardExportReqVO());
    }

}
