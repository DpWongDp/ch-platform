package com.sn.platform.module.security.service.personnelgrouprelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationUpdateReqVO;
import com.sn.platform.module.security.convert.personnelgrouprelation.PersonnelGroupRelationConvert;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import com.sn.platform.module.security.dal.mysql.personnelgrouprelation.PersonnelGroupRelationMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PERSONNEL_GROUP_RELATION_NOT_EXISTS;

/**
 * 人员与人脸组关系 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class PersonnelGroupRelationServiceImpl implements PersonnelGroupRelationService {

    @Resource
    private PersonnelGroupRelationMapper personnelGroupRelationMapper;

    @Override
    public String createPersonnelGroupRelation(PersonnelGroupRelationCreateReqVO createReqVO) {
        // 插入
        PersonnelGroupRelationDO personnelGroupRelation = PersonnelGroupRelationConvert.INSTANCE.convert(createReqVO);
        personnelGroupRelationMapper.insert(personnelGroupRelation);
        // 返回
        return personnelGroupRelation.getPersonnelId();
    }

    @Override
    public void updatePersonnelGroupRelation(PersonnelGroupRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validatePersonnelGroupRelationExists(updateReqVO.getPersonnelId());
        // 更新
        PersonnelGroupRelationDO updateObj = PersonnelGroupRelationConvert.INSTANCE.convert(updateReqVO);
        personnelGroupRelationMapper.updateById(updateObj);
    }

    @Override
    public void deletePersonnelGroupRelation(String id) {
        // 校验存在
        validatePersonnelGroupRelationExists(id);
        // 删除
        personnelGroupRelationMapper.deleteById(id);
    }

    private void validatePersonnelGroupRelationExists(String id) {
        if (personnelGroupRelationMapper.selectById(id) == null) {
            throw exception(PERSONNEL_GROUP_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public PersonnelGroupRelationDO getPersonnelGroupRelation(String id) {
        return personnelGroupRelationMapper.selectById(id);
    }

    @Override
    public List<PersonnelGroupRelationDO> getPersonnelGroupRelationList(Collection<String> ids) {
        return personnelGroupRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PersonnelGroupRelationDO> getPersonnelGroupRelationPage(PersonnelGroupRelationPageReqVO pageReqVO) {
        return personnelGroupRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PersonnelGroupRelationDO> getPersonnelGroupRelationList(PersonnelGroupRelationExportReqVO exportReqVO) {
        return personnelGroupRelationMapper.selectList(exportReqVO);
    }

}
