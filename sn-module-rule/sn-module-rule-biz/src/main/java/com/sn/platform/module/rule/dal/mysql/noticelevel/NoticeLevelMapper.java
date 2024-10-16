package com.sn.platform.module.rule.dal.mysql.noticelevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelPageReqVO;
import com.sn.platform.module.rule.dal.dataobject.noticelevel.NoticeLevelDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 告警级别 Mapper
 *
 * @author laona
 */
@Mapper
public interface NoticeLevelMapper extends BaseMapperX<NoticeLevelDO> {
    
    default PageResult<NoticeLevelDO> selectPage(NoticeLevelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<NoticeLevelDO>()
                .eqIfPresent(NoticeLevelDO::getOrdinal, reqVO.getOrdinal())
                .likeIfPresent(NoticeLevelDO::getName, reqVO.getName())
                .eqIfPresent(NoticeLevelDO::getPublishType, reqVO.getPublishType())
                .eqIfPresent(NoticeLevelDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(NoticeLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(NoticeLevelDO::getId));
    }
    
    default List<NoticeLevelDO> selectList(NoticeLevelPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<NoticeLevelDO>()
                .eqIfPresent(NoticeLevelDO::getOrdinal, reqVO.getOrdinal())
                .likeIfPresent(NoticeLevelDO::getName, reqVO.getName())
                .eqIfPresent(NoticeLevelDO::getPublishType, reqVO.getPublishType())
                .eqIfPresent(NoticeLevelDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(NoticeLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(NoticeLevelDO::getId));
    }
}