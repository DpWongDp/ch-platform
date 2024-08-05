package com.sn.platform.module.assets.service.tooladjusting;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.*;
import com.sn.platform.module.assets.convert.tooladjusting.ToolAdjustingConvert;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import com.sn.platform.module.assets.dal.mysql.meteringtool.MeteringToolMapper;
import com.sn.platform.module.assets.dal.mysql.tooladjusting.ToolAdjustingMapper;
import com.sn.platform.module.assets.enums.tooladjusting.ToolStateEnum;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.METERING_TOOL_NOT_EXISTS;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.TOOL_ADJUSTING_NOT_EXISTS;

/**
 * 计量工具校准 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ToolAdjustingServiceImpl implements ToolAdjustingService {

    @Resource
    private ToolAdjustingMapper toolAdjustingMapper;
    @Resource
    private MeteringToolMapper meteringToolMapper;

    @Override
    public void disposeRecord(Long id) {
        validateToolAdjustingExists(id);

        toolAdjustingMapper.updateById(new ToolAdjustingDO()
                .setId(id).setState(ToolStateEnum.PROCESSING.getState()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void generateRecord(Long meteringToolId) {
        MeteringToolDO meteringToolDO = meteringToolMapper.selectById(meteringToolId);
        if(null != meteringToolDO){
            meteringToolMapper.updateById(new MeteringToolDO()
                    .setId(meteringToolId).setGenerateState(1));

            ToolAdjustingDO toolAdjusting = new ToolAdjustingDO();
            toolAdjusting.setValidTime(meteringToolDO.getValidTime());
            toolAdjusting.setMeteringToolId(meteringToolId);
            toolAdjusting.setState(ToolStateEnum.START.getState());
            toolAdjustingMapper.insert(toolAdjusting);
            //更新编号
            updateWorkCode(toolAdjusting);
        }else {
            throw new ServiceException(METERING_TOOL_NOT_EXISTS);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateWorkCode(ToolAdjustingDO entity) {
        entity.setWorkCode("JZ" + DateUtil.format(new Date(), "yyyy") + entity.getId());
        toolAdjustingMapper.updateById(entity);
    }

    @Override
    public Long createToolAdjusting(ToolAdjustingCreateReqVO createReqVO) {
        // 插入
        ToolAdjustingDO toolAdjusting = ToolAdjustingConvert.INSTANCE.convert(createReqVO);
        toolAdjustingMapper.insert(toolAdjusting);
        // 返回
        return toolAdjusting.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateToolAdjusting(ToolAdjustingUpdateReqVO updateReqVO) {
        // 校验存在
        ToolAdjustingDO toolAdjusting = toolAdjustingMapper.selectById(updateReqVO.getId());
        if (toolAdjusting == null) {
            throw exception(TOOL_ADJUSTING_NOT_EXISTS);
        }
        //更新生成状态和更新有效日期
        meteringToolMapper.updateById(new MeteringToolDO()
                .setId(toolAdjusting.getMeteringToolId())
                .setValidTime(updateReqVO.getValidTime())
                .setGenerateState(0));

        // 更新
        ToolAdjustingDO updateObj = ToolAdjustingConvert.INSTANCE.convert(updateReqVO);
        updateObj.setState(ToolStateEnum.END.getState());
        toolAdjustingMapper.updateById(updateObj);
    }

    @Override
    public void deleteToolAdjusting(Long id) {
        // 校验存在
        validateToolAdjustingExists(id);
        // 删除
        toolAdjustingMapper.deleteById(id);
    }

    private void validateToolAdjustingExists(Long id) {
        if (toolAdjustingMapper.selectById(id) == null) {
            throw exception(TOOL_ADJUSTING_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchToolAdjusting(Set<Long> ids) {
        // 校验存在
        validateToolAdjustingExists(ids);
        // 删除
        toolAdjustingMapper.deleteBatchIds(ids);
    }

    private void validateToolAdjustingExists(Set<Long> ids) {
        Set<Long> idResult = toolAdjustingMapper
            .selectList(ToolAdjustingDO::getId, ids)
            .stream()
            .map(ToolAdjustingDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TOOL_ADJUSTING_NOT_EXISTS.getCode(),
            TOOL_ADJUSTING_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public ToolAdjustingRespVO getToolAdjusting(Long id) {
        ToolAdjustingRespVO convert = ToolAdjustingConvert.INSTANCE.convert(toolAdjustingMapper.selectById(id));
        MeteringToolDO meteringToolDO = meteringToolMapper.selectById(convert.getMeteringToolId());
        if(null != meteringToolDO){
            convert.setName(meteringToolDO.getName());
            convert.setManageCode(meteringToolDO.getManageCode());
            convert.setRobotCode(meteringToolDO.getRobotCode());
            convert.setSpec(meteringToolDO.getSpec());
            convert.setMakeName(meteringToolDO.getMakeName());
            convert.setSpaceId(meteringToolDO.getSpaceId());
            convert.setSpaceName(meteringToolDO.getSpaceName());
        }
        return convert;
    }

    @Override
    public List<ToolAdjustingDO> getToolAdjustingList(Collection<Long> ids) {
        return toolAdjustingMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ToolAdjustingRespVO> getToolAdjustingPage(ToolAdjustingPageReqVO pageReqVO) {
        Page<ToolAdjustingPageReqVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<ToolAdjustingRespVO> iPage = toolAdjustingMapper.selectPage(page, pageReqVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<ToolAdjustingDO> getToolAdjustingList(ToolAdjustingExportReqVO exportReqVO) {
        return toolAdjustingMapper.selectList(exportReqVO);
    }

}
