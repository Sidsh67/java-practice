package com.spark.apache.config;

import org.apache.spark.sql.SparkSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SparksConfigurations {

	@Bean
	public SparkSession sparkSession() {
		
		return SparkSession.builder()
				.appName("SprintBootSparkapp")
				.config("spark.ui.enabled", "false")
				.master("local[*]")
				.config("spark.executor.memory", "2g")
				.config("spark.driver.memory", "1g")

				.getOrCreate();
		
	}
}
