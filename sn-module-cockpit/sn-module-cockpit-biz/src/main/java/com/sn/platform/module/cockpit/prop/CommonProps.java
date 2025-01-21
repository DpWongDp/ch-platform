package com.sn.platform.module.cockpit.prop;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class CommonProps {

    @Value("${megvii.pangu.host}")
    private String megviiPanguHost;

    @Value("${megvii.pangu.cappKey}")
    private String megviiPanguCappKey;

    @Value("${megvii.pangu.secret}")
    private String megviiPanguSecret;

    @Value("${megvii.visitor.grantType}")
    private String megviiVisitorGrantType;

    @Value("${megvii.visitor.megviiUsername}")
    private String megviiVisitorUsername;

    @Value("${megvii.visitor.megviiPassword}")
    private String megviiVisitorPassword;

    @Value("${megvii.visitor.megviiScope}")
    private String megviiVisitorScope;

    @Value("${megvii.visitor.tenantId}")
    private String megviiVisitorTenantId;

    @Value("${megvii.visitor.Authorization}")
    private String megviiVisitorAuthorization;

    @Value("${megvii.visitor.host}")
    private String megviiVisitorHost;
}