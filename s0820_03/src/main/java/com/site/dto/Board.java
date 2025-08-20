package com.site.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Board {

	private int bno;
	private String btitle;
	private String id;
	private Date bdate;
	private int bhit;
}
