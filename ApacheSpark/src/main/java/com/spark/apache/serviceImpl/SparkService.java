package com.spark.apache.serviceImpl;

import java.util.*;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.springframework.stereotype.Service;

@Service
public class SparkService {

	private final SparkSession spark;

	public SparkService(SparkSession spark) {
		this.spark = spark;
	}

	// Load raw data from the database table "doctor"
	public Dataset<Row> loadDataFromDatabase() {
		String jdbcUrl = "jdbc:postgresql://localhost:5432/company_employee";
		String table = "doctor";

		Properties prop = new Properties();
		prop.put("user", "postgres");
		prop.put("password", "postgres");

		return spark.read().jdbc(jdbcUrl, table, prop);
	}

	// Print the raw data to console like SELECT * FROM doctor;
	public void printRawData() {
		Dataset<Row> dataSet = loadDataFromDatabase();
		dataSet.show(); // Prints 20 rows by default
	}

	public List<Map<String, Object>> getRawData() {
		Dataset<Row> dataSet = loadDataFromDatabase();
		List<Row> rows = dataSet.collectAsList();

		List<Map<String, Object>> result = new ArrayList<>();
		for (Row row : rows) {
			Map<String, Object> map = new HashMap<>();
			for (String col : dataSet.columns()) {
				map.put(col, row.getAs(col));
			}
			result.add(map);
		}
		return result;
	}

	// Existing method to analyze data (groupBy employee count)
	public Dataset<Row> analyzeData() {
		Dataset<Row> dataSet = loadDataFromDatabase();
		return dataSet.groupBy("Employee").count();
	}
}
