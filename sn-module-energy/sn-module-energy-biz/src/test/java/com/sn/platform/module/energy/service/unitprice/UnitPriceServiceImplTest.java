package com.sn.platform.module.energy.service.unitprice;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author laona
 * @since 2024-05-27
 */
@Slf4j
@TestMethodOrder(MethodOrderer.class)
// @SpringBootTest
class UnitPriceServiceImplTest {
    
    // @Resource
    // private UnitPriceService unitPriceService;
    //
    // @Test
    // void test_getEffectUnitPrice() {
    //     UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(
    //             LocalDateTime.now(), EnergyUnitPriceTypeEnum.electric.getType());
    //     log.info("unitPriceDO: [{}]", JSONUtil.toJsonStr(unitPriceDO));
    // }
    
    /**
     * 标准时刻表 [10:00:00, 11:00:00]
     */
    private static final LocalDateTime[] targetTime = new LocalDateTime[] {
            LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 0, 0)),
            LocalDateTime.of(LocalDate.now(), LocalTime.of(11, 0, 0))
    };
    
    /**
     * BUG FIX
     * <a href="https://www.tapd.cn/35323954/bugtrace/bugs/view/1135323954001003812">
     *     【【能源单价配置】发现同一能源名称，并且都是启用状态的，适用时间出现了交集--Fail】
     *     </a>
     */
    @DisplayName("09:00:00-09:30:00(昨天)")
    @Order(0)
    @Test
    public void test_hasOverlapUnitPrice_nonOverlap() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now().plusDays(-1), LocalTime.of(9, 0, 0)),
                LocalDateTime.of(LocalDate.now().plusDays(-1), LocalTime.of(9, 30, 0))
        }, targetTime };
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertFalse(hasOverlap(list.toArray(arr)), "存在重叠时间");
    }
    
    @DisplayName("09:00:00-09:30:00")
    @Order(1)
    @Test
    public void test_hasOverlapUnitPrice_nonOverlap1() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(9, 0, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(9, 30, 0))
        }, targetTime };
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertFalse(hasOverlap(list.toArray(arr)), "存在重叠时间");
    }
    
    @DisplayName("11:00:00-11:30:00")
    @Order(2)
    @Test
    public void test_hasOverlapUnitPrice_nonOverlap2() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(11, 0, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(11, 30, 0))
        }, targetTime };
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertFalse(hasOverlap(list.toArray(arr)), "存在重叠时间");
    }
    
    @DisplayName("09:00:00-10:20:00")
    @Order(3)
    @Test
    public void test_hasOverlapUnitPrice_withOverlap() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(9, 0, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 20, 0))
        }, targetTime};
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertTrue(hasOverlap(list.toArray(arr)), "不存在重叠时间");
    }
    
    @DisplayName("10:30:00-11:20:00")
    @Order(4)
    @Test
    public void test_hasOverlapUnitPrice_withOverlap2() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 30, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(11, 20, 0))
        }, targetTime};
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertTrue(hasOverlap(list.toArray(arr)), "不存在重叠时间");
    }
    
    @DisplayName("10:20:00-11:30:00")
    @Order(5)
    @Test
    public void test_hasOverlapUnitPrice_withOverlap3() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 20, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 30, 0))
        }, targetTime};
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertTrue(hasOverlap(list.toArray(arr)), "不存在重叠时间");
    }
    
    @DisplayName("10:00:00-11:00:00")
    @Order(6)
    @Test
    public void test_hasOverlapUnitPrice_withOverlap4() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 0, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(11, 0, 0))
        }, targetTime};
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertTrue(hasOverlap(list.toArray(arr)), "不存在重叠时间");
    }
    
    @DisplayName("09:00:00-12:00:00")
    @Order(7)
    @Test
    public void test_hasOverlapUnitPrice_withOverlap5() {
        LocalDateTime[][] arr = new LocalDateTime[][]{{
                LocalDateTime.of(LocalDate.now(), LocalTime.of(9, 0, 0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(12, 0, 0))
        }, targetTime};
        List<LocalDateTime[]> list = Arrays.stream(arr)
                .sorted(Comparator.comparing(o -> o[0]))
                .collect(Collectors.toList());
        assertTrue(hasOverlap(list.toArray(arr)), "不存在重叠时间");
    }
    
    /**
     * 是否有重叠时间
     * @param arr 时间二维数组 (需要做升序排序)
     * @return 有重叠 -> true, 没有重叠 -> false
     */
    private Boolean hasOverlap(LocalDateTime[][] arr) {
        if (null == arr || null == arr[0] || null == arr[0][0]) {
            log.info("arr 为空，返回 false");
            return false;
        }
        if (arr.length < 2 || arr[0].length < 2) {
            log.info("arr 只有一个元素，返回 false");
            return false;
        }
        for (int i = 1; i < arr.length; i++) {
            // 当前元组内的数值不能违背前小后大的顺序(包含等于和大于)
            if (!arr[i - 1][0].isBefore(arr[i - 1][1].plusNanos(-1)) || !arr[i][0].isBefore(arr[i][1].plusNanos(-1))) {
                log.info("arr[n][0] 不能小于或等于 ！arr[n][1]");
                return true;
            }
            // 上一个开始时间不能大于当前开始时间
            if (arr[i - 1][0].isAfter(arr[i][0])) {
                log.info("存在重叠1，返回 true");
                return true;
            }
            // 上一个开始时间不能大于当前结束时间
            if (arr[i - 1][0].isAfter(arr[i][1].plusNanos(-1))) {
                log.info("存在重叠2，返回 true");
                return true;
            }
            // 上一个结束时间不能大于当前开始时间
            if (!arr[i - 1][1].plusNanos(-1).isBefore(arr[i][0])) {
                log.info("存在重叠3，返回 true");
                return true;
            }
            // 上一个结束时间不能大于当前结束时间
            if (!arr[i - 1][1].plusNanos(-1).isBefore(arr[i][1].plusNanos(-1))) {
                log.info("存在重叠4，返回 true");
                return true;
            }
        }
        log.info("arr 中没有重叠，返回 false");
        return false;
    }
    
}