package com.ems.dao;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

//@FeignClient(name="GREETAPI", value = "http://localhost:9091/")
@FeignClient(name="GREETAPI")
public interface GreetFeignClient {
	@GetMapping("/greet")
	public String invokeGreetApi();

}
  