package com.sn.platform.module.building.dal.mysql.scrapbill;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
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
        lqw.eq(StrUtil.isNotBlank(reqVO.getUseNumber()),ScrapBillDO::getUseNumber,reqVO.getUseNumber());
        lqw.eq(ObjectUtil.isNotNull(reqVO.getNumbers()), ScrapBillDO::getNumbers, reqVO.getNumbers());
        lqw.eq(ObjectUtil.isNotNull(reqVO.getCreator()), ScrapBillDO::getCreator, reqVO.getCreator());
        lqw.eq(ObjectUtil.isNotNull(reqVO.getType()), ScrapBillDO::getType, reqVO.getType());
        lqw.eq(ObjectUtil.isNotNull(reqVO.getStatus()), ScrapBillDO::getStatus, reqVO.getStatus());
        lqw.in(CollUtil.isNotEmpty(reqVO.getTypeList()), ScrapBillDO::getType, reqVO.getTypeList());
        if (ArrayUtil.isNotEmpty(reqVO.getCreateTime())) {
            lqw.between(ScrapBillDO::getCreateTime,reqVO.getCreateTime()[0],reqVO.getCreateTime()[1]);
        }
        lqw.orderByDesc(ScrapBillDO::getId);
        return selectList(lqw);
    }
}