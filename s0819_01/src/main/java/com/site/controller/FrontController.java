package com.site.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller	// 객체선언 자동으로 진행
public class FrontController {
	
	//@RequestMapping
	@GetMapping("/")
	public String index() {
		return "index";		// WEB-INF/views/index.jsp
	}

}
