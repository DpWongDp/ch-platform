package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.json.JSONObject;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import com.sn.platform.module.security.api.security.dto.SecurityTrafficRecordDataRespDTO;

import java.util.List;

/**
 * @author ZHH
 * @description
 * @date 2024/1/16 15:55
 */
public interface BimTrafficService {


    /**
     *[
     *     {
     *         "name": "今日进厂",
     *         "unit": "人次",
     *         "value": "100"
     *     },
     *     {
     *         "name": "环比",
     *         "unit": "%",
     *         "value": "1.2"
     *     },
     *     {
     *         "name": "今日出厂",
     *         "unit": "人次",
     *         "value": "40"
     *     },
     *     {
     *         "name": "环比",
     *         "unit": "%",
     *         "value": "1.2"
     *     },
     *     {
     *         "name": "在厂人数",
     *         "unit": "人",
     *         "value": "50"
     *     },
     *     {
     *         "name": "同比",
     *         "unit": "%",
     *         "value": "1.2"
     *     }
     * ]
     *
     */
    List<JSONObject> getPersonNumCount();

    /**
     *
     *{
     *     "xData": [
     *         "0时",
     *         "4时",
     *         "8时",
     *         "12时",
     *         "16时",
     *         "20时",
     *         "24时"
     *     ],
     *     "chartdata": {
     *         "进厂人次": [
     *             50,
     *             200,
     *             50,
     *             200,
     *             60,
     *             100,
     *             70
     *         ],
     *         "出厂人次": [
     *             200,
     *             50,
     *             50,
     *             200,
     *             160,
     *             500,
     *             170
     *         ]
     *     }
     * }
     */
    BimMultiDimensionVO getPersonNumCountDay();

    /**
     *
     *[
     *     {
     *         "name": "王涛",
     *         "from": "文船重工",
     *         "time": "15:00:29",
     *         "type": "入",
     *         "imgurl": ""
     *     },
     *     {
     *         "name": "刘宇",
     *         "from": "文船重工",
     *         "time": "15:20:29",
     *         "type": "出",
     *         "imgurl": ""
     *     },
     *     {
     *         "name": "王振",
     *         "from": "文船重工",
     *         "time": "15:20:29",
     *         "type": "出",
     *         "imgurl": ""
     *     }
     * ]
     */
    List<SecurityTrafficRecordDataRespDTO> getPersonAcrossRecord();

    /**
     *[
     *     {
     *         "value": 10,
     *         "name": "占用车位"
     *     },
     *     {
     *         "value": 90,
     *         "name": "剩余车位"
     *     }
     * ]
     *
     */
    List<JSONObject> getParkingManager();

    /**
     *
     *{
     *     "xData": [
     *         "0时",
     *         "4时",
     *         "8时",
     *         "12时",
     *         "16时",
     *         "20时",
     *         "24时"
     *     ],
     *     "chartdata": {
     *         "进厂车次": [
     *             50,
     *             200,
     *             50,
     *             200,
     *             60,
     *             100,
     *             70
     *         ],
     *         "出厂车次": [
     *             200,
     *             50,
     *             50,
     *             200,
     *             160,
     *             500,
     *             170
     *         ]
     *     }
     * }
     */
    BimMultiDimensionVO getCarNumCountDay();

    /**
     *
     *[
     *     {
     *         "name": "粤A51251",
     *         "from": "",
     *         "time": "15:00:29",
     *         "type": "入",
     *         "imgurl": ""
     *     },
     *     {
     *         "name": "粤A51241",
     *         "from": "",
     *         "time": "15:20:29",
     *         "type": "出",
     *         "imgurl": ""
     *     },
     *     {
     *         "name": "粤A51251",
     *         "from": "",
     *         "time": "15:20:29",
     *         "type": "出",
     *         "imgurl": ""
     *     }
     * ]
     */
    List<SecurityTrafficRecordDataRespDTO> getCarAcrossRecord();
}
