package com.site.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.site.dto.Board;
import com.site.service.BService;

@Controller
public class BController {
	@Autowired BService bService;

	@GetMapping("/board/blist")
	public String blist(Model model) {
		List<Board> list = bService.BoardList();
		model.addAttribute("list",list);
		
		return "board/blist";
	}
}
