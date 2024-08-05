package com.sn.platform.module.security.service.facegroup;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupExportReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupPageReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;
import com.sn.platform.module.security.convert.facegroup.FaceGroupConvert;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import com.sn.platform.module.security.dal.mysql.facegroup.FaceGroupMapper;
import com.sn.platform.module.security.dal.mysql.personnelgrouprelation.PersonnelGroupRelationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.FACE_GROUP_NOT_EXISTS;

/**
 * 人脸组管理 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class FaceGroupServiceImpl implements FaceGroupService {

    @Resource
    private FaceGroupMapper faceGroupMapper;
    @Autowired
    private PersonnelGroupRelationMapper relationDao;
    @Override
    public String createFaceGroup(FaceGroupCreateReqVO createReqVO) {
        // 插入
        FaceGroupDO faceGroup = FaceGroupConvert.INSTANCE.convert(createReqVO);
        faceGroup.setId(IdGenerator.getGeneratorId());
        faceGroupMapper.insert(faceGroup);
        // 返回
        return faceGroup.getId();
    }

    @Override
    public void updateFaceGroup(FaceGroupUpdateReqVO updateReqVO) {
        // 校验存在
        validateFaceGroupExists(updateReqVO.getId());
        // 更新
        FaceGroupDO updateObj = FaceGroupConvert.INSTANCE.convert(updateReqVO);
        faceGroupMapper.updateById(updateObj);
    }

    @Override
    public void deleteFaceGroup(String id) {
        // 校验存在
        validateFaceGroupExists(id);
        // 删除
        faceGroupMapper.deleteById(id);
    }

    private void validateFaceGroupExists(String id) {
        if (faceGroupMapper.selectById(id) == null) {
            throw exception(FACE_GROUP_NOT_EXISTS);
        }
    }

    @Override
    public FaceGroupDO getFaceGroup(String id) {
        return faceGroupMapper.selectById(id);
    }

    @Override
    public List<FaceGroupDO> getFaceGroupList(Collection<String> ids) {
        return faceGroupMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<FaceGroupDO> getFaceGroupPage(FaceGroupPageReqVO pageReqVO) {
        return faceGroupMapper.selectPage(pageReqVO);
    }

    @Override
    public List<FaceGroupDO> getFaceGroupList(FaceGroupExportReqVO exportReqVO) {
        return faceGroupMapper.selectList(exportReqVO);
    }
    @Override
    public  PageResult<FaceGroupDO> findList(FaceGroupDO faceGroup, PageParam page) {

        IPage<FaceGroupDO> page1 = new Page<>(page.getPageNo(), page.getPageSize());
        faceGroupMapper.findListPage(faceGroup,page1);
        return new PageResult<>(page1.getRecords(), page1.getTotal());
    }

    @Override
    public FaceGroupDO getById(String id) {
        return faceGroupMapper.selectByPrimaryKey(id);
    }

    @Override
    public String addFaceGroup(FaceGroupDO faceGroup) throws Exception {
        faceGroup.setId(IdGenerator.getGeneratorId());
        int result = faceGroupMapper.insert(faceGroup);
        if (result <= 0) {
            throw exception("新增条数异常");
        }
        return faceGroup.getId();
    }

    @Override
    public void deleteFaceGroupById(String id) {
        faceGroupMapper.deleteByPrimaryKey(id);
    }

    @Override
    public void updateFaceGroup(FaceGroupDO faceGroup) {
        faceGroupMapper.updateByPrimaryKey(faceGroup);
    }

    @Transactional(rollbackFor ={Exception.class})
    @Override
    public void addPersonnelToGroup(String personnelIds, String faceGroupId) {
        //对人员ids进行分割
        String[] idArray = personnelIds.split(",");
        Arrays.stream(idArray).forEachOrdered(personnelId->{
            relationDao.deleteById(personnelId, faceGroupId);
            PersonnelGroupRelationDO pg = new PersonnelGroupRelationDO();
            pg.setGroupId(faceGroupId);
            pg.setPersonnelId(personnelId);
            relationDao.insert(pg);
        });
    }

    @Override
    public void deletePersonnelFromGroup(String personnelIds, String faceGroupId) {
        String[] idArray = personnelIds.split(",");
        if (idArray.length > 0) {
            for (String personnelId : idArray) {
                relationDao.deleteById(personnelId,faceGroupId);
            }
        }
    }


    @Override
    public PageResult<PersonnelDO> findAllPersonInGroup(PersonnelGroupRelationDO record, PageParam page) {
        IPage<PersonnelDO> page1 = new Page<>(page.getPageNo(), page.getPageSize());
        relationDao.findAllPersonInGroupPage(record.getGroupId(),page1);
        return new PageResult<>(page1.getRecords(), page1.getTotal());
    }
}
