package com.sn.platform.module.building.controller.admin.depreciationrecord;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordRespVO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.service.depreciationrecord.DepreciationRecordService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.LinkedList;
import java.util.List;

@Slf4j
@SpringBootTest
class DepreciationRecordControllerTest {

    @Autowired
    private DepreciationRecordService depreciationRecordService;

    @Test
    void createDepreciationRecord() {
    }

    @Test
    void getDepreciationRecordPage() {

        TenantContextHolder.setTenantId(1873561897519247362L);

        DepreciationRecordPageReqVO pageReqVO = new DepreciationRecordPageReqVO();
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(10);

        PageResult<DepreciationRecordDO> pageResult = depreciationRecordService.getDepreciationRecordPage(pageReqVO);
        PageResult<DepreciationRecordRespVO> result = new PageResult<>(pageResult.getTotal());
        List<DepreciationRecordRespVO> recordRespVOList = BeanUtils.toBean(pageResult.getList(), DepreciationRecordRespVO.class);
        if (CollectionUtil.isNotEmpty(recordRespVOList)) {
            List<DepreciationRecordRespVO> datas = new LinkedList<>();
            for (DepreciationRecordRespVO recordRespVO : recordRespVOList) {
                recordRespVO.setAccountList(depreciationRecordService.getAccountList(recordRespVO.getAccounts()));
                datas.add(recordRespVO);
            }
            result.setList(datas);
        }

        log.info("result:{}", JSONUtil.toJsonStr(result));
    }
}