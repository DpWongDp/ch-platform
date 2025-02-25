package com.sn.platform.module.building.dal.mysql.scrapbill;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillPageReqVO;
import com.sn.platform.module.building.dal.dataobject.scrapbill.ScrapBillDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产报废报丢转移管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface ScrapBillMapper extends BaseMapperX<ScrapBillDO> {

    default PageResult<ScrapBillDO> selectPage(ScrapBillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ScrapBillDO>()
                .eqIfPresent(ScrapBillDO::getUseNumber, reqVO.getUseNumber())
                .eqIfPresent(ScrapBillDO::getScrapType, reqVO.getScrapType())
                .eqIfPresent(ScrapBillDO::getNumbers, reqVO.getNumbers())
                .eqIfPresent(ScrapBillDO::getType, reqVO.getType())
                .inIfPresent(ScrapBillDO::getType, reqVO.getTypeList())
                .eqIfPresent(ScrapBillDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(ScrapBillDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ScrapBillDO::getInstanceId, reqVO.getInstanceId())
                .eqIfPresent(ScrapBillDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(ScrapBillDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ScrapBillDO::getId));
    }

    default List<ScrapBillDO> selectListByReqVO(ScrapBillPageReqVO reqVO) {
        LambdaQueryWrapper<ScrapBillDO> lqw = Wrappers.lambdaQuery();
        if (reqVO.getNumbers() != null) {
            lqw.eq(true, ScrapBillDO::getNumbers, reqVO.getNumbers());
        }
        if (reqVO.getCreator() != null) {
            lqw.eq(true, ScrapBillDO::getCreator, reqVO.getCreator());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCreateTime()) && reqVO.getCreateTime().length > 0) {
            lqw.ge(true, ScrapBillDO::getCreateTime, reqVO.getCreateTime()[0]);
            lqw.lt(true, ScrapBillDO::getCreateTime, reqVO.getCreateTime()[1]);
        }
        if (reqVO.getScrapType() != null) {
            lqw.eq(true, ScrapBillDO::getScrapType, reqVO.getScrapType());
        }
        if (reqVO.getTypeList() != null) {
            lqw.in(true, ScrapBillDO::getType, reqVO.getTypeList());
        }
        lqw.orderByDesc(ScrapBillDO::getId);
        return selectList(lqw);
    }
}