package model;

public class NguoiDung {

    private long id;           // MaKhachHang hoặc MaNhanVien
    private String hoTen;
    private String diaChi;     // chỉ dùng cho khách hàng
    private String soDT;
    private String email;      // chỉ dùng cho khách hàng

    // Tài khoản
    private long maTaiKhoan;
    private String username;
    private String role;       // "KHACHHANG" hoặc "NHANVIEN"

    // Constructor linh hoạt
    public NguoiDung(long id, String hoTen, String diaChi, String soDT, 
                     String email, long maTaiKhoan, String username, String role) {
        this.id = id;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.soDT = soDT;
        this.email = email;
        this.maTaiKhoan = maTaiKhoan;
        this.username = username;
        this.role = role;
    }

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public String getSoDT() {
		return soDT;
	}

	public void setSoDT(String soDT) {
		this.soDT = soDT;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

    
}


