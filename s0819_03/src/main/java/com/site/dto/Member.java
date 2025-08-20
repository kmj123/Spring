package com.site.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data	// Getter,Setter
@Builder			// 구분생성자
@AllArgsConstructor	// 전체생성자
@NoArgsConstructor	// 기본생성자
public class Member {
	
	private String id;
	private String pw;
	private String name;
	private String phone;
	private String gender;
	private String hobby;
	private String[] hobbys;
	
}
