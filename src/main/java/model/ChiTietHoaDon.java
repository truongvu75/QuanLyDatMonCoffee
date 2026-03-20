package model;

public class ChiTietHoaDon {
	private long maChiTiet;
	private long maMon;
	private long maHoaDon;
	private long soLuong;
	private long gia;
	private String tenMon;

	public ChiTietHoaDon() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ChiTietHoaDon(long maChiTiet, long maMon, long maHoaDon, long soLuong, long gia, String tenMon) {
		super();
		this.maChiTiet = maChiTiet;
		this.maMon = maMon;
		this.maHoaDon = maHoaDon;
		this.soLuong = soLuong;
		this.gia = gia;
		this.setTenMon(tenMon);
	}

	public long getMaChiTiet() {
		return maChiTiet;
	}

	public void setMaChiTiet(long maChiTiet) {
		this.maChiTiet = maChiTiet;
	}

	public long getMaMon() {
		return maMon;
	}

	public void setMaMon(long maMon) {
		this.maMon = maMon;
	}

	public long getMaHoaDon() {
		return maHoaDon;
	}

	public void setMaHoaDon(long maHoaDon) {
		this.maHoaDon = maHoaDon;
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

	public String getTenMon() {
		return tenMon;
	}

	public void setTenMon(String tenMon) {
		this.tenMon = tenMon;
	}

}
