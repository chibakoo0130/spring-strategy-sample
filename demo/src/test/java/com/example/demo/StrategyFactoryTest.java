package com.example.demo;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StrategyFactoryTest {
    
    @Autowired
    private StrategyFactory strategyFactory;
    
    @Test
    public void testStrategyFactory() {
        Strategy strategy = strategyFactory.getStrategy(StrategyEnum.ALPHA);
        Assertions.assertThat(strategy.execute()).isEqualTo("AlphaStrategy");
    }

}
