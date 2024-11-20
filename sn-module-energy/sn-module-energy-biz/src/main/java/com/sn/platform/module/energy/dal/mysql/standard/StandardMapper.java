package com.sn.platform.module.energy.dal.mysql.standard;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardExportReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 基准值配置 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface StandardMapper extends BaseMapperX<StandardDO> {

    default PageResult<StandardDO> selectPage(StandardPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StandardDO>()
                .likeIfPresent(StandardDO::getStandardName, reqVO.getStandardName())
//                .eqIfPresent(StandardDO::getStandardValue, reqVO.getStandardValue())
//                .eqIfPresent(StandardDO::getUnit, reqVO.getUnit())
//                .eqIfPresent(StandardDO::getStatus, reqVO.getStatus())
//                .eqIfPresent(StandardDO::getRemarks, reqVO.getRemarks())
//                .betweenIfPresent(StandardDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StandardDO::getId));
    }

    default List<StandardDO> selectList(StandardExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<StandardDO>()
                .likeIfPresent(StandardDO::getStandardName, reqVO.getStandardName())
                .eqIfPresent(StandardDO::getStandardValue, reqVO.getStandardValue())
                .eqIfPresent(StandardDO::getUnit, reqVO.getUnit())
                .eqIfPresent(StandardDO::getStatus, reqVO.getStatus())
                .eqIfPresent(StandardDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(StandardDO::getStandardType, reqVO.getStandardType())
                .betweenIfPresent(StandardDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StandardDO::getId));
    }

}
