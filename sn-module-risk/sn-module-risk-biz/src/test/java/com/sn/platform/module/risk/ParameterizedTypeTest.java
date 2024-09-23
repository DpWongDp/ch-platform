package com.sn.platform.module.risk;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ParameterizedType 单元测试
 *
 * @author laona
 * @since 2024-09-02
 */
@Slf4j
public class ParameterizedTypeTest {
    
    List<String> list = new ArrayList<>();
    Map<String, Integer> map = new HashMap<>();
    
    @SneakyThrows
    @Test
    void test_printType() {
        Flux.fromArray(ParameterizedTypeTest.class.getDeclaredFields())
                .subscribe(ParameterizedTypeTest::printAllTypes);
    }
    
    private static void printAllTypes(Field target) {
        Type type = target.getGenericType();
        if (type instanceof ParameterizedType parameterizedType) {
            log.info("object rawType: [{}], ", parameterizedType.getRawType());
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (Type actualTypeArgument : actualTypeArguments) {
                log.info("object actualTypeArgument: [{}], ", actualTypeArgument);
            }
        }
    }
}
