package model;

public class GioHang {
	private long maMon;
	private String tenMon;
	private long soLuong;
	private long gia;
	private long thanhTien;
	private String anh;

	public GioHang() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GioHang(long maMon, String tenMon, long soLuong, long gia, String anh) {
		super();
		this.maMon = maMon;
		this.tenMon = tenMon;
		this.soLuong = soLuong;
		this.gia = gia;
		this.thanhTien = soLuong * gia;
		this.anh = anh;
	}

	public long getMaMon() {
		return maMon;
	}

	public void setMaMon(long maMon) {
		this.maMon = maMon;
	}

	public String getTenMon() {
		return tenMon;
	}

	public void setTenMon(String tenMon) {
		this.tenMon = tenMon;
	}

	public long getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(long soLuong) {
		this.soLuong = soLuong;
	}

	public long getGia() {
		return gia;
	}

	public void setGia(long gia) {
		this.gia = gia;
	}

	public long getThanhTien() {
		return thanhTien;
	}

	public void setThanhTien(long thanhTien) {
		this.thanhTien = thanhTien;
	}

	public String getAnh() {
		return anh;
	}

	public void setAnh(String anh) {
		this.anh = anh;
	}

}
