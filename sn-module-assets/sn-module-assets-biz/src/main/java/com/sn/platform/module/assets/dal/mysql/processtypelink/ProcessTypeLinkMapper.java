package com.sn.platform.module.assets.dal.mysql.processtypelink;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkExportReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkPageReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产工艺映射 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface ProcessTypeLinkMapper extends BaseMapperX<ProcessTypeLinkDO> {

    default PageResult<ProcessTypeLinkDO> selectPage(ProcessTypeLinkPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessTypeLinkDO>()
                .eqIfPresent(ProcessTypeLinkDO::getProcessTypeId, reqVO.getProcessTypeId())
                .eqIfPresent(ProcessTypeLinkDO::getProcessTypeDeId, reqVO.getProcessTypeDeId())
                .eqIfPresent(ProcessTypeLinkDO::getDescription, reqVO.getDescription())
                .eqIfPresent(ProcessTypeLinkDO::getDeleted, 0)
                .betweenIfPresent(ProcessTypeLinkDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessTypeLinkDO::getId));
    }

    default List<ProcessTypeLinkDO> selectList(ProcessTypeLinkExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProcessTypeLinkDO>()
                .eqIfPresent(ProcessTypeLinkDO::getProcessTypeId, reqVO.getProcessTypeId())
                .eqIfPresent(ProcessTypeLinkDO::getProcessTypeDeId, reqVO.getProcessTypeDeId())
                .eqIfPresent(ProcessTypeLinkDO::getDescription, reqVO.getDescription())
                .eqIfPresent(ProcessTypeLinkDO::getDeleted, 0)
                .betweenIfPresent(ProcessTypeLinkDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessTypeLinkDO::getId));
    }

}
