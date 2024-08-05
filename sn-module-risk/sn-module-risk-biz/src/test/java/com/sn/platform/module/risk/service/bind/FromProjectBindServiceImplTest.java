package com.sn.platform.module.risk.service.bind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FromProjectBindExportReqVO;
import com.sn.platform.module.risk.dal.dataobject.bind.FormProjectBindDO;
import com.sn.platform.module.risk.dal.mysql.bind.FormProjectBindMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.FROM_PROJECT_BIND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link FromProjectBindServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(FromProjectBindServiceImpl.class)
public class FromProjectBindServiceImplTest extends BaseDbUnitTest {

    @Resource
    private FromProjectBindServiceImpl fromProjectBindService;

    @Resource
    private FormProjectBindMapper formProjectBindMapper;

    @Test
    public void testCreateFromProjectBind_success() {
        // 准备参数
        FormProjectBindCreateReqVO reqVO = randomPojo(FormProjectBindCreateReqVO.class);

        // 调用
        Long fromProjectBindId = fromProjectBindService.createFromProjectBind(reqVO);
        // 断言
        assertNotNull(fromProjectBindId);
        // 校验记录的属性是否正确
        FormProjectBindDO fromProjectBind = formProjectBindMapper.selectById(fromProjectBindId);
        assertPojoEquals(reqVO, fromProjectBind);
    }

    @Test
    public void testUpdateFromProjectBind_success() {
        // mock 数据
        FormProjectBindDO dbFromProjectBind = randomPojo(FormProjectBindDO.class);
        formProjectBindMapper.insert(dbFromProjectBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        FormProjectBindUpdateReqVO reqVO = randomPojo(FormProjectBindUpdateReqVO.class, o -> {
            o.setId(dbFromProjectBind.getId()); // 设置更新的 ID
        });

        // 调用
        fromProjectBindService.updateFromProjectBind(reqVO);
        // 校验是否更新正确
        FormProjectBindDO fromProjectBind = formProjectBindMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, fromProjectBind);
    }

    @Test
    public void testUpdateFromProjectBind_notExists() {
        // 准备参数
        FormProjectBindUpdateReqVO reqVO = randomPojo(FormProjectBindUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> fromProjectBindService.updateFromProjectBind(reqVO), FROM_PROJECT_BIND_NOT_EXISTS);
    }

    @Test
    public void testDeleteFromProjectBind_success() {
        // mock 数据
        FormProjectBindDO dbFromProjectBind = randomPojo(FormProjectBindDO.class);
        formProjectBindMapper.insert(dbFromProjectBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbFromProjectBind.getId();

        // 调用
        fromProjectBindService.deleteFromProjectBind(id);
       // 校验数据不存在了
       assertNull(formProjectBindMapper.selectById(id));
    }

    @Test
    public void testDeleteFromProjectBind_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> fromProjectBindService.deleteFromProjectBind(id), FROM_PROJECT_BIND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFromProjectBindPage() {
       // mock 数据
       FormProjectBindDO dbFromProjectBind = randomPojo(FormProjectBindDO.class, o -> { // 等会查询到
           o.setInfoId(null);
           o.setItemId(null);
       });
       formProjectBindMapper.insert(dbFromProjectBind);
       // 测试 infoId 不匹配
       formProjectBindMapper.insert(cloneIgnoreId(dbFromProjectBind, o -> o.setInfoId(null)));
       // 测试 itemId 不匹配
       formProjectBindMapper.insert(cloneIgnoreId(dbFromProjectBind, o -> o.setItemId(null)));
       // 准备参数
       FormProjectBindPageReqVO reqVO = new FormProjectBindPageReqVO();
       reqVO.setInfoId(null);
       reqVO.setItemId(null);

       // 调用
       PageResult<FormProjectBindDO> pageResult = fromProjectBindService.getFromProjectBindPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbFromProjectBind, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFromProjectBindList() {
       // mock 数据
       FormProjectBindDO dbFromProjectBind = randomPojo(FormProjectBindDO.class, o -> { // 等会查询到
           o.setInfoId(null);
           o.setItemId(null);
       });
       formProjectBindMapper.insert(dbFromProjectBind);
       // 测试 infoId 不匹配
       formProjectBindMapper.insert(cloneIgnoreId(dbFromProjectBind, o -> o.setInfoId(null)));
       // 测试 itemId 不匹配
       formProjectBindMapper.insert(cloneIgnoreId(dbFromProjectBind, o -> o.setItemId(null)));
       // 准备参数
       FromProjectBindExportReqVO reqVO = new FromProjectBindExportReqVO();
       reqVO.setInfoId(null);
       reqVO.setItemId(null);

       // 调用
       List<FormProjectBindDO> list = fromProjectBindService.getFromProjectBindList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbFromProjectBind, list.get(0));
    }

}
