package com.sn.platform.module.security.service.facelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeployVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistExportReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistPageReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistUpdateReqVO;
import com.sn.platform.module.security.convert.facelist.FacelistConvert;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import com.sn.platform.module.security.dal.dataobject.facelist.FacelistDO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.dal.mysql.faceinfo.FaceInfoMapper;
import com.sn.platform.module.security.dal.mysql.facelist.FacelistMapper;
import com.sn.platform.module.security.dal.mysql.personnelgrouprelation.PersonnelGroupRelationMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.FACE_LIST_NOT_EXISTS;

/**
 * 人脸列 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class FacelistServiceImpl implements FacelistService {

    @Resource
    private FacelistMapper facelistMapper;
    @Resource
    private FaceInfoMapper faceInfoMapper;
    @Resource
    private PersonnelGroupRelationMapper personnelGroupRelationDao;

    @Override
    public String createFacelist(FacelistCreateReqVO createReqVO) {
        // 插入
        FacelistDO facelist = FacelistConvert.INSTANCE.convert(createReqVO);
        facelist.setId(IdGenerator.getGeneratorId());
        if (StringUtils.isEmpty(facelist.getDeployDeviceRelations())) {
            facelist.setDeployDeviceRelations("[]");
        }
        facelistMapper.insert(facelist);
        // 返回
        return facelist.getId();
    }

    @Override
    public void updateFacelist(FacelistUpdateReqVO updateReqVO) {
        // 校验存在
        validateFacelistExists(updateReqVO.getId());
        // 更新
        FacelistDO updateObj = FacelistConvert.INSTANCE.convert(updateReqVO);
        facelistMapper.updateById(updateObj);
    }

    @Override
    public void deleteFacelist(String id) {
        // 校验存在
        validateFacelistExists(id);
        // 删除
        facelistMapper.deleteById(id);
    }

    private void validateFacelistExists(String id) {
        if (facelistMapper.selectById(id) == null) {
            throw exception(FACE_LIST_NOT_EXISTS);
        }
    }

    @Override
    public FacelistDO getFacelist(String id) {
        return facelistMapper.selectById(id);
    }

    @Override
    public List<FacelistDO> getFacelistList(Collection<String> ids) {
        return facelistMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<FacelistDO> getFacelistPage(FacelistPageReqVO pageReqVO) {
        return facelistMapper.selectPage(pageReqVO);
    }

    @Override
    public List<FacelistDO> getFacelistList(FacelistExportReqVO exportReqVO) {
        return facelistMapper.selectList(exportReqVO);
    }


    /**
     * 新增人脸组布控
     * @param faceGroupDeploy
     */
    @Override
    public String insertFaceList(FaceGroupDeployVO faceGroupDeploy) {
        faceGroupDeploy.setId(IdGenerator.getGeneratorId());
        FacelistDO insert = new FacelistDO();
        BeanUtils.copyProperties(faceGroupDeploy, insert);
        if (StringUtils.isEmpty(insert.getDeployDeviceRelations())) {
            insert.setDeployDeviceRelations("[]");
        }
        facelistMapper.insert(insert);
        //查出分组中所有人员进行人脸布控
        List<PersonnelDO> personList = personnelGroupRelationDao.findAllPersonInGroup(faceGroupDeploy.getGroupId());
        circulationInsert(faceGroupDeploy,personList);
        return faceGroupDeploy.getId();
    }

    /**
     * 循环进行人脸布控新增
     */
    private void circulationInsert(FaceGroupDeployVO faceGroupDeploy, List<PersonnelDO> list) {
        list.forEach(personnel -> {
            FaceInfoDO faceInfo = new FaceInfoDO();
            faceInfo.setPersonnelId(personnel.getId());
            faceInfo.setListId(faceGroupDeploy.getGroupId());
            try {
                //把人脸组布控中相同字段值赋予人脸布控
                BeanUtils.copyProperties(faceGroupDeploy,faceInfo);
                faceInfo.setId(IdGenerator.getGeneratorId());
                faceInfoMapper.insert(faceInfo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    /**
     * 修改人脸组布控
     * @param faceGroupDeploy
     */
    @Override
    public void updateFaceList(FaceGroupDeployVO faceGroupDeploy) {
        FacelistDO update = new FacelistDO();
        BeanUtils.copyProperties(faceGroupDeploy, update);
        facelistMapper.updateById(update);
    }

    /**
     * 删除人脸组布控
     * @param id
     */
    @Override
    public Boolean deleteFaceList(String id) {
        FacelistDO faceGroupDeploy = facelistMapper.selectById(id);
        faceInfoMapper.deleteByListId(faceGroupDeploy.getGroupId());
        int result = facelistMapper.deleteById(id);
        if (result > 0) {
            return true;
        }
        return false;
    }


}
