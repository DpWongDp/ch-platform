package com.sn.platform.module.knowl.enums.traincourseware;

import cn.hutool.core.util.StrUtil;

/**
 * 培训课件类型枚举类 ENUM
 * @author LLD
 * @date 2024/7/8
 */
public enum CoursewareType {
    /**
     * 培训课件类型枚举类
     */
    TRAIN_ENTER_THE_FACTORY("进厂须知", "train_enter_the_factory", "TrainEnterTheFactory.html"),
    TRAIN_HARM("职业危害告知书", "train_harm", "TrainHarm.html"),
    TRAIN_LABOUR("劳动法、人权保障告知书", "train_labour", "TrainLabour.html"),
    TRAIN_SECRECY("2024年国家安全、保密、治安保卫承诺书", "train_secrecy", "TrainSecrecy.html"),
    ;

    CoursewareType(String name, String code, String templateName) {
        this.name = name;
        this.code = code;
        this.templateName = templateName;
    }

    /**
     * 课件名称
     */
    private String name;
    /**
     * 课件编码
     */
    private String code;
    /**
     * 模板文件名
     */
    private String templateName;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    /**
     * 校验code是否存在
     * @param code 待校验code
     * @return 结果
     */
    public static boolean checkCoursewareCode(String code){
        if(StrUtil.isEmpty(code)){
            return false;
        }
        for (CoursewareType type: CoursewareType.values()){
            if(type.getCode().equals(code)){
                return true;
            }
        }
        return false;
    }

    /**
     * 根据code获取类型信息
     * @param code code
     * @return 类型信息
     */
    public static CoursewareType getTypeByCode(String code){
        if(StrUtil.isEmpty(code)){
            return null;
        }
        for (CoursewareType type: CoursewareType.values()){
            if(type.getCode().equals(code)){
                return type;
            }
        }
        return null;
    }
}
