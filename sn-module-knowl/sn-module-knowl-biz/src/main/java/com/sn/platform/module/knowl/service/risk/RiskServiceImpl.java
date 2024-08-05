package com.sn.platform.module.knowl.service.risk;

import cn.hutool.core.io.IoUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskExportReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskPageReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskUpdateReqVO;
import com.sn.platform.module.knowl.convert.risk.RiskConvert;
import com.sn.platform.module.knowl.dal.dataobject.risk.RiskDO;
import com.sn.platform.module.knowl.dal.mysql.risk.RiskMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.RISK_NOT_EXISTS;

/**
 * 安全知识行业风险库 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class RiskServiceImpl implements RiskService {

    @Resource
    private RiskMapper riskMapper;

    @Resource
    private FileApi fileApi;

    @Override
    public String uploadRiskFile(MultipartFile file) throws IOException {
        return fileApi.createFile(file.getOriginalFilename(),"knowl/risk/" + file.getOriginalFilename(),
                IoUtil.readBytes(file.getInputStream()));
    }

    @Override
    public Long createRisk(RiskCreateReqVO createReqVO) {
        // 插入
        RiskDO risk = RiskConvert.INSTANCE.convert(createReqVO);
        riskMapper.insert(risk);
        // 返回
        return risk.getId();
    }

    @Override
    public void updateRisk(RiskUpdateReqVO updateReqVO) {
        // 校验存在
        validateRiskExists(updateReqVO.getId());
        // 更新
        RiskDO updateObj = RiskConvert.INSTANCE.convert(updateReqVO);
        riskMapper.updateById(updateObj);
    }

    @Override
    public void deleteRisk(Long id) {
        // 校验存在
        validateRiskExists(id);
        // 删除
        riskMapper.deleteById(id);
    }

    private void validateRiskExists(Long id) {
        if (riskMapper.selectById(id) == null) {
            throw exception(RISK_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchRisk(Set<Long> ids) {
        // 校验存在
        validateRiskExists(ids);
        // 删除
        riskMapper.deleteBatchIds(ids);
    }

    private void validateRiskExists(Set<Long> ids) {
        Set<Long> idResult = riskMapper
                .selectList(RiskDO::getId, ids)
                .stream()
                .map(RiskDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    RISK_NOT_EXISTS.getCode(),
                    RISK_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public RiskDO getRisk(Long id) {
        return riskMapper.selectById(id);
    }

    @Override
    public List<RiskDO> getRiskList(Collection<Long> ids) {
        return riskMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<RiskDO> getRiskPage(RiskPageReqVO pageReqVO) {
        return riskMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RiskDO> getRiskList(RiskExportReqVO exportReqVO) {
        return riskMapper.selectList(exportReqVO);
    }

}
