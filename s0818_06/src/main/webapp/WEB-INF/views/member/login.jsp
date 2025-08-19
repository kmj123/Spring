<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>로그인 페이지</title>
	</head>
	<body>
	<h2>로그인 페이지</h2>
	<form action = "/member/login" method="post">
		<label>아이디</label>
		<input type="text" name="id"><br>
		<label>비밀번호</label>
		<input type="text" name="pw"><br>
		<input type="submit" name="전송하기"><br>
	</form>
	<a href="/">메인페이지 이동</a>
	</body>
</html>