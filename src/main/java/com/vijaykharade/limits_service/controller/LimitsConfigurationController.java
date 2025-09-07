package com.vijaykharade.limits_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijaykharade.limits_service.bean.LimitsConfiguration;

@RestController
public class LimitsConfigurationController {
	
	@Autowired
	private LimitsConfiguration limits;
	
	@GetMapping("/limits")
	public LimitsConfiguration limits() {
		return new LimitsConfiguration(limits.getMinimum(), limits.getMaximum());
	}

}
