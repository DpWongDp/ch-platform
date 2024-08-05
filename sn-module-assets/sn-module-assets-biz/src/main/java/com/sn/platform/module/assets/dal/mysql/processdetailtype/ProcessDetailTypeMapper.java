package com.sn.platform.module.assets.dal.mysql.processdetailtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产工艺详细工艺 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface ProcessDetailTypeMapper extends BaseMapperX<ProcessDetailTypeDO> {

    default PageResult<ProcessDetailTypeDO> selectPage(ProcessDetailTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessDetailTypeDO>()
                .likeIfPresent(ProcessDetailTypeDO::getProcessDeName, reqVO.getProcessDeName())
                .eqIfPresent(ProcessDetailTypeDO::getProcessDeCode, reqVO.getProcessDeCode())
                .betweenIfPresent(ProcessDetailTypeDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProcessDetailTypeDO::getDeleted, 0)
                .orderByDesc(ProcessDetailTypeDO::getId));
    }

    default List<ProcessDetailTypeDO> selectList(ProcessDetailTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProcessDetailTypeDO>()
                .likeIfPresent(ProcessDetailTypeDO::getProcessDeName, reqVO.getProcessDeName())
                .eqIfPresent(ProcessDetailTypeDO::getProcessDeCode, reqVO.getProcessDeCode())
                .betweenIfPresent(ProcessDetailTypeDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProcessDetailTypeDO::getDeleted, 0)
                .orderByDesc(ProcessDetailTypeDO::getId));
    }

}
