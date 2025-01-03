package com.sn.platform.module.building.service.account;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

@Slf4j
class AccountServiceImplTest {

    @Test
    void test_splitString() {
        String str = StrUtil.COMMA;
        String[] split = str.split(StrUtil.COMMA);
        assert ArrayUtil.isNotEmpty(split) : "array is empty";
        for (String s : split) {
            assert StrUtil.isNullOrUndefined(s) : "字符串为空";
        }
    }
}