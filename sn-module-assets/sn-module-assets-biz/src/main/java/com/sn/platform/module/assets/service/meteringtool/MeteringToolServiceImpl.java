package com.sn.platform.module.assets.service.meteringtool;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolCreateReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolExportReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolPageReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolUpdateReqVO;
import com.sn.platform.module.assets.convert.meteringtool.MeteringToolConvert;
import com.sn.platform.module.assets.convert.tooladjusting.ToolAdjustingConvert;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import com.sn.platform.module.assets.dal.mysql.meteringtool.MeteringToolMapper;
import com.sn.platform.module.assets.dal.mysql.tooladjusting.ToolAdjustingMapper;
import com.sn.platform.module.assets.enums.tooladjusting.ToolStateEnum;
import com.sn.platform.module.assets.service.tooladjusting.ToolAdjustingService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.METERING_TOOL_NOT_EXISTS;

/**
 * 计量工具 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class MeteringToolServiceImpl implements MeteringToolService {

    @Resource
    private MeteringToolMapper meteringToolMapper;
    @Resource
    private ToolAdjustingMapper toolAdjustingMapper;
    @Resource
    private ToolAdjustingService toolAdjustingService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createMeteringTool(MeteringToolCreateReqVO createReqVO) {
        // 插入计量工具信息
        MeteringToolDO meteringTool = MeteringToolConvert.INSTANCE.convert(createReqVO);
        meteringTool.setGenerateState(0);
        meteringToolMapper.insert(meteringTool);

        // 同时插入一条校准记录
        ToolAdjustingDO toolAdjusting = ToolAdjustingConvert.INSTANCE.convert(createReqVO);
        toolAdjusting.setMeteringToolId(meteringTool.getId());
        toolAdjusting.setState(ToolStateEnum.END.getState());
        toolAdjustingMapper.insert(toolAdjusting);
        toolAdjustingService.updateWorkCode(toolAdjusting);


        // 返回
        return meteringTool.getId();
    }

    @Override
    public void updateMeteringTool(MeteringToolUpdateReqVO updateReqVO) {
        // 校验存在
        validateMeteringToolExists(updateReqVO.getId());
        // 更新
        MeteringToolDO updateObj = MeteringToolConvert.INSTANCE.convert(updateReqVO);
        meteringToolMapper.updateById(updateObj);
    }

    @Override
    public void deleteMeteringTool(Long id) {
        // 校验存在
        validateMeteringToolExists(id);
        // 删除
        meteringToolMapper.deleteById(id);
    }

    private void validateMeteringToolExists(Long id) {
        if (meteringToolMapper.selectById(id) == null) {
            throw exception(METERING_TOOL_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchMeteringTool(Set<Long> ids) {
        // 校验存在
        validateMeteringToolExists(ids);
        // 删除
        meteringToolMapper.deleteBatchIds(ids);
    }

    private void validateMeteringToolExists(Set<Long> ids) {
        Set<Long> idResult = meteringToolMapper
            .selectList(MeteringToolDO::getId, ids)
            .stream()
            .map(MeteringToolDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            METERING_TOOL_NOT_EXISTS.getCode(),
            METERING_TOOL_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public MeteringToolDO getMeteringTool(Long id) {
        return meteringToolMapper.selectById(id);
    }

    @Override
    public List<MeteringToolDO> getMeteringToolList(Collection<Long> ids) {
        return meteringToolMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<MeteringToolDO> getMeteringToolPage(MeteringToolPageReqVO pageReqVO) {
        return meteringToolMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MeteringToolDO> getMeteringToolList(MeteringToolExportReqVO exportReqVO) {
        return meteringToolMapper.selectList(exportReqVO);
    }

}
