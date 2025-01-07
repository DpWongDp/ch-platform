package com.sn.platform.module.building.service.accountlend;

import cn.hutool.core.util.IdUtil;
import org.junit.jupiter.api.Test;

class AccountLendServiceTest {

    @Test
    void test_account_lend() {
        long snowflakeNextId = IdUtil.getSnowflakeNextId();
        System.out.println("snowflakeNextId = " + snowflakeNextId);

        System.out.println("id = " + IdUtil.getSnowflake(10).nextId());
        System.out.println("id = " + IdUtil.getSnowflakeNextIdStr());
    }
}