package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class BetaStrategy implements Strategy {

    @Override
    public StrategyEnum getStrategyName() {
        return StrategyEnum.BETA;
    }
    
    @Override
    public String execute() {
        return "BetaStrategy";
    }
}


