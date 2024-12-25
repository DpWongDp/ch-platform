package com.sn.platform.module.building.dal.mysql.labelconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigPageReqVO;
import com.sn.platform.module.building.dal.dataobject.labelconfig.LabelConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产标签管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface LabelConfigMapper extends BaseMapperX<LabelConfigDO> {

    default PageResult<LabelConfigDO> selectPage(LabelConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LabelConfigDO>()
                .likeIfPresent(LabelConfigDO::getLabelName, reqVO.getLabelName())
                .eqIfPresent(LabelConfigDO::getLabelType, reqVO.getLabelType())
                .eqIfPresent(LabelConfigDO::getLabelFields, reqVO.getLabelFields())
                .eqIfPresent(LabelConfigDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(LabelConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LabelConfigDO::getId));
    }

}