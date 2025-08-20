package com.site.Controller;

import java.lang.reflect.Member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.site.Service.MService;

@Controller
public class MController {

	@GetMapping("/member/mList")
	public String mList() {
		return "member/mList";
	}
	
	@GetMapping("/member/mView")
	public String mView() {
		
		Member member = MService.selectOne();
		return "member/mView";
	}
}
