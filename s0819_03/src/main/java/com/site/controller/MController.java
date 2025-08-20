package com.site.controller;

import java.lang.reflect.Member;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MController {
	
	// 회원가입 페이지
	@GetMapping("member/member")
	public String member() {
		return "member/memberInput";
	}
	
	// 객체 전달 방법 - form name 동일 -> 객체 동일한 변수에 값을 전달
	// 회원가입 저장
	@PostMapping("/member/member")
	public String member(Member member, Model model) {
		
		model.addAttribute("member",member);
		
		return "member/memberResult";
	}
	
	

	
//	
//	// 회원가입 저장
//	@PostMapping("/member/member")
//	public String member(
//			@RequestParam("id") String id,
//			@RequestParam("pw") String pw,
//			@RequestParam("name") String name,
//			@RequestParam("phone") String phone,
//			@RequestParam("gender") String gender,
//			Model model) {
//		
//		model.addAttribute("id",id);
//		model.addAttribute("pw",pw);
//		model.addAttribute("name",name);
//		model.addAttribute("phone",phone);
//		model.addAttribute("gender",gender);
//		
//		return "member/memberResult";
//	}
	
}
