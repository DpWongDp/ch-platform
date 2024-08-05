package com.sn.platform.module.assets.api.hk.vo;

import lombok.Data;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/11/29 15:46
 */
@Data
public class DeviceDTO {
    private Integer indexCode;
    //String	监控点编号	是	64
    private String  regionIndexCode;
    //String	所属区域	是	64
    private String regionPath;
    //String	所属区域路径	是	340	由唯一标示组成，最大10级，格式： 根节点@子区域1@子区域2
    private String externalIndexCode;
    //String	监控点国标编号	否	64
    private String name;
    //String	监控点名称	是	64
    private String parentIndexCode;
    //String	父级资源编号	否	32
    private String longitude;
    //String	经度	否	32	精确到小数点后8位；
    private String latitude;
    //String	纬度	否	32	精确到小数点后8位；
    private String elevation;
    //String	海拔高度	否	32	单位：米
    private String cameraType;
    //Integer	监控点类型	是		详见附录A.4 监控点类型
    private String installLocation;
    //String	安装位置	否	64
    private Integer  chanNum;
    //Integer	通道号	否		为级联监控点时，该字段为空； 本级监控点时，该字段非空；
    private String  cascadeCode;
    //String	级联编号	否	64
    private String dacIndexCode;
    //String	所属DAC编号	否	64
    private String capability;
    //String	设备能力集(含设备上的智能能力)	否	256	详见附录A.44 设备能力集 多个以@分隔
    private String recordLocation;
    //String	录像存储位置	否	32	配置录像后返回 回放时使用，中心存储：0，设备存储：1 ，多个录像存储位置以_分隔，示例：0_1
    private String channelType;
    //String	通道子类型	是	32	详见附录A.5 视频通道类型
    private Integer transType;
    //Integer	传输协议	否		传输协议（0-UDP，1-TCP）
    private String treatyType;
    //String	接入协议	是	32	详见附录A.41 接入协议类型
    private String createTime;
    //String	创建时间	是	64	要求遵守ISO8601标准，如2018-07-26T21:30:08.322+08:00
    private String updateTime;
    //String	更新时间	是	64	要求遵守ISO8601标准，如2018-07-26T21:30:08.322+08:00
}
