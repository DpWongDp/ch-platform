package com.sn.platform.module.security.dal.mysql.personnelgrouprelation;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationPageReqVO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员与人脸组关系 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface PersonnelGroupRelationMapper extends BaseMapperX<PersonnelGroupRelationDO> {

    default PageResult<PersonnelGroupRelationDO> selectPage(PersonnelGroupRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PersonnelGroupRelationDO>()
                .betweenIfPresent(PersonnelGroupRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PersonnelGroupRelationDO::getGroupId));
    }

    default List<PersonnelGroupRelationDO> selectList(PersonnelGroupRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PersonnelGroupRelationDO>()
                .betweenIfPresent(PersonnelGroupRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PersonnelGroupRelationDO::getGroupId));
    }

    List<PersonnelDO> findAllPersonInGroup(String groupId);

    IPage<PersonnelDO> findAllPersonInGroupPage(@Param("groupId")String groupId, IPage<PersonnelDO> page);

    int insert(PersonnelGroupRelationDO record);


    /**
     * 通过组id和人员id删除
     * @param personnelId 人员id
     * @param faceGroupId 人脸组id
     */
    void deleteById(@Param(value = "personnelId") String personnelId,
                    @Param(value = "groupId") String faceGroupId);
}
