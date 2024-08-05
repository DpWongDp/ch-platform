package com.sn.platform.module.knowl.service.others;

import cn.hutool.core.io.IoUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersExportReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersPageReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersUpdateReqVO;
import com.sn.platform.module.knowl.convert.others.OthersConvert;
import com.sn.platform.module.knowl.dal.dataobject.others.OthersDO;
import com.sn.platform.module.knowl.dal.mysql.others.OthersMapper;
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
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.OTHERS_NOT_EXISTS;

/**
 * 安全知识其他库 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class OthersServiceImpl implements OthersService {


    @Resource
    private OthersMapper othersMapper;

    @Resource
    private FileApi fileApi;

    @Override
    public String uploadLawsFile(MultipartFile file) throws IOException {
        return fileApi.createFile(file.getOriginalFilename(), "/knowl/others/" + file.getOriginalFilename(),
                IoUtil.readBytes(file.getInputStream()));
    }

    @Override
    public Long createOthers(OthersCreateReqVO createReqVO) {
        // 插入
        OthersDO others = OthersConvert.INSTANCE.convert(createReqVO);
        othersMapper.insert(others);
        // 返回
        return others.getId();
    }

    @Override
    public void updateOthers(OthersUpdateReqVO updateReqVO) {
        // 校验存在
        validateOthersExists(updateReqVO.getId());
        // 更新
        OthersDO updateObj = OthersConvert.INSTANCE.convert(updateReqVO);
        othersMapper.updateById(updateObj);
    }

    @Override
    public void deleteOthers(Long id) {
        // 校验存在
        validateOthersExists(id);
        // 删除
        othersMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private OthersDO validateOthersExists(Long id) {
        OthersDO result = othersMapper.selectById(id);
        if (result == null) {
            throw exception(OTHERS_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchOthers(Set<Long> ids) {
        // 校验存在
        validateOthersExists(ids);
        // 删除
        othersMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private void validateOthersExists(Set<Long> ids) {
        Set<Long> idResult = othersMapper
                .selectList(OthersDO::getId,ids)
                .stream()
                .map(OthersDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)){
            ErrorCode checkTypeNotExists = new ErrorCode(
                    OTHERS_NOT_EXISTS.getCode(),
                    OTHERS_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public OthersDO getOthers(Long id) {
        return othersMapper.selectById(id);
    }

    @Override
    public List<OthersDO> getOthersList(Collection<Long> ids) {
        return othersMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OthersDO> getOthersPage(OthersPageReqVO pageReqVO) {
        return othersMapper.selectPage(pageReqVO);
    }

    @Override
    public List<OthersDO> getOthersList(OthersExportReqVO exportReqVO) {
        return othersMapper.selectList(exportReqVO);
    }

    @Override
    public List<OthersDO> getAllOthersList() {
        return othersMapper.selectList(new OthersExportReqVO());
    }

}
