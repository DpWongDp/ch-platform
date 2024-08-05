package com.sn.platform.module.energy.service.analysisprocess;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.dal.dataobject.analysisprocess.AnalysisProcessDO;
import com.sn.platform.module.energy.dal.mysql.analysisprocess.AnalysisProcessMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.text.ParseException;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.ANALYSIS_PROCESS_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AnalysisProcessServiceImpl} 的单元测试类
 *
 * @author ZHH
 */
@Import(AnalysisProcessServiceImpl.class)
public class AnalysisProcessServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AnalysisProcessServiceImpl analysisProcessService;

    @Resource
    private AnalysisProcessMapper analysisProcessMapper;

    @Test
    public void testCreateAnalysisProcess_success() {
        // 准备参数
        AnalysisProcessCreateReqVO reqVO = randomPojo(AnalysisProcessCreateReqVO.class);

        // 调用
        Long analysisProcessId = analysisProcessService.createAnalysisProcess(reqVO);
        // 断言
        assertNotNull(analysisProcessId);
        // 校验记录的属性是否正确
        AnalysisProcessDO analysisProcess = analysisProcessMapper.selectById(analysisProcessId);
        assertPojoEquals(reqVO, analysisProcess);
    }

    @Test
    public void testUpdateAnalysisProcess_success() {
        // mock 数据
        AnalysisProcessDO dbAnalysisProcess = randomPojo(AnalysisProcessDO.class);
        analysisProcessMapper.insert(dbAnalysisProcess);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AnalysisProcessUpdateReqVO reqVO = randomPojo(AnalysisProcessUpdateReqVO.class, o -> {
            o.setId(dbAnalysisProcess.getId()); // 设置更新的 ID
        });

        // 调用
        analysisProcessService.updateAnalysisProcess(reqVO);
        // 校验是否更新正确
        AnalysisProcessDO analysisProcess = analysisProcessMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, analysisProcess);
    }

    @Test
    public void testUpdateAnalysisProcess_notExists() {
        // 准备参数
        AnalysisProcessUpdateReqVO reqVO = randomPojo(AnalysisProcessUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> analysisProcessService.updateAnalysisProcess(reqVO), ANALYSIS_PROCESS_NOT_EXISTS);
    }

    @Test
    public void testDeleteAnalysisProcess_success() {
        // mock 数据
        AnalysisProcessDO dbAnalysisProcess = randomPojo(AnalysisProcessDO.class);
        analysisProcessMapper.insert(dbAnalysisProcess);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbAnalysisProcess.getId();

        // 调用
        analysisProcessService.deleteAnalysisProcess(id);
       // 校验数据不存在了
       assertNull(analysisProcessMapper.selectById(id));
    }

    @Test
    public void testDeleteAnalysisProcess_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> analysisProcessService.deleteAnalysisProcess(id), ANALYSIS_PROCESS_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAnalysisProcessPage() throws ParseException {
       // mock 数据
       AnalysisProcessDO dbAnalysisProcess = randomPojo(AnalysisProcessDO.class, o -> { // 等会查询到
           o.setMeasureTime(null);
           o.setQuantityType(null);
           o.setProcessType(null);
           o.setActualProduct(null);
           o.setUnitCarbon(null);
           o.setUnitElect(null);
           o.setUnitWater(null);
           o.setUnitGas(null);
           o.setTotalFee(null);
           o.setTotalElectFee(null);
           o.setTotalWaterFee(null);
           o.setTotalGasFee(null);
           o.setUnitElectFee(null);
           o.setUnitWaterFee(null);
           o.setUnitGasFee(null);
           o.setTotalCarbon(null);
           o.setTotalGas(null);
           o.setTotalWater(null);
           o.setTotalElect(null);
           o.setProjectName(null);
       });
       analysisProcessMapper.insert(dbAnalysisProcess);
       // 测试 measureTime 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setMeasureTime(null)));
       // 测试 quantityType 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setQuantityType(null)));
       // 测试 processType 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setProcessType(null)));
       // 测试 actualProduct 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setActualProduct(null)));
       // 测试 unitCarbon 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitCarbon(null)));
       // 测试 unitElect 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitElect(null)));
       // 测试 unitWater 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitWater(null)));
       // 测试 unitGas 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitGas(null)));
       // 测试 totalFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalFee(null)));
       // 测试 totalElectFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalElectFee(null)));
       // 测试 totalWaterFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalWaterFee(null)));
       // 测试 totalGasFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalGasFee(null)));
       // 测试 unitElectFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitElectFee(null)));
       // 测试 unitWaterFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitWaterFee(null)));
       // 测试 unitGasFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitGasFee(null)));
       // 测试 totalCarbon 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalCarbon(null)));
       // 测试 totalGas 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalGas(null)));
       // 测试 totalWater 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalWater(null)));
       // 测试 totalElect 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalElect(null)));
       // 测试 projectName 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setProjectName(null)));
       // 准备参数
       AnalysisProcessPageReqVO reqVO = new AnalysisProcessPageReqVO();
//       reqVO.setMeasureTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setQuantityType(null);
       reqVO.setProcessType(null);
       reqVO.setActualProduct(null);
       reqVO.setUnitCarbon(null);
       reqVO.setUnitElect(null);
       reqVO.setUnitWater(null);
       reqVO.setUnitGas(null);
       reqVO.setTotalFee(null);
       reqVO.setTotalElectFee(null);
       reqVO.setTotalWaterFee(null);
       reqVO.setTotalGasFee(null);
       reqVO.setUnitElectFee(null);
       reqVO.setUnitWaterFee(null);
       reqVO.setUnitGasFee(null);
       reqVO.setTotalCarbon(null);
       reqVO.setTotalGas(null);
       reqVO.setTotalWater(null);
       reqVO.setTotalElect(null);
       reqVO.setProjectName(null);

       // 调用
       PageResult<AnalysisProcessGroupPageVO> pageResult = analysisProcessService.getAnalysisProcessPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAnalysisProcess, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAnalysisProcessList() throws ParseException {
       // mock 数据
       AnalysisProcessDO dbAnalysisProcess = randomPojo(AnalysisProcessDO.class, o -> { // 等会查询到
           o.setMeasureTime(null);
           o.setQuantityType(null);
           o.setProcessType(null);
           o.setActualProduct(null);
           o.setUnitCarbon(null);
           o.setUnitElect(null);
           o.setUnitWater(null);
           o.setUnitGas(null);
           o.setTotalFee(null);
           o.setTotalElectFee(null);
           o.setTotalWaterFee(null);
           o.setTotalGasFee(null);
           o.setUnitElectFee(null);
           o.setUnitWaterFee(null);
           o.setUnitGasFee(null);
           o.setTotalCarbon(null);
           o.setTotalGas(null);
           o.setTotalWater(null);
           o.setTotalElect(null);
           o.setProjectName(null);
       });
       analysisProcessMapper.insert(dbAnalysisProcess);
       // 测试 measureTime 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setMeasureTime(null)));
       // 测试 quantityType 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setQuantityType(null)));
       // 测试 processType 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setProcessType(null)));
       // 测试 actualProduct 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setActualProduct(null)));
       // 测试 unitCarbon 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitCarbon(null)));
       // 测试 unitElect 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitElect(null)));
       // 测试 unitWater 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitWater(null)));
       // 测试 unitGas 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitGas(null)));
       // 测试 totalFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalFee(null)));
       // 测试 totalElectFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalElectFee(null)));
       // 测试 totalWaterFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalWaterFee(null)));
       // 测试 totalGasFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalGasFee(null)));
       // 测试 unitElectFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitElectFee(null)));
       // 测试 unitWaterFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitWaterFee(null)));
       // 测试 unitGasFee 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setUnitGasFee(null)));
       // 测试 totalCarbon 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalCarbon(null)));
       // 测试 totalGas 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalGas(null)));
       // 测试 totalWater 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalWater(null)));
       // 测试 totalElect 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setTotalElect(null)));
       // 测试 projectName 不匹配
       analysisProcessMapper.insert(cloneIgnoreId(dbAnalysisProcess, o -> o.setProjectName(null)));
       // 准备参数
       AnalysisProcessExportReqVO reqVO = new AnalysisProcessExportReqVO();
       reqVO.setMeasureTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setQuantityType(null);
       reqVO.setProcessType(null);
       reqVO.setActualProduct(null);
       reqVO.setUnitCarbon(null);
       reqVO.setUnitElect(null);
       reqVO.setUnitWater(null);
       reqVO.setUnitGas(null);
       reqVO.setTotalFee(null);
       reqVO.setTotalElectFee(null);
       reqVO.setTotalWaterFee(null);
       reqVO.setTotalGasFee(null);
       reqVO.setUnitElectFee(null);
       reqVO.setUnitWaterFee(null);
       reqVO.setUnitGasFee(null);
       reqVO.setTotalCarbon(null);
       reqVO.setTotalGas(null);
       reqVO.setTotalWater(null);
       reqVO.setTotalElect(null);
       reqVO.setProjectName(null);

       // 调用
       List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAnalysisProcessList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbAnalysisProcess, list.get(0));
    }

}
