package com.sn.platform.module.system.api.flyRise;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.system.api.flyrise.FlyRiseApi;
import com.sn.platform.module.system.util.flyrise.FlyRiseHttpUtils;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企服务api实现类
 * @date 2024/11/21
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class FlyRiseApiImpl implements FlyRiseApi {

    @Resource
    private FlyRiseHttpUtils flyRiseHttpUtils;

    @Override
    public CommonResult<String> getToken() {
        return success(flyRiseHttpUtils.getToken());
    }

}
