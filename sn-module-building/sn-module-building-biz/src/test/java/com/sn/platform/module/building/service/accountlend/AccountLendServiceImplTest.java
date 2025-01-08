package com.sn.platform.module.building.service.accountlend;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendPageReqVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.mysql.accountlend.AccountLendMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ACCOUNT_LEND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AccountLendServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(AccountLendServiceImpl.class)
public class AccountLendServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AccountLendServiceImpl accountLendService;

    @Resource
    private AccountLendMapper accountLendMapper;

    @Test
    public void testCreateAccountLend_success() {
        // 准备参数
        AccountLendSaveReqVO createReqVO = randomPojo(AccountLendSaveReqVO.class).setId(null);

        // 调用
        String accountLendId = accountLendService.createAccountLend(createReqVO);
        // 断言
        assertNotNull(accountLendId);
        // 校验记录的属性是否正确
        AccountLendDO accountLend = accountLendMapper.selectById(accountLendId);
        assertPojoEquals(createReqVO, accountLend, "id");
    }

    @Test
    public void testUpdateAccountLend_success() {
        // mock 数据
        AccountLendDO dbAccountLend = randomPojo(AccountLendDO.class);
        accountLendMapper.insert(dbAccountLend);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AccountLendSaveReqVO updateReqVO = randomPojo(AccountLendSaveReqVO.class, o -> {
            o.setId(dbAccountLend.getId()); // 设置更新的 ID
        });

        // 调用
        accountLendService.updateAccountLend(updateReqVO);
        // 校验是否更新正确
        AccountLendDO accountLend = accountLendMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, accountLend);
    }

    @Test
    public void testUpdateAccountLend_notExists() {
        // 准备参数
        AccountLendSaveReqVO updateReqVO = randomPojo(AccountLendSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> accountLendService.updateAccountLend(updateReqVO), ACCOUNT_LEND_NOT_EXISTS);
    }

    @Test
    public void testDeleteAccountLend_success() {
        // mock 数据
        AccountLendDO dbAccountLend = randomPojo(AccountLendDO.class);
        accountLendMapper.insert(dbAccountLend);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAccountLend.getId();

        // 调用
        accountLendService.deleteAccountLend(id);
        // 校验数据不存在了
        assertNull(accountLendMapper.selectById(id));
    }

    @Test
    public void testDeleteAccountLend_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> accountLendService.deleteAccountLend(id), ACCOUNT_LEND_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAccountLendPage() {
        // mock 数据
        AccountLendDO dbAccountLend = randomPojo(AccountLendDO.class, o -> { // 等会查询到
            o.setCode(null);
            o.setRegistrant(null);
            o.setRegistrantName(null);
            o.setTotal(null);
            o.setLender(null);
            o.setLenderName(null);
            o.setRemarks(null);
            o.setAuditor(null);
            o.setAuditName(null);
            o.setRegistrationTime(null);
            o.setExpectedTime(null);
            o.setAccounts(null);
            o.setCreateTime(null);
            o.setStatus(null);
        });
        accountLendMapper.insert(dbAccountLend);
        // 测试 code 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setCode(null)));
        // 测试 registrant 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setRegistrant(null)));
        // 测试 registrantName 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setRegistrantName(null)));
        // 测试 total 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setTotal(null)));
        // 测试 lender 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setLender(null)));
        // 测试 lenderName 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setLenderName(null)));
        // 测试 remarks 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setRemarks(null)));
        // 测试 auditor 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setAuditor(null)));
        // 测试 auditName 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setAuditName(null)));
        // 测试 registrationTime 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setRegistrationTime(null)));
        // 测试 expectedTime 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setExpectedTime(null)));
        // 测试 accounts 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setAccounts(null)));
        // 测试 createTime 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setCreateTime(null)));
        // 测试 status 不匹配
        accountLendMapper.insert(cloneIgnoreId(dbAccountLend, o -> o.setStatus(null)));
        // 准备参数
        AccountLendPageReqVO reqVO = new AccountLendPageReqVO();
        reqVO.setCode(null);
        reqVO.setRegistrant(null);
        reqVO.setRegistrantName(null);
        reqVO.setTotal(null);
        reqVO.setLender(null);
        reqVO.setLenderName(null);
        reqVO.setRemarks(null);
        reqVO.setAuditor(null);
        reqVO.setAuditName(null);
        reqVO.setRegistrationTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setExpectedTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setAccounts(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setStatus(null);

        // 调用
        PageResult<AccountLendDO> pageResult = accountLendService.getAccountLendPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbAccountLend, pageResult.getList().get(0));
    }
}