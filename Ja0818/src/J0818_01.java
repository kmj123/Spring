
public class J0818_01 {

	public static void main(String[] args) {
		System.out.println("안녕하세요");
		
//		// 객체 선언
//		User user2 = new User();
//		user2.setId("aaa");
//		System.out.println(user2.getId());
		
		// 다형성 : 부모의 참조 변수로 자손의 객체를 다루는 것
		// 인터페이스 사용시 객체선언 한 부분만 바꾸면 되기때문에
		// 유지보수가 쉽다
		IUser iUser = new User2();
		iUser.getNo();
		
		
	}

}
