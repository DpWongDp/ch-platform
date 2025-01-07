package com.sn.platform.module.building.service.accountback;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.building.controller.admin.accountback.vo.*;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.module.building.dal.mysql.accountback.AccountBackMapper;
import com.sn.platform.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;
import static com.sn.platform.framework.test.core.util.AssertUtils.*;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.*;
import static com.sn.platform.framework.common.util.object.ObjectUtils.*;
import static com.sn.platform.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link AccountBackServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(AccountBackServiceImpl.class)
public class AccountBackServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AccountBackServiceImpl accountBackService;

    @Resource
    private AccountBackMapper accountBackMapper;

    @Test
    public void testCreateAccountBack_success() {
        // 准备参数
        AccountBackSaveReqVO createReqVO = randomPojo(AccountBackSaveReqVO.class).setId(null);

        // 调用
        String accountBackId = accountBackService.createAccountBack(createReqVO);
        // 断言
        assertNotNull(accountBackId);
        // 校验记录的属性是否正确
        AccountBackDO accountBack = accountBackMapper.selectById(accountBackId);
        assertPojoEquals(createReqVO, accountBack, "id");
    }

    @Test
    public void testUpdateAccountBack_success() {
        // mock 数据
        AccountBackDO dbAccountBack = randomPojo(AccountBackDO.class);
        accountBackMapper.insert(dbAccountBack);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AccountBackSaveReqVO updateReqVO = randomPojo(AccountBackSaveReqVO.class, o -> {
            o.setId(dbAccountBack.getId()); // 设置更新的 ID
        });

        // 调用
        accountBackService.updateAccountBack(updateReqVO);
        // 校验是否更新正确
        AccountBackDO accountBack = accountBackMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, accountBack);
    }

    @Test
    public void testUpdateAccountBack_notExists() {
        // 准备参数
        AccountBackSaveReqVO updateReqVO = randomPojo(AccountBackSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> accountBackService.updateAccountBack(updateReqVO), ACCOUNT_BACK_NOT_EXISTS);
    }

    @Test
    public void testDeleteAccountBack_success() {
        // mock 数据
        AccountBackDO dbAccountBack = randomPojo(AccountBackDO.class);
        accountBackMapper.insert(dbAccountBack);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAccountBack.getId();

        // 调用
        accountBackService.deleteAccountBack(id);
       // 校验数据不存在了
       assertNull(accountBackMapper.selectById(id));
    }

    @Test
    public void testDeleteAccountBack_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> accountBackService.deleteAccountBack(id), ACCOUNT_BACK_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAccountBackPage() {
       // mock 数据
       AccountBackDO dbAccountBack = randomPojo(AccountBackDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setLendId(null);
           o.setTotal(null);
           o.setRegistrant(null);
           o.setRegistrantName(null);
           o.setRegistrationTime(null);
           o.setRecipient(null);
           o.setRecipientName(null);
           o.setRemarks(null);
           o.setCreateTime(null);
       });
       accountBackMapper.insert(dbAccountBack);
       // 测试 code 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setCode(null)));
       // 测试 lendId 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setLendId(null)));
       // 测试 total 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setTotal(null)));
       // 测试 registrant 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setRegistrant(null)));
       // 测试 registrantName 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setRegistrantName(null)));
       // 测试 registrationTime 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setRegistrationTime(null)));
       // 测试 recipient 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setRecipient(null)));
       // 测试 recipientName 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setRecipientName(null)));
       // 测试 remarks 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       accountBackMapper.insert(cloneIgnoreId(dbAccountBack, o -> o.setCreateTime(null)));
       // 准备参数
       AccountBackPageReqVO reqVO = new AccountBackPageReqVO();
       reqVO.setCode(null);
       reqVO.setLendId(null);
       reqVO.setTotal(null);
       reqVO.setRegistrant(null);
       reqVO.setRegistrantName(null);
       reqVO.setRegistrationTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRecipient(null);
       reqVO.setRecipientName(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<AccountBackDO> pageResult = accountBackService.getAccountBackPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAccountBack, pageResult.getList().get(0));
    }

}