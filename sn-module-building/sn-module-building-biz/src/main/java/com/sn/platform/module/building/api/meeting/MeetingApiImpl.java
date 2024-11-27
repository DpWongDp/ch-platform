package com.sn.platform.module.building.api.meeting;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class MeetingApiImpl implements MeetingApi {


}
