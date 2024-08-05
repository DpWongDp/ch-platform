package com.sn.platform.module.security.service.deploydevicerelation;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationUpdateReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FaceGroupDeployPage;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistRespVO;
import com.sn.platform.module.security.convert.deploydevicerelation.DeployDeviceRelationConvert;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import com.sn.platform.module.security.dal.mysql.deploydevicerelation.DeployDeviceRelationMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.DEPLOY_DEVICE_RELATION_NOT_EXISTS;

/**
 * 人员与人脸组关系 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class DeployDeviceRelationServiceImpl implements DeployDeviceRelationService {

    @Resource
    private DeployDeviceRelationMapper deployDeviceRelationMapper;

    @Override
    public String createDeployDeviceRelation(DeployDeviceRelationCreateReqVO createReqVO) {
        // 插入
        DeployDeviceRelationDO deployDeviceRelation = DeployDeviceRelationConvert.INSTANCE.convert(createReqVO);
        deployDeviceRelation.setDeployId(IdGenerator.getGeneratorId());
        deployDeviceRelationMapper.insert(deployDeviceRelation);
        // 返回
        return deployDeviceRelation.getDeployId();
    }

    @Override
    public void updateDeployDeviceRelation(DeployDeviceRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeployDeviceRelationExists(updateReqVO.getDeployId());
        // 更新
        DeployDeviceRelationDO updateObj = DeployDeviceRelationConvert.INSTANCE.convert(updateReqVO);
        deployDeviceRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeployDeviceRelation(String id) {
        // 校验存在
        validateDeployDeviceRelationExists(id);
        // 删除
        deployDeviceRelationMapper.deleteById(id);
    }

    private void validateDeployDeviceRelationExists(String id) {
        if (deployDeviceRelationMapper.selectById(id) == null) {
            throw exception(DEPLOY_DEVICE_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public DeployDeviceRelationDO getDeployDeviceRelation(String id) {
        return deployDeviceRelationMapper.selectById(id);
    }

    @Override
    public List<DeployDeviceRelationDO> getDeployDeviceRelationList(Collection<String> ids) {
        return deployDeviceRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeployDeviceRelationDO> getDeployDeviceRelationPage(DeployDeviceRelationPageReqVO pageReqVO) {
        return deployDeviceRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DeployDeviceRelationDO> getDeployDeviceRelationList(DeployDeviceRelationExportReqVO exportReqVO) {
        return deployDeviceRelationMapper.selectList(exportReqVO);
    }
    @Override
    public void insertDeployDeviceRel(DeployDeviceRelationDO deviceRelation) {
        deployDeviceRelationMapper.insert(deviceRelation);
    }


    @Override
    public void deleteDeployDeviceRel(DeployDeviceRelationDO deviceRelation) {
        deployDeviceRelationMapper.deleteByPrimaryKey(deviceRelation);
    }

    @Override
    public PageResult<FacelistRespVO> syncDeployPage(FaceGroupDeployPage faceGroupDeploy) {
        IPage<FacelistRespVO> page1 = new Page<>(faceGroupDeploy.getPageNo(), faceGroupDeploy.getPageSize());
        deployDeviceRelationMapper.syncDeployPage(faceGroupDeploy, page1);
        return new PageResult<>(page1.getRecords(), page1.getTotal());
    }
}
