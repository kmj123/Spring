package com.site.service;

import org.springframework.stereotype.Service;

import com.site.dto.Member;

@Service
public class MServiceImpl2 {
	
	// 변수종류 - 클래스 변수(객체 선언 없이), 인스턴스 변수(객체선언 후 사용), 지역변수
	// 메소드 종류 - 클래스 메소드, 인스턴스 메소드
	public Member selectOne() {
		// member 정보가 있음
		Member member = new Member("bbb", "2222", "유관순", "010-2222-2222", "여자", "수영,독서,조깅");
		return member;
	}
}
