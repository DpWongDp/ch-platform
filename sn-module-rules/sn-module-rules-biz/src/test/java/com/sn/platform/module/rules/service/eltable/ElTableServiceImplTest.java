package com.sn.platform.module.rules.service.eltable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTablePageReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import com.sn.platform.module.rules.dal.mysql.eltable.ElTableMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.UUID;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.EL_TABLE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ElTableServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(ElTableServiceImpl.class)
public class ElTableServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ElTableServiceImpl elTableService;

    @Resource
    private ElTableMapper elTableMapper;

    @Test
    public void testCreateElTable_success() {
        // 准备参数
        ElTableCreateReqVO reqVO = randomPojo(ElTableCreateReqVO.class);

        // 调用
        String elTableId = elTableService.createElTable(reqVO);
        // 断言
        assertNotNull(elTableId);
        // 校验记录的属性是否正确
        ElTableDO elTable = elTableMapper.selectById(elTableId);
        assertPojoEquals(reqVO, elTable);
    }

    @Test
    public void testUpdateElTable_success() {
        // mock 数据
        ElTableDO dbElTable = randomPojo(ElTableDO.class);
        elTableMapper.insert(dbElTable);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ElTableUpdateReqVO reqVO = randomPojo(ElTableUpdateReqVO.class, o -> {
            o.setId(dbElTable.getId()); // 设置更新的 ID
        });

        // 调用
        elTableService.updateElTable(reqVO);
        // 校验是否更新正确
        ElTableDO elTable = elTableMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, elTable);
    }

    @Test
    public void testUpdateElTable_notExists() {
        // 准备参数
        ElTableUpdateReqVO reqVO = randomPojo(ElTableUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> elTableService.updateElTable(reqVO), EL_TABLE_NOT_EXISTS);
    }

    @Test
    public void testDeleteElTable_success() {
        // mock 数据
        ElTableDO dbElTable = randomPojo(ElTableDO.class);
        elTableMapper.insert(dbElTable);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbElTable.getId();

        // 调用
        elTableService.deleteElTable(id);
       // 校验数据不存在了
       assertNull(elTableMapper.selectById(id));
    }

    @Test
    public void testDeleteElTable_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> elTableService.deleteElTable(id), EL_TABLE_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return UUID.randomUUID().toString();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetElTablePage() {
       // mock 数据
       ElTableDO dbElTable = randomPojo(ElTableDO.class, o -> { // 等会查询到
           o.setApplicationName(null);
           o.setChainName(null);
           o.setElData(null);
       });
       elTableMapper.insert(dbElTable);
       // 测试 applicationName 不匹配
       elTableMapper.insert(cloneIgnoreId(dbElTable, o -> o.setApplicationName(null)));
       // 测试 chainName 不匹配
       elTableMapper.insert(cloneIgnoreId(dbElTable, o -> o.setChainName(null)));
       // 测试 elData 不匹配
       elTableMapper.insert(cloneIgnoreId(dbElTable, o -> o.setElData(null)));
       // 准备参数
       ElTablePageReqVO reqVO = new ElTablePageReqVO();
       reqVO.setApplicationName(null);
       reqVO.setChainName(null);
       reqVO.setElData(null);

       // 调用
       PageResult<ElTableDO> pageResult = elTableService.getElTablePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbElTable, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetElTableList() {
       // mock 数据
       ElTableDO dbElTable = randomPojo(ElTableDO.class, o -> { // 等会查询到
           o.setApplicationName(null);
           o.setChainName(null);
           o.setElData(null);
       });
       elTableMapper.insert(dbElTable);
       // 测试 applicationName 不匹配
       elTableMapper.insert(cloneIgnoreId(dbElTable, o -> o.setApplicationName(null)));
       // 测试 chainName 不匹配
       elTableMapper.insert(cloneIgnoreId(dbElTable, o -> o.setChainName(null)));
       // 测试 elData 不匹配
       elTableMapper.insert(cloneIgnoreId(dbElTable, o -> o.setElData(null)));
       // 准备参数
       ElTableExportReqVO reqVO = new ElTableExportReqVO();
       reqVO.setApplicationName(null);
       reqVO.setChainName(null);
       reqVO.setElData(null);

       // 调用
       List<ElTableDO> list = elTableService.getElTableList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbElTable, list.get(0));
    }

}
