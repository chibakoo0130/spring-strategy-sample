package com.example.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StrategyFactory {

    private final Map<StrategyEnum, Strategy> strategieMap = new HashMap<>();

    @Autowired
    public StrategyFactory(Set<Strategy> strategySet) {
        createStrategies(strategySet);
    }

    private void createStrategies(Set<Strategy> strategySet) {
        strategySet.forEach(strategy -> strategieMap.put(strategy.getStrategyName(), strategy));
    }

    public Strategy getStrategy(StrategyEnum strategyEnum) {
        return strategieMap.get(strategyEnum);
    }
}
