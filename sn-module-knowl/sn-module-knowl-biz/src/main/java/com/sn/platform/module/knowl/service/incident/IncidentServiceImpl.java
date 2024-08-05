package com.sn.platform.module.knowl.service.incident;

import cn.hutool.core.io.IoUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentExportReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentPageReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentUpdateReqVO;
import com.sn.platform.module.knowl.convert.incident.IncidentConvert;
import com.sn.platform.module.knowl.dal.dataobject.incident.IncidentDO;
import com.sn.platform.module.knowl.dal.mysql.incident.IncidentMapper;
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
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.INCIDENT_NOT_EXISTS;

/**
 * 安全知识事故案例库 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class IncidentServiceImpl implements IncidentService {

    @Resource
    private IncidentMapper incidentMapper;

    @Resource
    private FileApi fileApi;

    @Override
    public String uploadIncidentFile(MultipartFile file) throws IOException {
        return fileApi.createFile(file.getOriginalFilename(),"knowl/incident/" + file.getOriginalFilename(),
                IoUtil.readBytes(file.getInputStream()));
    }

    @Override
    public Long createIncident(IncidentCreateReqVO createReqVO) {
        // 插入
        IncidentDO incident = IncidentConvert.INSTANCE.convert(createReqVO);
        incidentMapper.insert(incident);
        // 返回
        return incident.getId();
    }

    @Override
    public void updateIncident(IncidentUpdateReqVO updateReqVO) {
        // 校验存在
        validateIncidentExists(updateReqVO.getId());
        // 更新
        IncidentDO updateObj = IncidentConvert.INSTANCE.convert(updateReqVO);
        incidentMapper.updateById(updateObj);
    }

    @Override
    public void deleteIncident(Long id) {
        // 校验存在
        validateIncidentExists(id);
        // 删除
        incidentMapper.deleteById(id);
    }

    private void validateIncidentExists(Long id) {
        if (incidentMapper.selectById(id) == null) {
            throw exception(INCIDENT_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchIncident(Set<Long> ids) {
        // 校验存在
        validateIncidentExists(ids);
        // 删除
        incidentMapper.deleteBatchIds(ids);
    }

    private void validateIncidentExists(Set<Long> ids) {
        Set<Long> idResult = incidentMapper
                .selectList(IncidentDO::getId, ids)
                .stream()
                .map(IncidentDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INCIDENT_NOT_EXISTS.getCode(),
                    INCIDENT_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public IncidentDO getIncident(Long id) {
        return incidentMapper.selectById(id);
    }

    @Override
    public List<IncidentDO> getIncidentList(Collection<Long> ids) {
        return incidentMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<IncidentDO> getIncidentPage(IncidentPageReqVO pageReqVO) {
        return incidentMapper.selectPage(pageReqVO);
    }

    @Override
    public List<IncidentDO> getIncidentList(IncidentExportReqVO exportReqVO) {
        return incidentMapper.selectList(exportReqVO);
    }

}
