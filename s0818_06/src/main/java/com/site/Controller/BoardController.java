package com.site.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.site.dto.BoardDto;
import com.site.service.BoardService;
import com.site.service.MemberServiceImpl;

@Controller
@RequestMapping("/board")
public class BoardController {
	
	private final MemberServiceImpl memberServiceImpl;

	@Autowired BoardService boardService;
	
	BoardController(MemberServiceImpl memberServiceImpl){
		this.memberServiceImpl = memberServiceImpl;
	}
	
	@GetMapping("/list")
	public String list(Model model) {
		return "board/list";
	}

	
	@GetMapping("/view")
	public String view(Model model) {
		BoardDto boardDto = boardService.selectOne();
		
		model.addAttribute("boardDto",boardDto);
		
		return "board/view";
	}
}
