
public class User implements IUser{
	
	private int no = 1;
	private String id;
	private String pw;
	
	User(){}

	public User(String id, String pw) {
		super();
		this.id = id;
		this.pw = pw;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPw() {
		return pw;
	}

	public void setPw(String pw) {
		this.pw = pw;
	}

	@Override
	public void getNo() {
		System.out.println("번호: "+no);
		
	}
	
	
	
	
	
}
