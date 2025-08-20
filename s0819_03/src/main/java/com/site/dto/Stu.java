package com.site.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Stu {
	
	private int no;
	private String name;
	private Integer kor;	// null 허용
	private int eng;	// int -> null 허용하지 않음
	private int math;
	private int total;
	private double avg;

}
