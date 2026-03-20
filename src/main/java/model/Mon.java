package model;

public class Mon {
	private long maMon;
	private String tenMon;
	private long gia;
	private String moTa;
	private String anh;
	private long maLoai;
	private boolean trangThai;
	
	public Mon() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Mon(long maMon, String tenMon, long gia, String moTa, String anh, long maLoai, boolean trangThai) {
		super();
		this.maMon = maMon;
		this.tenMon = tenMon;
		this.gia = gia;
		this.moTa = moTa;
		this.anh = anh;
		this.maLoai = maLoai;
		this.trangThai = trangThai;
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

	public long getGia() {
		return gia;
	}

	public void setGia(long gia) {
		this.gia = gia;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public String getAnh() {
		return anh;
	}

	public void setAnh(String anh) {
		this.anh = anh;
	}

	public long getMaLoai() {
		return maLoai;
	}

	public void setMaLoai(long maLoai) {
		this.maLoai = maLoai;
	}

	public boolean isTrangThai() {
		return trangThai;
	}

	public void setTrangThai(boolean trangThai) {
		this.trangThai = trangThai;
	}
	
	
}
