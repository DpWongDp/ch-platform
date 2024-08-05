package com.sn.platform.module.assets.dal.mysql.processtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产工艺类型宏观 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface ProcessTypeMapper extends BaseMapperX<ProcessTypeDO> {

    default PageResult<ProcessTypeDO> selectPage(ProcessTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessTypeDO>()
                .likeIfPresent(ProcessTypeDO::getProcessName, reqVO.getProcessName())
                .eqIfPresent(ProcessTypeDO::getProcessCode, reqVO.getProcessCode())
                .eqIfPresent(ProcessTypeDO::getDeleted, 0)
                .betweenIfPresent(ProcessTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessTypeDO::getId));
    }

    default List<ProcessTypeDO> selectList(ProcessTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProcessTypeDO>()
                .likeIfPresent(ProcessTypeDO::getProcessName, reqVO.getProcessName())
                .eqIfPresent(ProcessTypeDO::getProcessCode, reqVO.getProcessCode())
                .eqIfPresent(ProcessTypeDO::getDeleted, 0)
                .betweenIfPresent(ProcessTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessTypeDO::getId));
    }

}
