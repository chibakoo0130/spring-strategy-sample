package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class AlphaStrategy implements Strategy {

    @Override
    public StrategyEnum getStrategyName() {
        return StrategyEnum.ALPHA;
    }
    @Override
    public String execute() {
        return "AlphaStrategy";
    }
}


