package com.sn.platform.module.assets.api.hk.vo;

import lombok.Data;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/11/29 15:46
 */
@Data
public class CameraV2DTO {

    private String indexCode;
    //string	False	唯一编码
    private String resourceType;
    //string	False	资源类型，camera：监控点
    private String externalIndexCode;
    //string	False	监控点国标编号
    private String name;
    //string	False	资源名称
    private Integer chanNum;
    //number	False	通道号，为级联监控点时，该字段为空；本级监控点时，该字段非空
    private String cascadeCode;
    //string	False	级联编号
    private String parentIndexCode;
    //string	False	父级资源编号
    private Integer longitude;
    //number	False	经度，精确到小数点后8位
    private Integer latitude;
    //number	False	纬度，精确到小数点后8位
    private String elevation;
    //string	False	海拔高度，单位：米
    private Integer cameraType;
    //number	False	监控点类型枪机0半球1快球2 带云台枪机3
    private String capability;
    //string	False	能力集，详见附录A.44 设备能力集
    private String recordLocation;
    //string	False	录像存储位置
    private String channelType;
    //string	False	通道子类型，模拟通道analog 数字通道digital 镜像通道mirror 录播通道record零通道zero
    private String regionIndexCode;
    //string	False	所属区域
    private String regionPath;
    //string	False	所属区域路径,以@符号分割，包含本节点
    private Integer transType;
    //number	False	传输协议，0：UDP1：TCP
    private String treatyType;
    //string	False	接入协议，详见附录A.6 编码设备接入协议
    private String installLocation;
    //string	False	安装位置，详见附录附录A.81 安装位置
    private String createTime;
    //string	False	创建时间，IOS8601格式，参考附录B ISO8601时间格式说明
    private String updateTime;
    //string	False	更新时间，IOS8601格式，参考附录B ISO8601时间格式说明
    private Integer disOrder;
    //	False	数据在界面上的显示顺序
    private String resourceIndexCode;
    //string	False	资源唯一编码
    private String decodeTag;
    //string	False	解码模式
    private String cameraRelateTalk;
    //string	False	监控点关联对讲唯一标志
    private String regionName;
    //string	False	所属区域路径，由唯一标示组成，最大10级，格式： @根节点@子区域1@子区域2@
    private String regionPathName;
    //string	False	区域路径名称，"/"分隔
}
