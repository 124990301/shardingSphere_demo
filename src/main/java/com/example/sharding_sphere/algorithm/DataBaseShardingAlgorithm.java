package com.example.sharding_sphere.algorithm;

import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collection;
import java.util.Properties;

public final class DataBaseShardingAlgorithm implements StandardShardingAlgorithm<Integer> {
    private static final Logger logger = LoggerFactory.getLogger(DataBaseShardingAlgorithm.class);

    private Properties props = new Properties();

    @Override
    public void init(final Properties props) {
        this.props = props;
    }

    @Override
    public String doSharding(final Collection<String> collection, final PreciseShardingValue<Integer> shardingValue) {
        Integer classNo = shardingValue.getValue();
        int dbSize = collection.size();
        for (String each : collection) {
            Integer dbIndex =  classNo%dbSize;
            if (each.endsWith(String.valueOf(dbIndex))) {
                return each;
            }
        }
        return null;
    }

    @Override
    public Collection<String> doSharding(final Collection<String> availableTargetNames, final RangeShardingValue<Integer> shardingValue) {
        // 对于范围查询，返回所有可能的目标
        logger.info("Range sharding, returning all available targets: {}", availableTargetNames);
        return availableTargetNames;
    }

    @Override
    public Properties getProps() {
        return props;
    }
}