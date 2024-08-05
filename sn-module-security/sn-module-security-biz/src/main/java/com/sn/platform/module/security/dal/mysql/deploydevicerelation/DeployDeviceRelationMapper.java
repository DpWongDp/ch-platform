package com.sn.platform.module.security.dal.mysql.deploydevicerelation;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FaceGroupDeployPage;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistRespVO;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员与人脸组关系 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface DeployDeviceRelationMapper extends BaseMapperX<DeployDeviceRelationDO> {

    default PageResult<DeployDeviceRelationDO> selectPage(DeployDeviceRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeployDeviceRelationDO>()
                .betweenIfPresent(DeployDeviceRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeployDeviceRelationDO::getDeployId));
    }

    default List<DeployDeviceRelationDO> selectList(DeployDeviceRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeployDeviceRelationDO>()
                .betweenIfPresent(DeployDeviceRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeployDeviceRelationDO::getDeployId));
    }
    int deleteByPrimaryKey(DeployDeviceRelationDO key);

    IPage<FacelistRespVO> syncDeployPage(@Param("deploy") FaceGroupDeployPage faceGroupDeploy, IPage<FacelistRespVO> page1);
}
