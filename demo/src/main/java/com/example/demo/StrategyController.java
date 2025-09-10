package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/strategy")
public class StrategyController {

	private final StrategyFactory strategyFactory;

	public StrategyController(StrategyFactory strategyFactory) {
		this.strategyFactory = strategyFactory;
	}

	@GetMapping("/{type}")
	public String execute(@PathVariable("type") StrategyEnum type) {
		Strategy strategy = strategyFactory.getStrategy(type);
		return strategy != null ? strategy.execute() : "Unknown strategy";
	}
}


