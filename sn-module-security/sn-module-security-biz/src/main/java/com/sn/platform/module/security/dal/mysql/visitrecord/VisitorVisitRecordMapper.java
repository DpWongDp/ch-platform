package com.sn.platform.module.security.dal.mysql.visitrecord;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordRespVO;
import com.sn.platform.module.security.dal.dataobject.visitrecord.VisitorVisitRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 访客到访记录 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface VisitorVisitRecordMapper extends BaseMapperX<VisitorVisitRecordDO> {

    /**
     * 分页查询访客记录
     * @param page 分页
     * @param reqVO 请求入参
     * @return 分页结果
     */
    IPage<VisitorVisitRecordRespVO> findByPage(Page<VisitorVisitRecordRespVO> page, @Param("vo") VisitorVisitRecordPageReqVO reqVO);

    default PageResult<VisitorVisitRecordDO> selectPage(VisitorVisitRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VisitorVisitRecordDO>()
                .eqIfPresent(VisitorVisitRecordDO::getPassAddress, reqVO.getPassAddress())
                .betweenIfPresent(VisitorVisitRecordDO::getPassTime, reqVO.getPassTime())
                .orderByDesc(VisitorVisitRecordDO::getId));
    }

    default List<VisitorVisitRecordDO> selectAllList(VisitorVisitRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<VisitorVisitRecordDO>()
                .eqIfPresent(VisitorVisitRecordDO::getPassAddress, reqVO.getPassAddress())
                .betweenIfPresent(VisitorVisitRecordDO::getPassTime, reqVO.getPassTime())
            .orderByDesc(VisitorVisitRecordDO::getId));
    }

}