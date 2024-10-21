package com.sn.platform.module.cockpit.service.bim;

import com.alibaba.fastjson.JSONObject;

import java.util.List;

/**
 * @author LLD
 * @date 2024/1/11
 */
public interface BimSecurityPostureService {

    JSONObject getTrafficRecord();

    /**
     *[
     *     [
     *         "张三",
     *         "生产部",
     *         13142154125
     *     ],
     *     [
     *         "李三",
     *         "安全管理部",
     *         13142154125
     *     ],
     *     [
     *         "李四",
     *         "生产部",
     *         13142154125
     *     ],
     *     [
     *         "吴五",
     *         "生产部",
     *         13142154125
     *     ]
     * ]
     */
    List<List<String>> getDutyData();

}
