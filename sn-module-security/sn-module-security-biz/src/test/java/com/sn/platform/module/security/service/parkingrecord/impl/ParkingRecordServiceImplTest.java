package com.sn.platform.module.security.service.parkingrecord.impl;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordStandardPageReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordStandardPageRespVO;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
@SpringBootTest
class ParkingRecordServiceImplTest {
    @Autowired
    private ParkingRecordService parkingRecordService;

    @Test
    void test_getParkingRecordStandardPage_inTime() {
        Long tenantId = 1862435255707201537L;
        TenantContextHolder.setTenantId(tenantId);
        ParkingRecordStandardPageReqVO pageReqVO = new ParkingRecordStandardPageReqVO();
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(20);
        pageReqVO.setInTime(new LocalDateTime[]{
                LocalDateTime.of(2024, 12, 17, 0, 0, 0),
                LocalDateTime.of(2024, 12, 17, 23, 59, 59)
        });
        PageResult<ParkingRecordStandardPageRespVO> pageResult = parkingRecordService.getParkingRecordStandardPage(pageReqVO);
        assertNotNull(pageResult);
        assertEquals(40, (long) pageResult.getTotal());
    }


    @Test
    void test_getParkingRecordStandardPage_outTime() {
        Long tenantId = 1862435255707201537L;
        TenantContextHolder.setTenantId(tenantId);
        ParkingRecordStandardPageReqVO pageReqVO = new ParkingRecordStandardPageReqVO();
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(20);
        pageReqVO.setOutTime(new LocalDateTime[]{
                LocalDateTime.of(2024, 12, 17, 0, 0, 0),
                LocalDateTime.of(2024, 12, 17, 23, 59, 59)
        });
        PageResult<ParkingRecordStandardPageRespVO> pageResult = parkingRecordService.getParkingRecordStandardPage(pageReqVO);
        assertNotNull(pageResult);
        assertEquals(2, (long) pageResult.getTotal());
    }
}