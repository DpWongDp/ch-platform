package com.sn.platform.module.linkage.service.scene.triggers;

import java.time.ZonedDateTime;
import java.util.Iterator;

/**
 * @author laona
 * @since 2025/1/15
 */
public interface TimerIterable {

    Iterator<ZonedDateTime> iterator(ZonedDateTime baseTime);

}
