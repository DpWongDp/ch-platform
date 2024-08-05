package com.sn.platform.module.rules.service.scriptnodetable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTablePageReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.scriptnodetable.ScriptNodeTableDO;
import com.sn.platform.module.rules.dal.mysql.scriptnodetable.ScriptNodeTableMapper;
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
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.SCRIPT_NODE_TABLE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ScriptNodeTableServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(ScriptNodeTableServiceImpl.class)
public class ScriptNodeTableServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ScriptNodeTableServiceImpl scriptNodeTableService;

    @Resource
    private ScriptNodeTableMapper scriptNodeTableMapper;

    @Test
    public void testCreateScriptNodeTable_success() {
        // 准备参数
        ScriptNodeTableCreateReqVO reqVO = randomPojo(ScriptNodeTableCreateReqVO.class);

        // 调用
        String scriptNodeTableId = scriptNodeTableService.createScriptNodeTable(reqVO);
        // 断言
        assertNotNull(scriptNodeTableId);
        // 校验记录的属性是否正确
        ScriptNodeTableDO scriptNodeTable = scriptNodeTableMapper.selectById(scriptNodeTableId);
        assertPojoEquals(reqVO, scriptNodeTable);
    }

    @Test
    public void testUpdateScriptNodeTable_success() {
        // mock 数据
        ScriptNodeTableDO dbScriptNodeTable = randomPojo(ScriptNodeTableDO.class);
        scriptNodeTableMapper.insert(dbScriptNodeTable);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ScriptNodeTableUpdateReqVO reqVO = randomPojo(ScriptNodeTableUpdateReqVO.class, o -> {
            o.setId(dbScriptNodeTable.getId()); // 设置更新的 ID
        });

        // 调用
        scriptNodeTableService.updateScriptNodeTable(reqVO);
        // 校验是否更新正确
        ScriptNodeTableDO scriptNodeTable = scriptNodeTableMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, scriptNodeTable);
    }

    @Test
    public void testUpdateScriptNodeTable_notExists() {
        // 准备参数
        ScriptNodeTableUpdateReqVO reqVO = randomPojo(ScriptNodeTableUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> scriptNodeTableService.updateScriptNodeTable(reqVO), SCRIPT_NODE_TABLE_NOT_EXISTS);
    }

    @Test
    public void testDeleteScriptNodeTable_success() {
        // mock 数据
        ScriptNodeTableDO dbScriptNodeTable = randomPojo(ScriptNodeTableDO.class);
        scriptNodeTableMapper.insert(dbScriptNodeTable);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbScriptNodeTable.getId();

        // 调用
        scriptNodeTableService.deleteScriptNodeTable(id);
       // 校验数据不存在了
       assertNull(scriptNodeTableMapper.selectById(id));
    }

    @Test
    public void testDeleteScriptNodeTable_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> scriptNodeTableService.deleteScriptNodeTable(id), SCRIPT_NODE_TABLE_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return UUID.randomUUID().toString();
    }
    
    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetScriptNodeTablePage() {
       // mock 数据
       ScriptNodeTableDO dbScriptNodeTable = randomPojo(ScriptNodeTableDO.class, o -> { // 等会查询到
           o.setApplicationName(null);
           o.setScriptNodeId(null);
           o.setScriptNodeName(null);
           o.setScriptNodeType(null);
           o.setScriptNodeData(null);
           o.setScriptLanguage(null);
       });
       scriptNodeTableMapper.insert(dbScriptNodeTable);
       // 测试 applicationName 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setApplicationName(null)));
       // 测试 scriptNodeId 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeId(null)));
       // 测试 scriptNodeName 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeName(null)));
       // 测试 scriptNodeType 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeType(null)));
       // 测试 scriptNodeData 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeData(null)));
       // 测试 scriptLanguage 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptLanguage(null)));
       // 准备参数
       ScriptNodeTablePageReqVO reqVO = new ScriptNodeTablePageReqVO();
       reqVO.setApplicationName(null);
       reqVO.setScriptNodeId(null);
       reqVO.setScriptNodeName(null);
       reqVO.setScriptNodeType(null);
       reqVO.setScriptNodeData(null);
       reqVO.setScriptLanguage(null);

       // 调用
       PageResult<ScriptNodeTableDO> pageResult = scriptNodeTableService.getScriptNodeTablePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbScriptNodeTable, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetScriptNodeTableList() {
       // mock 数据
       ScriptNodeTableDO dbScriptNodeTable = randomPojo(ScriptNodeTableDO.class, o -> { // 等会查询到
           o.setApplicationName(null);
           o.setScriptNodeId(null);
           o.setScriptNodeName(null);
           o.setScriptNodeType(null);
           o.setScriptNodeData(null);
           o.setScriptLanguage(null);
       });
       scriptNodeTableMapper.insert(dbScriptNodeTable);
       // 测试 applicationName 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setApplicationName(null)));
       // 测试 scriptNodeId 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeId(null)));
       // 测试 scriptNodeName 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeName(null)));
       // 测试 scriptNodeType 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeType(null)));
       // 测试 scriptNodeData 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptNodeData(null)));
       // 测试 scriptLanguage 不匹配
       scriptNodeTableMapper.insert(cloneIgnoreId(dbScriptNodeTable, o -> o.setScriptLanguage(null)));
       // 准备参数
       ScriptNodeTableExportReqVO reqVO = new ScriptNodeTableExportReqVO();
       reqVO.setApplicationName(null);
       reqVO.setScriptNodeId(null);
       reqVO.setScriptNodeName(null);
       reqVO.setScriptNodeType(null);
       reqVO.setScriptNodeData(null);
       reqVO.setScriptLanguage(null);

       // 调用
       List<ScriptNodeTableDO> list = scriptNodeTableService.getScriptNodeTableList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbScriptNodeTable, list.get(0));
    }

}
