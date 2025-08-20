package com.site.controller;

import java.lang.reflect.Member;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.site.service.MService;
import com.site.service.MServiceImpl;

@Controller
public class MController {
	@Autowired MService mService;

	@GetMapping("member/mList02")
	public String mList(Model model) {
		List<Member> list = mService.selectAll();
		model.addAttribute("list",list);
		
		return "member/mList02";
	}
}
