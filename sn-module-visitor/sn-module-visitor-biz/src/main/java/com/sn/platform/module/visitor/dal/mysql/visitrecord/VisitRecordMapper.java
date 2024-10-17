package com.sn.platform.module.visitor.dal.mysql.visitrecord;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordPageReqVO;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordRespVO;
import com.sn.platform.module.visitor.dal.dataobject.visitrecord.VisitRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 访客到访记录 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface VisitRecordMapper extends BaseMapperX<VisitRecordDO> {

    /**
     * 分页查询访客记录
     * @param page 分页
     * @param reqVO 请求入参
     * @return 分页结果
     */
    IPage<VisitRecordRespVO> findByPage(Page<VisitRecordRespVO> page, @Param("vo") VisitRecordPageReqVO reqVO);

    default PageResult<VisitRecordDO> selectPage(VisitRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VisitRecordDO>()
                .eqIfPresent(VisitRecordDO::getPassAddress, reqVO.getPassAddress())
                .betweenIfPresent(VisitRecordDO::getPassTime, reqVO.getPassTime())
                .orderByDesc(VisitRecordDO::getId));
    }

    default List<VisitRecordDO> selectAllList(VisitRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<VisitRecordDO>()
                .eqIfPresent(VisitRecordDO::getPassAddress, reqVO.getPassAddress())
                .betweenIfPresent(VisitRecordDO::getPassTime, reqVO.getPassTime())
            .orderByDesc(VisitRecordDO::getId));
    }

}