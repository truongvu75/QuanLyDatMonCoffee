package model;

public class DoanhThuNgay {
	private int ngay;
	private long thuNhap;
	
	public DoanhThuNgay() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DoanhThuNgay(int ngay, long thuNhap) {
		super();
		this.ngay = ngay;
		this.thuNhap = thuNhap;
	}

	public int getNgay() {
		return ngay;
	}

	public void setNgay(int ngay) {
		this.ngay = ngay;
	}

	public long getThuNhap() {
		return thuNhap;
	}

	public void setThuNhap(long thuNhap) {
		this.thuNhap = thuNhap;
	}
	
	
}
