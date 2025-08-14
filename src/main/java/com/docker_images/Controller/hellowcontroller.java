package com.docker_images.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class hellowcontroller {
	@GetMapping("/message")
	public String hellocontroller() {
		return "hello";
	}

}




	


