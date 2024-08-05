package com.sn.platform.module.assets.service.processtypelink;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkExportReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkPageReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import com.sn.platform.module.assets.dal.mysql.processtypelink.ProcessTypeLinkMapper;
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
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_TYPE_LINK_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ProcessTypeLinkServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(ProcessTypeLinkServiceImpl.class)
public class ProcessTypeLinkServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProcessTypeLinkServiceImpl processTypeLinkService;

    @Resource
    private ProcessTypeLinkMapper processTypeLinkMapper;

    @Test
    public void testCreateProcessTypeLink_success() {
        // 准备参数
        ProcessTypeLinkCreateReqVO reqVO = randomPojo(ProcessTypeLinkCreateReqVO.class);

        // 调用
        Long processTypeLinkId = processTypeLinkService.createProcessTypeLink(reqVO);
        // 断言
        assertNotNull(processTypeLinkId);
        // 校验记录的属性是否正确
        ProcessTypeLinkDO processTypeLink = processTypeLinkMapper.selectById(processTypeLinkId);
        assertPojoEquals(reqVO, processTypeLink);
    }

    @Test
    public void testUpdateProcessTypeLink_success() {
        // mock 数据
        ProcessTypeLinkDO dbProcessTypeLink = randomPojo(ProcessTypeLinkDO.class);
        processTypeLinkMapper.insert(dbProcessTypeLink);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ProcessTypeLinkUpdateReqVO reqVO = randomPojo(ProcessTypeLinkUpdateReqVO.class, o -> {
            o.setId(dbProcessTypeLink.getId()); // 设置更新的 ID
        });

        // 调用
        processTypeLinkService.updateProcessTypeLink(reqVO);
        // 校验是否更新正确
        ProcessTypeLinkDO processTypeLink = processTypeLinkMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, processTypeLink);
    }

    @Test
    public void testUpdateProcessTypeLink_notExists() {
        // 准备参数
        ProcessTypeLinkUpdateReqVO reqVO = randomPojo(ProcessTypeLinkUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> processTypeLinkService.updateProcessTypeLink(reqVO), PROCESS_TYPE_LINK_NOT_EXISTS);
    }

    @Test
    public void testDeleteProcessTypeLink_success() {
        // mock 数据
        ProcessTypeLinkDO dbProcessTypeLink = randomPojo(ProcessTypeLinkDO.class);
        processTypeLinkMapper.insert(dbProcessTypeLink);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProcessTypeLink.getId();

        // 调用
        processTypeLinkService.deleteProcessTypeLink(id);
       // 校验数据不存在了
       assertNull(processTypeLinkMapper.selectById(id));
    }

    @Test
    public void testDeleteProcessTypeLink_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> processTypeLinkService.deleteProcessTypeLink(id), PROCESS_TYPE_LINK_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessTypeLinkPage() {
       // mock 数据
       ProcessTypeLinkDO dbProcessTypeLink = randomPojo(ProcessTypeLinkDO.class, o -> { // 等会查询到
           o.setProcessTypeId(null);
           o.setProcessTypeDeId(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       processTypeLinkMapper.insert(dbProcessTypeLink);
       // 测试 processTypeId 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setProcessTypeId(null)));
       // 测试 processTypeDeId 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setProcessTypeDeId(null)));
       // 测试 description 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setCreateTime(null)));
       // 准备参数
       ProcessTypeLinkPageReqVO reqVO = new ProcessTypeLinkPageReqVO();
       reqVO.setProcessTypeId(null);
       reqVO.setProcessTypeDeId(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ProcessTypeLinkDO> pageResult = processTypeLinkService.getProcessTypeLinkPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProcessTypeLink, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessTypeLinkList() {
       // mock 数据
       ProcessTypeLinkDO dbProcessTypeLink = randomPojo(ProcessTypeLinkDO.class, o -> { // 等会查询到
           o.setProcessTypeId(null);
           o.setProcessTypeDeId(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       processTypeLinkMapper.insert(dbProcessTypeLink);
       // 测试 processTypeId 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setProcessTypeId(null)));
       // 测试 processTypeDeId 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setProcessTypeDeId(null)));
       // 测试 description 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       processTypeLinkMapper.insert(cloneIgnoreId(dbProcessTypeLink, o -> o.setCreateTime(null)));
       // 准备参数
       ProcessTypeLinkExportReqVO reqVO = new ProcessTypeLinkExportReqVO();
       reqVO.setProcessTypeId(null);
       reqVO.setProcessTypeDeId(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<ProcessTypeLinkDO> list = processTypeLinkService.getProcessTypeLinkList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProcessTypeLink, list.get(0));
    }

}
