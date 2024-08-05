package com.sn.platform.module.knowl.dal.dataobject.traincourseware;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 培训课件 DO
 *
 * @author 广西文船
 */
@TableName("knowl_train_courseware")
@KeySequence("knowl_train_courseware_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainCoursewareDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 课件名称
     */
    private String name;
    /**
     * 课件编号
     */
    private String code;
    /**
     * 课件Url
     */
    private String fileUrl;
    /**
     * 摆渡同步状态, 0 未同步 1 已同步
     */
    private Integer ferrySync;

}
