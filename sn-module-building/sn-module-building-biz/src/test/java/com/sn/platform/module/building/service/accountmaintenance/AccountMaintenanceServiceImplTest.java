package com.sn.platform.module.building.service.accountmaintenance;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenancePageReqVO;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenanceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountmaintenance.AccountMaintenanceDO;
import com.sn.platform.module.building.dal.mysql.accountmaintenance.AccountMaintenanceMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ACCOUNT_MAINTENANCE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AccountMaintenanceServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(AccountMaintenanceServiceImpl.class)
public class AccountMaintenanceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AccountMaintenanceServiceImpl accountMaintenanceService;

    @Resource
    private AccountMaintenanceMapper accountMaintenanceMapper;

    @Test
    public void testCreateAccountMaintenance_success() {
        // 准备参数
        AccountMaintenanceSaveReqVO createReqVO = randomPojo(AccountMaintenanceSaveReqVO.class).setId(null);

        // 调用
        String accountMaintenanceId = accountMaintenanceService.createAccountMaintenance(createReqVO);
        // 断言
        assertNotNull(accountMaintenanceId);
        // 校验记录的属性是否正确
        AccountMaintenanceDO accountMaintenance = accountMaintenanceMapper.selectById(accountMaintenanceId);
        assertPojoEquals(createReqVO, accountMaintenance, "id");
    }

    @Test
    public void testUpdateAccountMaintenance_success() {
        // mock 数据
        AccountMaintenanceDO dbAccountMaintenance = randomPojo(AccountMaintenanceDO.class);
        accountMaintenanceMapper.insert(dbAccountMaintenance);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AccountMaintenanceSaveReqVO updateReqVO = randomPojo(AccountMaintenanceSaveReqVO.class, o -> {
            o.setId(dbAccountMaintenance.getId()); // 设置更新的 ID
        });

        // 调用
        accountMaintenanceService.updateAccountMaintenance(updateReqVO);
        // 校验是否更新正确
        AccountMaintenanceDO accountMaintenance = accountMaintenanceMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, accountMaintenance);
    }

    @Test
    public void testUpdateAccountMaintenance_notExists() {
        // 准备参数
        AccountMaintenanceSaveReqVO updateReqVO = randomPojo(AccountMaintenanceSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> accountMaintenanceService.updateAccountMaintenance(updateReqVO), ACCOUNT_MAINTENANCE_NOT_EXISTS);
    }

    @Test
    public void testDeleteAccountMaintenance_success() {
        // mock 数据
        AccountMaintenanceDO dbAccountMaintenance = randomPojo(AccountMaintenanceDO.class);
        accountMaintenanceMapper.insert(dbAccountMaintenance);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAccountMaintenance.getId();

        // 调用
        accountMaintenanceService.deleteAccountMaintenance(id);
        // 校验数据不存在了
        assertNull(accountMaintenanceMapper.selectById(id));
    }

    @Test
    public void testDeleteAccountMaintenance_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> accountMaintenanceService.deleteAccountMaintenance(id), ACCOUNT_MAINTENANCE_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAccountMaintenancePage() {
        // mock 数据
        AccountMaintenanceDO dbAccountMaintenance = randomPojo(AccountMaintenanceDO.class, o -> { // 等会查询到
            o.setCode(null);
            o.setReportName(null);
            o.setMobile(null);
            o.setAccountId(null);
            o.setAccountName(null);
            o.setAccountCode(null);
            o.setAccountSpaceId(null);
            o.setAccountSpaceName(null);
            o.setBrand(null);
            o.setSpecificationModel(null);
            o.setAccountDeptId(null);
            o.setAccountDeptName(null);
            o.setMaintainerId(null);
            o.setMaintainerName(null);
            o.setMaintainerDeptId(null);
            o.setMaintainerDeptName(null);
            o.setMaintainerMobile(null);
            o.setResultDescription(null);
            o.setResultPics(null);
            o.setCreateTime(null);
            o.setReportId(null);
            o.setRemarks(null);
            o.setReqPics(null);
            o.setApprover(null);
            o.setApproverName(null);
            o.setApproveRemarks(null);
            o.setStatus(null);
            o.setApproveResult(null);
            o.setApproveTime(null);
            o.setReportTime(null);
            o.setAccountConfigId(null);
            o.setAccountConfigName(null);
        });
        accountMaintenanceMapper.insert(dbAccountMaintenance);
        // 测试 code 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setCode(null)));
        // 测试 reportName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setReportName(null)));
        // 测试 mobile 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setMobile(null)));
        // 测试 accountId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountId(null)));
        // 测试 accountName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountName(null)));
        // 测试 accountCode 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountCode(null)));
        // 测试 accountSpaceId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountSpaceId(null)));
        // 测试 accountSpaceName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountSpaceName(null)));
        // 测试 brand 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setBrand(null)));
        // 测试 specificationModel 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setSpecificationModel(null)));
        // 测试 accountDeptId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountDeptId(null)));
        // 测试 accountDeptName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountDeptName(null)));
        // 测试 maintainerId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setMaintainerId(null)));
        // 测试 maintainerName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setMaintainerName(null)));
        // 测试 maintainerDeptId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setMaintainerDeptId(null)));
        // 测试 maintainerDeptName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setMaintainerDeptName(null)));
        // 测试 maintainerMobile 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setMaintainerMobile(null)));
        // 测试 resultDescription 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setResultDescription(null)));
        // 测试 resultPics 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setResultPics(null)));
        // 测试 createTime 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setCreateTime(null)));
        // 测试 reportId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setReportId(null)));
        // 测试 remarks 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setRemarks(null)));
        // 测试 reqPics 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setReqPics(null)));
        // 测试 approver 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setApprover(null)));
        // 测试 approverName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setApproverName(null)));
        // 测试 approveRemarks 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setApproveRemarks(null)));
        // 测试 status 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setStatus(null)));
        // 测试 approveResult 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setApproveResult(null)));
        // 测试 approveTime 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setApproveTime(null)));
        // 测试 reportTime 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setReportTime(null)));
        // 测试 accountConfigId 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountConfigId(null)));
        // 测试 accountConfigName 不匹配
        accountMaintenanceMapper.insert(cloneIgnoreId(dbAccountMaintenance, o -> o.setAccountConfigName(null)));
        // 准备参数
        AccountMaintenancePageReqVO reqVO = new AccountMaintenancePageReqVO();
        reqVO.setCode(null);
        reqVO.setReportName(null);
        reqVO.setMobile(null);
        reqVO.setAccountId(null);
        reqVO.setAccountName(null);
        reqVO.setAccountCode(null);
        reqVO.setAccountSpaceId(null);
        reqVO.setAccountSpaceName(null);
        reqVO.setBrand(null);
        reqVO.setSpecificationModel(null);
        reqVO.setAccountDeptId(null);
        reqVO.setAccountDeptName(null);
        reqVO.setMaintainerId(null);
        reqVO.setMaintainerName(null);
        reqVO.setMaintainerDeptId(null);
        reqVO.setMaintainerDeptName(null);
        reqVO.setMaintainerMobile(null);
        reqVO.setResultDescription(null);
        reqVO.setResultPics(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setReportId(null);
        reqVO.setRemarks(null);
        reqVO.setReqPics(null);
        reqVO.setApprover(null);
        reqVO.setApproverName(null);
        reqVO.setApproveRemarks(null);
        reqVO.setStatus(null);
        reqVO.setApproveResult(null);
        reqVO.setApproveTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setReportTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setAccountConfigId(null);
        reqVO.setAccountConfigName(null);

        // 调用
        PageResult<AccountMaintenanceDO> pageResult = accountMaintenanceService.getAccountMaintenancePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbAccountMaintenance, pageResult.getList().get(0));
    }
}