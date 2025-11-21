package com.spark.apache.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spark.apache.serviceImpl.SparkService;

@RestController
@RequestMapping("/api/spark")
public class SparkController {
	 @Autowired
	    private SparkService sparkService;

//	    @GetMapping("/analyze")
//	    public List<Map<String, Object>> analyze() {
//	       sparkService.printRawData();
//
//	        return null;
//	    }

	@GetMapping("/analyze")
	public List<Map<String, Object>> analyze() {
		return sparkService.getRawData(); // returns as JSON
	}

}
