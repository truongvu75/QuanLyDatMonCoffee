package model;

public class TaiKhoan {
	private long maTaiKhoan;
	private String username;
	private String password;
	private String role;
	
	public TaiKhoan() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TaiKhoan(long maTaiKhoan, String username, String password, String role) {
		super();
		this.maTaiKhoan = maTaiKhoan;
		this.username = username;
		this.password = password;
		this.role = role;
	}

	public long getMaTaiKhoan() {
		return maTaiKhoan;
	}

	public void setMaTaiKhoan(long maTaiKhoan) {
		this.maTaiKhoan = maTaiKhoan;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	
}
