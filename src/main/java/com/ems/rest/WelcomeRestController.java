package com.ems.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dao.GreetFeignClient;

@RestController
public class WelcomeRestController {

	@Autowired
	private GreetFeignClient greetFeignClient;

	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String welcomeMsg = "Welcome to JTC INDIA";
		String greetMsg = greetFeignClient.invokeGreetApi();

		return greetMsg + " , " + welcomeMsg;
	}

}
