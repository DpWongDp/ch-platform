package com.sn.platform.module.security.dal.mysql.facegroup;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupExportReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupPageReqVO;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人脸组管理 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface FaceGroupMapper extends BaseMapperX<FaceGroupDO> {

    default PageResult<FaceGroupDO> selectPage(FaceGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FaceGroupDO>()
                .likeIfPresent(FaceGroupDO::getName, reqVO.getName())
                .likeIfPresent(FaceGroupDO::getDescription, reqVO.getDescription())
                .eqIfPresent(FaceGroupDO::getIndexCode, reqVO.getIndexCode())
                .betweenIfPresent(FaceGroupDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(FaceGroupDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(FaceGroupDO::getId));
    }

    default List<FaceGroupDO> selectList(FaceGroupExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<FaceGroupDO>()
                .likeIfPresent(FaceGroupDO::getName, reqVO.getName())
                .likeIfPresent(FaceGroupDO::getDescription, reqVO.getDescription())
                .eqIfPresent(FaceGroupDO::getIndexCode, reqVO.getIndexCode())
                .betweenIfPresent(FaceGroupDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(FaceGroupDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(FaceGroupDO::getId));
    }
    int deleteByPrimaryKey(String id);

    int insert(FaceGroupDO record);

    int insertSelective(FaceGroupDO record);

    FaceGroupDO selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(FaceGroupDO record);

    int updateByPrimaryKey(FaceGroupDO record);

    IPage<FaceGroupDO> findListPage(@Param("faceGroup")FaceGroupDO faceGroup, IPage<FaceGroupDO> page1);
}
