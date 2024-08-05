package com.sn.platform.module.security.dal.mysql.personnel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelExportReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelPageReqVO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员信息 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface PersonnelMapper extends BaseMapperX<PersonnelDO> {

    default PageResult<PersonnelDO> selectPage(PersonnelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PersonnelDO>()
                .likeIfPresent(PersonnelDO::getName, reqVO.getName())
                .eqIfPresent(PersonnelDO::getGender, reqVO.getGender())
                .orderByDesc(PersonnelDO::getId));
    }

    default List<PersonnelDO> selectList(PersonnelExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PersonnelDO>()
                .likeIfPresent(PersonnelDO::getThirdPartyName, reqVO.getThirdPartyName())
                .eqIfPresent(PersonnelDO::getThirdPartyUniqueId, reqVO.getThirdPartyUniqueId())
                .likeIfPresent(PersonnelDO::getName, reqVO.getName())
                .eqIfPresent(PersonnelDO::getGender, reqVO.getGender())
                .eqIfPresent(PersonnelDO::getType, reqVO.getType())
                .eqIfPresent(PersonnelDO::getJobNumber, reqVO.getJobNumber())
                .eqIfPresent(PersonnelDO::getPhone, reqVO.getPhone())
                .eqIfPresent(PersonnelDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(PersonnelDO::getCertificateNumber, reqVO.getCertificateNumber())
                .eqIfPresent(PersonnelDO::getEmail, reqVO.getEmail())
                .eqIfPresent(PersonnelDO::getDepartment, reqVO.getDepartment())
                .eqIfPresent(PersonnelDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PersonnelDO::getPictureUrl, reqVO.getPictureUrl())
                .betweenIfPresent(PersonnelDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(PersonnelDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(PersonnelDO::getTagNumber, reqVO.getTagNumber())
                .eqIfPresent(PersonnelDO::getIndexCode, reqVO.getIndexCode())
                .orderByDesc(PersonnelDO::getId));
    }

    IPage<PersonnelDO> findListPage(@Param("personnel") PersonnelPageReqVO personnel, IPage<PersonnelDO> page1);
}
