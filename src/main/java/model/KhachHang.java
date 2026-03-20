package model;

public class KhachHang {
	private long maKhachHang;
	private String hoTen;
	private String diaChi;
	private String sodt;
	private String email;
	private long maTaiKhoan;
	
	public KhachHang() {
		super();
		// TODO Auto-generated constructor stub
	}

	public KhachHang(long maKhachHang, String hoTen, String diaChi, String sodt, String email, long maTaiKhoan) {
		super();
		this.maKhachHang = maKhachHang;
		this.hoTen = hoTen;
		this.diaChi = diaChi;
		this.sodt = sodt;
		this.email = email;
		this.maTaiKhoan = maTaiKhoan;
	}

	public long getMaKhachHang() {
		return maKhachHang;
	}

	public void setMaKhachHang(long maKhachHang) {
		this.maKhachHang = maKhachHang;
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

	public String getSodt() {
		return sodt;
	}

	public void setSodt(String sodt) {
		this.sodt = sodt;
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
	
	
}
