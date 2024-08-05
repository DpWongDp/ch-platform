package com.sn.platform.module.security.service.personnel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelExportReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelPageReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceInfoFactory;
import com.sn.platform.module.security.convert.personnel.PersonnelConvert;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.dal.mysql.personnel.PersonnelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PERSONNEL_NOT_EXISTS;

/**
 * 人员信息 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class PersonnelServiceImpl implements PersonnelService {

    @Resource
    private PersonnelMapper personnelMapper;

    @Value("${videoMonitoring.factoryCode}")
    private String factoryCode;

    @Override
    public String createPersonnel(PersonnelCreateReqVO createReqVO) throws Exception {
        // 插入
        PersonnelDO personnel = PersonnelConvert.INSTANCE.convert(createReqVO);
        personnel.setId(IdGenerator.getGeneratorId());
        personnelMapper.insert(personnel);
        FaceInfoFactory.create(factoryCode).addPersonnelToGroup(personnel.getId(), createReqVO.getGroupId());
        // 返回
        return personnel.getId();
    }

    @Override
    public void updatePersonnel(PersonnelUpdateReqVO updateReqVO) throws Exception {
        // 校验存在
        validatePersonnelExists(updateReqVO.getId());
        // 更新
        PersonnelDO updateObj = PersonnelConvert.INSTANCE.convert(updateReqVO);
        FaceInfoFactory.create(factoryCode).updatePersonnel(updateReqVO);
        personnelMapper.updateById(updateObj);
    }

    @Override
    public void deletePersonnel(String id, String groupId) throws Exception {
        // 校验存在
        validatePersonnelExists(id);
        FaceInfoFactory.create(factoryCode).removePersonnelFromGroup(id, groupId);
        // 删除
        personnelMapper.deleteById(id);
    }

    private void validatePersonnelExists(String id) {
        if (personnelMapper.selectById(id) == null) {
            throw exception(PERSONNEL_NOT_EXISTS);
        }
    }

    @Override
    public PersonnelDO getPersonnel(String id) {
        return personnelMapper.selectById(id);
    }

    @Override
    public List<PersonnelDO> getPersonnelList(Collection<String> ids) {
        return personnelMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PersonnelDO> getPersonnelPage(PersonnelPageReqVO pageReqVO) {
        return personnelMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PersonnelDO> getPersonnelList(PersonnelExportReqVO exportReqVO) {
        return personnelMapper.selectList(exportReqVO);
    }

    @Override
    public PageResult<PersonnelDO> findListPage(PersonnelPageReqVO personnel, PageParam page) {
        IPage<PersonnelDO> page1 = new Page<>(page.getPageNo(), page.getPageSize());
        personnelMapper.findListPage(personnel, page1);
        return new PageResult<>(page1.getRecords(), page1.getTotal());
    }

    @Override
    public boolean synPersonnel(PersonnelUpdateReqVO personnel) {
        PersonnelDO personnelDO = PersonnelConvert.INSTANCE.convert(personnel);
        personnelDO.setUpdater("1");
        try {
            return personnelMapper.insert(personnelDO) != 0;
        }catch (DuplicateKeyException e){
            return personnelMapper.updateById(personnelDO) != 0;
        }
    }

}
