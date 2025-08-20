package com.site.Service;

import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MServiceImpl implements MService {
	
	static List<Member> list = new ArrayList<>();
	{
		list.add(new Member("aaa", "1111", "홍길동", "010-1111-1111", "남자", "게임,골프"));
		list.add(new Member("bbb", "2222", "유관순", "010-2222-2222", "여자", "수영,독서,조깅"));
		list.add(new Member("ccc", "333", "이순신", "010-3333-3333", "남자", "게임,조깅"));
	}
	
	public Member selectOne() {
		return list.get(0);
	}

	public List<Member> selectAll() {
		return list;
	}

	@Override
	public Member insertOne() {
		// TODO Auto-generated method stub
		return null;
	}


	
}
