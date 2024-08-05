package com.sn.platform.module.risk.service.inspectsignin;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInUpdateReqVO;
import com.sn.platform.module.risk.convert.inspectsignin.InspectSignInConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.inspectsignin.InspectSignInDO;
import com.sn.platform.module.risk.dal.mysql.inspectsignin.InspectSignInMapper;
import com.sn.platform.module.risk.enums.inspectrecord.RecordInspectState;
import com.sn.platform.module.risk.enums.inspectsignin.InspectSignInTypeEnum;
import com.sn.platform.module.risk.service.inspectrecord.InspectRecordService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_SIGN_IN_CANNOT_MODIFY_EXISTS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_SIGN_IN_NOT_EXISTS;

/**
 * 检查人员签到 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
public class InspectSignInServiceImpl implements InspectSignInService {

    @Resource
    private InspectSignInMapper inspectSignInMapper;
    @Resource
    @Lazy
    private InspectRecordService recordService;

    @Override
    public Long createInspectSignIn(InspectSignInCreateReqVO createReqVO) {
        // 插入
        InspectSignInDO inspectSignIn = InspectSignInConvert.INSTANCE.convert(createReqVO);
        // // 自动注入时间失败，手动写入
        inspectSignIn.setCreateTime(LocalDateTime.now());
        inspectSignInMapper.insert(inspectSignIn);
        // 返回
        return inspectSignIn.getId();
    }

    @Override
    public void updateInspectSignIn(InspectSignInUpdateReqVO updateReqVO) {
        // 校验存在
        InspectSignInDO originInspectSignInRecord = validateInspectSignInExists(updateReqVO.getId());
        // 已经签到 or 请假的数据不允许操作
        if (InspectSignInTypeEnum.checked.ordinal() == originInspectSignInRecord.getType()
                || InspectSignInTypeEnum.vacate.ordinal() == originInspectSignInRecord.getType()) {
            log.error("已经签到 or 请假的数据不允许操作 {}: [{}]",
                    INSPECT_SIGN_IN_CANNOT_MODIFY_EXISTS.getMsg(), updateReqVO.getId());
            throw exception("当前数据不能进行操作");
        }
        
        // 更新
        InspectSignInDO updateObj = InspectSignInConvert.INSTANCE.convert(updateReqVO);
        
        // 判断归属于的安全检查记录，是否允许对当前签到记录进行操作
        InspectRecordDO inspectRecordDO = recordService.getInspectRecord(updateObj.getRecordId());
        if (inspectRecordDO.getInspectState() == RecordInspectState.CHECKED.byteValue()) {
            log.error("当前数据不能操作 {}: [{}]", INSPECT_SIGN_IN_CANNOT_MODIFY_EXISTS.getMsg(), updateReqVO.getId());
            throw exception(INSPECT_SIGN_IN_CANNOT_MODIFY_EXISTS);
        }
        
        // 如果是请假，则无签名图，
        if (updateObj.getType() == InspectSignInTypeEnum.checked.ordinal() && StrUtil.isBlank(updateObj.getSignInPic())) {
            log.error("签名照片不能为空 {}: [{}]",
                    INSPECT_SIGN_IN_CANNOT_MODIFY_EXISTS.getMsg(), updateReqVO.getId());
            throw exception("签名照片不能为空");
        } else if (updateObj.getType() == InspectSignInTypeEnum.vacate.ordinal()) {
            updateObj.setSignInPic(null);
        }
        // 更新签名时间
        updateObj.setSignInTime(LocalDateTime.now());
        inspectSignInMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectSignIn(Long id) {
        // 校验存在
        validateInspectSignInExists(id);
        // 删除
        inspectSignInMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private InspectSignInDO validateInspectSignInExists(Long id) {
        InspectSignInDO result = inspectSignInMapper.selectById(id);
        if (result == null) {
            throw exception(INSPECT_SIGN_IN_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchInspectSignIn(Set<Long> ids) {
        // 校验存在
        validateInspectSignInExists(ids);
        // 删除
        inspectSignInMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<InspectSignInDO> validateInspectSignInExists(Set<Long> ids) {
        List<InspectSignInDO> resultList = inspectSignInMapper
            .selectList(InspectSignInDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(InspectSignInDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            INSPECT_SIGN_IN_NOT_EXISTS.getCode(),
            INSPECT_SIGN_IN_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public InspectSignInDO getInspectSignIn(Long id) {
        return inspectSignInMapper.selectById(id);
    }

    @Override
    public List<InspectSignInDO> getInspectSignInList(Collection<Long> ids) {
        return inspectSignInMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<InspectSignInDO> getInspectSignInPage(InspectSignInPageReqVO pageReqVO) {
        return inspectSignInMapper.selectPage(pageReqVO);
    }

    @Override
    public List<InspectSignInDO> getInspectSignInList(InspectSignInExportReqVO exportReqVO) {
        return inspectSignInMapper.selectList(exportReqVO);
    }

    @Override
    public List<InspectSignInDO> getAllInspectSignInList() {
        return inspectSignInMapper.selectList(new InspectSignInExportReqVO());
    }
    
    @Override
    public List<InspectSignInDO> getInspectSignInListByRecordId(Long recordId) {
        return inspectSignInMapper.selectList(
                Wrappers.<InspectSignInDO>lambdaQuery()
                        .eq(InspectSignInDO::getRecordId, recordId)
        );
    }
    
    @Override
    public Integer deleteByRecord(Long recordId) {
        return inspectSignInMapper.delete(
                Wrappers.<InspectSignInDO>lambdaQuery()
                        .eq(InspectSignInDO::getRecordId, recordId)
        );
    }
    
}
