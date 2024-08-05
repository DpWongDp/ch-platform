package com.sn.platform.framework.common.pojo.echarts;

import lombok.Builder;
import lombok.experimental.Tolerate;

@Builder
public class Title {
    @Tolerate
    public Title() {
    }

    String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }


}
