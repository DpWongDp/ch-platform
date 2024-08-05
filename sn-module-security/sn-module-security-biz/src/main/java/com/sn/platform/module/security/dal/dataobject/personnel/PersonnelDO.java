package com.sn.platform.module.security.dal.dataobject.personnel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 人员信息 DO
 *
 * @author ZhangHH
 */
@TableName("security_personnel")
@KeySequence("security_personnel_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.INPUT)
    @Schema(description = "主键ID")
    private String id;
    /**
     * 第三方系统/公司名字缩写
     */
    @Schema(description = "第三方系统/公司名字缩写")
    private String thirdPartyName;
    /**
     * 第三方系统唯一标识
     */
    @Schema(description = "第三方系统唯一标识")
    private String thirdPartyUniqueId;
    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;
    /**
     * 性别
     */
    @Schema(description = "性别")
    private String gender;
    /**
     * 人员类型 1 普通 2 来宾 3 黑名单 4 管理员 5 访客 0 未知
     */
    @Schema(description = "人员类型 1 普通 2 来宾 3 黑名单 4 管理员 5 访客 0 未知")
    private String type;
    /**
     * 工号
     */
    @Schema(description = "工号")
    private String jobNumber;
    /**
     * 联系电话
     */
    @Schema(description = "联系电话")
    private String phone;
    /**
     * 证件类型
     */
    @Schema(description = "证件类型")
    private String certificateType;
    /**
     * 证件号码
     */
    @Schema(description = "证件号码")
    private String certificateNumber;
    /**
     * 邮箱
     */
    @Schema(description = "邮箱")
    private String email;
    /**
     * 部门
     */
    @Schema(description = "部门")
    private String department;
    /**
     * 状态
     */
    @Schema(description = "状态")
    private String status;
    /**
     * 照片URL
     */
    @Schema(description = "照片URL")
    private String pictureUrl;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;
    /**
     * 工位号
     */
    @Schema(description = "工位号")
    private String tagNumber;
    /**
     * 对侧系统人脸唯一标识
     */
    @Schema(description = "对侧系统人脸唯一标识")
    private String indexCode;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "岗位")
    private String post;

}
