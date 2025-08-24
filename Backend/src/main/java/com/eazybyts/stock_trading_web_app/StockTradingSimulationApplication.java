package com.eazybyts.stock_trading_web_app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockTradingSimulationApplication {
	private static final Logger logger = LoggerFactory.getLogger(StockTradingSimulationApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(StockTradingSimulationApplication.class, args);

		logger.info("Stock-Trading-Simulator-Web-App_Is_Running...");


    }

}
