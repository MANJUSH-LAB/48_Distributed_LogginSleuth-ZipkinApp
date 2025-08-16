package com.mkorg.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {

	Logger logger = LoggerFactory.getLogger(WelcomeRestController.class);
	@GetMapping(value = "/welcome")
	public String WelcomeMesg() {
		
		logger.info("----------getWelcomeMsg() execution started--------");
		
		String Msg = "WelcomeMesg...Client-1 MK.ORG.................!";
		
		logger.info("----------getWelcomeMsg() execution ended--------");

		return Msg;
	}

}
