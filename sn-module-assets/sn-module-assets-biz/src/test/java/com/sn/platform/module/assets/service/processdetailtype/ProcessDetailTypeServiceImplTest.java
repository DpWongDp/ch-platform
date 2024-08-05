package com.sn.platform.module.assets.service.processdetailtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import com.sn.platform.module.assets.dal.mysql.processdetailtype.ProcessDetailTypeMapper;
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
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_DETAIL_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ProcessDetailTypeServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(ProcessDetailTypeServiceImpl.class)
public class ProcessDetailTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProcessDetailTypeServiceImpl processDetailTypeService;

    @Resource
    private ProcessDetailTypeMapper processDetailTypeMapper;

    @Test
    public void testCreateProcessDetailType_success() {
        // 准备参数
        ProcessDetailTypeCreateReqVO reqVO = randomPojo(ProcessDetailTypeCreateReqVO.class);

        // 调用
        Long processDetailTypeId = processDetailTypeService.createProcessDetailType(reqVO);
        // 断言
        assertNotNull(processDetailTypeId);
        // 校验记录的属性是否正确
        ProcessDetailTypeDO processDetailType = processDetailTypeMapper.selectById(processDetailTypeId);
        assertPojoEquals(reqVO, processDetailType);
    }

    @Test
    public void testUpdateProcessDetailType_success() {
        // mock 数据
        ProcessDetailTypeDO dbProcessDetailType = randomPojo(ProcessDetailTypeDO.class);
        processDetailTypeMapper.insert(dbProcessDetailType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ProcessDetailTypeUpdateReqVO reqVO = randomPojo(ProcessDetailTypeUpdateReqVO.class, o -> {
            o.setId(dbProcessDetailType.getId()); // 设置更新的 ID
        });

        // 调用
        processDetailTypeService.updateProcessDetailType(reqVO);
        // 校验是否更新正确
        ProcessDetailTypeDO processDetailType = processDetailTypeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, processDetailType);
    }

    @Test
    public void testUpdateProcessDetailType_notExists() {
        // 准备参数
        ProcessDetailTypeUpdateReqVO reqVO = randomPojo(ProcessDetailTypeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> processDetailTypeService.updateProcessDetailType(reqVO), PROCESS_DETAIL_TYPE_NOT_EXISTS);
    }

    @Test
    public void testDeleteProcessDetailType_success() {
        // mock 数据
        ProcessDetailTypeDO dbProcessDetailType = randomPojo(ProcessDetailTypeDO.class);
        processDetailTypeMapper.insert(dbProcessDetailType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProcessDetailType.getId();

        // 调用
        processDetailTypeService.deleteProcessDetailType(id);
       // 校验数据不存在了
       assertNull(processDetailTypeMapper.selectById(id));
    }

    @Test
    public void testDeleteProcessDetailType_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> processDetailTypeService.deleteProcessDetailType(id), PROCESS_DETAIL_TYPE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessDetailTypePage() {
       // mock 数据
       ProcessDetailTypeDO dbProcessDetailType = randomPojo(ProcessDetailTypeDO.class, o -> { // 等会查询到
           o.setProcessDeName(null);
           o.setProcessDeCode(null);
           o.setCreateTime(null);
       });
       processDetailTypeMapper.insert(dbProcessDetailType);
       // 测试 processDeName 不匹配
       processDetailTypeMapper.insert(cloneIgnoreId(dbProcessDetailType, o -> o.setProcessDeName(null)));
       // 测试 description 不匹配
       processDetailTypeMapper.insert(cloneIgnoreId(dbProcessDetailType, o -> o.setProcessDeCode(null)));
       // 测试 createTime 不匹配
       processDetailTypeMapper.insert(cloneIgnoreId(dbProcessDetailType, o -> o.setCreateTime(null)));
       // 准备参数
       ProcessDetailTypePageReqVO reqVO = new ProcessDetailTypePageReqVO();
       reqVO.setProcessDeName(null);
       reqVO.setProcessDeCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ProcessDetailTypeDO> pageResult = processDetailTypeService.getProcessDetailTypePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProcessDetailType, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessDetailTypeList() {
       // mock 数据
       ProcessDetailTypeDO dbProcessDetailType = randomPojo(ProcessDetailTypeDO.class, o -> { // 等会查询到
           o.setProcessDeName(null);
           o.setProcessDeCode(null);
           o.setCreateTime(null);
       });
       processDetailTypeMapper.insert(dbProcessDetailType);
       // 测试 processDeName 不匹配
       processDetailTypeMapper.insert(cloneIgnoreId(dbProcessDetailType, o -> o.setProcessDeName(null)));
       // 测试 description 不匹配
       processDetailTypeMapper.insert(cloneIgnoreId(dbProcessDetailType, o -> o.setProcessDeCode(null)));
       // 测试 createTime 不匹配
       processDetailTypeMapper.insert(cloneIgnoreId(dbProcessDetailType, o -> o.setCreateTime(null)));
       // 准备参数
       ProcessDetailTypeExportReqVO reqVO = new ProcessDetailTypeExportReqVO();
       reqVO.setProcessDeName(null);
       reqVO.setProcessDeCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<ProcessDetailTypeDO> list = processDetailTypeService.getProcessDetailTypeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProcessDetailType, list.get(0));
    }

}
