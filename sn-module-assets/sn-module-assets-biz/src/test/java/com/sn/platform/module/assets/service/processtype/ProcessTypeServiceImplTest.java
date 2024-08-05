package com.sn.platform.module.assets.service.processtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.ProcessTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import com.sn.platform.module.assets.dal.mysql.processtype.ProcessTypeMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ProcessTypeServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(ProcessTypeServiceImpl.class)
public class ProcessTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProcessTypeServiceImpl processTypeService;

    @Resource
    private ProcessTypeMapper processTypeMapper;

    @Test
    public void testCreateProcessType_success() {
        // 准备参数
        ProcessTypeCreateReqVO reqVO = randomPojo(ProcessTypeCreateReqVO.class);

        // 调用
        Long processTypeId = processTypeService.createProcessType(reqVO);
        // 断言
        assertNotNull(processTypeId);
        // 校验记录的属性是否正确
        ProcessTypeDO processType = processTypeMapper.selectById(processTypeId);
        assertPojoEquals(reqVO, processType);
    }

    @Test
    public void testUpdateProcessType_success() {
        // mock 数据
        ProcessTypeDO dbProcessType = randomPojo(ProcessTypeDO.class);
        processTypeMapper.insert(dbProcessType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ProcessTypeUpdateReqVO reqVO = randomPojo(ProcessTypeUpdateReqVO.class, o -> {
            o.setId(dbProcessType.getId()); // 设置更新的 ID
        });

        // 调用
        processTypeService.updateProcessType(reqVO);
        // 校验是否更新正确
        ProcessTypeDO processType = processTypeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, processType);
    }

    @Test
    public void testUpdateProcessType_notExists() {
        // 准备参数
        ProcessTypeUpdateReqVO reqVO = randomPojo(ProcessTypeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> processTypeService.updateProcessType(reqVO), PROCESS_TYPE_NOT_EXISTS);
    }

    @Test
    public void testDeleteProcessType_success() {
        // mock 数据
        ProcessTypeDO dbProcessType = randomPojo(ProcessTypeDO.class);
        processTypeMapper.insert(dbProcessType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProcessType.getId();

        // 调用
        processTypeService.deleteProcessType(id);
       // 校验数据不存在了
       assertNull(processTypeMapper.selectById(id));
    }

    @Test
    public void testDeleteProcessType_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> processTypeService.deleteProcessType(id), PROCESS_TYPE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessTypePage() {
       // mock 数据
       ProcessTypeDO dbProcessType = randomPojo(ProcessTypeDO.class, o -> { // 等会查询到
           o.setProcessName(null);
           o.setProcessCode(null);
           o.setCreateTime(null);
       });
       processTypeMapper.insert(dbProcessType);
       // 测试 processName 不匹配
       processTypeMapper.insert(cloneIgnoreId(dbProcessType, o -> o.setProcessName(null)));
       // 测试 description 不匹配
       processTypeMapper.insert(cloneIgnoreId(dbProcessType, o -> o.setProcessCode(null)));
       // 测试 createTime 不匹配
       processTypeMapper.insert(cloneIgnoreId(dbProcessType, o -> o.setCreateTime(null)));
       // 准备参数
       ProcessTypePageReqVO reqVO = new ProcessTypePageReqVO();
       reqVO.setProcessName(null);
       reqVO.setProcessCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ProcessTypeDO> pageResult = processTypeService.getProcessTypePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProcessType, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessTypeList() {
       // mock 数据
       ProcessTypeDO dbProcessType = randomPojo(ProcessTypeDO.class, o -> { // 等会查询到
           o.setProcessName(null);
           o.setProcessCode(null);
           o.setCreateTime(null);
       });
       processTypeMapper.insert(dbProcessType);
       // 测试 processName 不匹配
       processTypeMapper.insert(cloneIgnoreId(dbProcessType, o -> o.setProcessName(null)));
       // 测试 description 不匹配
       processTypeMapper.insert(cloneIgnoreId(dbProcessType, o -> o.setProcessCode(null)));
       // 测试 createTime 不匹配
       processTypeMapper.insert(cloneIgnoreId(dbProcessType, o -> o.setCreateTime(null)));
       // 准备参数
       ProcessTypeExportReqVO reqVO = new ProcessTypeExportReqVO();
       reqVO.setProcessName(null);
       reqVO.setProcessCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<ProcessTypeDO> list = processTypeService.getProcessTypeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProcessType, list.get(0));
    }

}
