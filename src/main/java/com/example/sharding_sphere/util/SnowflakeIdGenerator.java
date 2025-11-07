package com.example.sharding_sphere.util;

import cn.hutool.core.util.IdUtil;
import org.springframework.stereotype.Component;

/**
 * 基于Hutool的雪花算法ID生成器
 */
@Component
public class SnowflakeIdGenerator {
    
    // 起始时间戳 (2022-01-01)
    private final static long START_STMP = 1640995200000L;
    
    // 各部分位数
    private final static long SEQUENCE_BIT = 12;  // 序列号占用位数
    private final static long MACHINE_BIT = 10;   // 机器标识占用位数
    
    // 各部分最大值
    private final static long MAX_SEQUENCE = ~(-1L << SEQUENCE_BIT);
    private final static long MAX_MACHINE_NUM = ~(-1L << MACHINE_BIT);
    
    // 各部分偏移量
    private final static long MACHINE_LEFT = SEQUENCE_BIT;
    private final static long TIMESTMP_LEFT = SEQUENCE_BIT + MACHINE_BIT;
    
    private long machineId;       // 工作机器ID (0~1023)
    private long sequence = 0L;   // 序列号
    private long lastStmp = -1L;  // 上次时间戳
    
    private static final cn.hutool.core.lang.Snowflake snowflake = IdUtil.getSnowflake(1, 1);
    
    public SnowflakeIdGenerator() {
        this.machineId = 1;  // 默认机器ID
    }
    
    public SnowflakeIdGenerator(long machineId) {
        if (machineId > MAX_MACHINE_NUM || machineId < 0) {
            throw new IllegalArgumentException("machineId can't be greater than MAX_MACHINE_NUM or less than 0");
        }
        this.machineId = machineId;
    }
    
    /**
     * 生成下一个ID
     * @return
     */
    public synchronized long nextId() {
        return snowflake.nextId();
    }
    
    /**
     * 生成下一个ID（字符串形式）
     * @return
     */
    public synchronized String nextIdStr() {
        return snowflake.nextIdStr();
    }
}