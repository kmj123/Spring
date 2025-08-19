package com.site.Controller;
import com.site.service.MemberServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.site.dto.BoardDto;
import com.site.service.BoardService;


@Controller
@RequestMapping("/board")
public class BoardController {

    private final MemberServiceImpl memberServiceImpl;
	
	@Autowired BoardService boardService;

    BoardController(MemberServiceImpl memberServiceImpl) {
        this.memberServiceImpl = memberServiceImpl;
    }
	
	@GetMapping("/list")
	public String board(Model model) {
		// db에서 가져와야 하는 내용 - 게시글 전체가져오기(ArrayList<BoardDto>) - ArrayList 타입 = Object
		// 제너릭: 객체 중에서 가져오고 싶은 특정 타입을 가져오기 위해 사용/ 형변환을 하지않아도 된다
		
		
		return "board/list";
	}

	@GetMapping("/view")
	public String view(Model model) {
		// db에서 가져와야하는 내용 - 게시글 1개(BoardDto)
		BoardDto boardDto = boardService.selectOne();
		// jsp 데이터 전송
		model.addAttribute("boardDto",boardDto);
		
		return "board/view";
	}
}
