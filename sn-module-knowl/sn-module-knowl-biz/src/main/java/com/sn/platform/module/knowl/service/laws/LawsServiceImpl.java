package com.sn.platform.module.knowl.service.laws;

import cn.hutool.core.io.IoUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsExportReqVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsPageReqVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsUpdateReqVO;
import com.sn.platform.module.knowl.convert.laws.LawsConvert;
import com.sn.platform.module.knowl.dal.dataobject.laws.LawsDO;
import com.sn.platform.module.knowl.dal.mysql.laws.LawsMapper;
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
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.LAWS_NOT_EXISTS;

/**
 * 安全知识法规库 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class LawsServiceImpl implements LawsService {

    @Resource
    private LawsMapper lawsMapper;

    @Resource
    private FileApi fileApi;

    @Override
    public String uploadLawsFile(MultipartFile file) throws IOException{
        return fileApi.createFile(file.getOriginalFilename(),"knowl/laws/" + file.getOriginalFilename(),
                IoUtil.readBytes(file.getInputStream()));
    }

    @Override
    public Long createLaws(LawsCreateReqVO createReqVO) {
        // 插入
        LawsDO laws = LawsConvert.INSTANCE.convert(createReqVO);
        lawsMapper.insert(laws);
        // 返回
        return laws.getId();
    }

    @Override
    public void updateLaws(LawsUpdateReqVO updateReqVO) {
        // 校验存在
        validateLawsExists(updateReqVO.getId());
        // 更新
        LawsDO updateObj = LawsConvert.INSTANCE.convert(updateReqVO);
        lawsMapper.updateById(updateObj);
    }

    @Override
    public void deleteLaws(Long id) {
        // 校验存在
        validateLawsExists(id);
        // 删除
        lawsMapper.deleteById(id);
    }

    private void validateLawsExists(Long id) {
        if (lawsMapper.selectById(id) == null) {
            throw exception(LAWS_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchLaws(Set<Long> ids) {
        // 校验存在
        validateLawsExists(ids);
        // 删除
        lawsMapper.deleteBatchIds(ids);
    }

    private void validateLawsExists(Set<Long> ids) {
        Set<Long> idResult = lawsMapper
                .selectList(LawsDO::getId, ids)
                .stream()
                .map(LawsDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    LAWS_NOT_EXISTS.getCode(),
                    LAWS_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public LawsDO getLaws(Long id) {
        return lawsMapper.selectById(id);
    }

    @Override
    public List<LawsDO> getLawsList(Collection<Long> ids) {
        return lawsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<LawsDO> getLawsPage(LawsPageReqVO pageReqVO) {
        return lawsMapper.selectPage(pageReqVO);
    }

    @Override
    public List<LawsDO> getLawsList(LawsExportReqVO exportReqVO) {
        return lawsMapper.selectList(exportReqVO);
    }

}
