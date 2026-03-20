package model;

public class NhanVien {
	private long maNhanVien;
	private String hoTen;
	private String sodt;
	private long maTaiKhoan;
	
	public NhanVien() {
		super();
		// TODO Auto-generated constructor stub
	}

	public NhanVien(long maNhanVien, String hoTen, String sodt, long maTaiKhoan) {
		super();
		this.maNhanVien = maNhanVien;
		this.hoTen = hoTen;
		this.sodt = sodt;
		this.maTaiKhoan = maTaiKhoan;
	}

	public long getMaNhanVien() {
		return maNhanVien;
	}

	public void setMaNhanVien(long maNhanVien) {
		this.maNhanVien = maNhanVien;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getSodt() {
		return sodt;
	}

	public void setSodt(String sodt) {
		this.sodt = sodt;
	}

	public long getMaTaiKhoan() {
		return maTaiKhoan;
	}

	public void setMaTaiKhoan(long maTaiKhoan) {
		this.maTaiKhoan = maTaiKhoan;
	}
	
	
}
