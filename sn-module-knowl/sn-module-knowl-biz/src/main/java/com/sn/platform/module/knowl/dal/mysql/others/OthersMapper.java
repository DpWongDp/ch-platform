package com.sn.platform.module.knowl.dal.mysql.others;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersExportReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.others.OthersDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全知识其他库 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface OthersMapper extends BaseMapperX<OthersDO> {

    default PageResult<OthersDO> selectPage(OthersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OthersDO>()
                .eqIfPresent(OthersDO::getAttachCode, reqVO.getAttachCode())
                .likeIfPresent(OthersDO::getAttachName, reqVO.getAttachName())
                .eqIfPresent(OthersDO::getState, reqVO.getState())
                .eqIfPresent(OthersDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(OthersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OthersDO::getId));
    }

    default List<OthersDO> selectList(OthersExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OthersDO>()
                .eqIfPresent(OthersDO::getAttachCode, reqVO.getAttachCode())
                .likeIfPresent(OthersDO::getAttachName, reqVO.getAttachName())
                .eqIfPresent(OthersDO::getState, reqVO.getState())
                .eqIfPresent(OthersDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(OthersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OthersDO::getId));
    }

}
