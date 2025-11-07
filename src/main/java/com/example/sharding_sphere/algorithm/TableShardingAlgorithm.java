package com.example.sharding_sphere.algorithm;

import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collection;
import java.util.Properties;

public final class TableShardingAlgorithm implements StandardShardingAlgorithm<Integer> {
    private static final Logger logger = LoggerFactory.getLogger(TableShardingAlgorithm.class);

    private Properties props = new Properties();

    @Override
    public void init(final Properties props) {
        this.props = props;
    }

    @Override
    public String doSharding(final Collection<String> collection, final PreciseShardingValue<Integer> shardingValue) {
        Integer studentId = shardingValue.getValue();
        int tableSize = collection.size();
        Integer tableIndex = studentId % tableSize;
        
        logger.info("StudentId: {}, TableSize: {}, TableIndex: {}", studentId, tableSize, tableIndex);
        
        for (String each : collection) {
            logger.info("Available table: {}", each);
            if (each.endsWith(String.valueOf(tableIndex))) {
                logger.info("Selected table: {}", each);
                return each;
            }
        }
        
        // 如果没有找到精确匹配，选择第一个作为默认值
        String defaultTable = collection.iterator().next();
        logger.warn("No exact match found, using default table: {}", defaultTable);
        return defaultTable;
    }

    @Override
    public Collection<String> doSharding(final Collection<String> availableTargetNames, final RangeShardingValue<Integer> shardingValue) {
        // 对于范围查询，返回所有可能的目标
        logger.info("Range sharding, returning all available targets: {}", availableTargetNames);
        return availableTargetNames;
    }

    @Override
    public String getType() {
        return "STUDENT_ID_HASH";
    }

    @Override
    public Properties getProps() {
        return props;
    }
}