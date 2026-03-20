package model;

import java.util.Date;

public class HoaDon {
	private long maHoaDon;
	private Date ngayLap;
	private long maKhachHang;
	private String trangThai;
	private long tongTien;
	private String diaChiGiao;
	private long maNhanVien;
	private String tenKhachHang;
	private String soDTGiao;
	private String hinhThucThanhToan;

	public HoaDon() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HoaDon(long maHoaDon, Date ngayLap, long maKhachHang, String trangThai, long tongTien, String diaChiGiao,
			long maNhanVien, String tenKhachHang, String sodt, String hinhThucTT) {
		super();
		this.maHoaDon = maHoaDon;
		this.ngayLap = ngayLap;
		this.maKhachHang = maKhachHang;
		this.trangThai = trangThai;
		this.tongTien = tongTien;
		this.diaChiGiao = diaChiGiao;
		this.maNhanVien = maNhanVien;
		this.tenKhachHang = tenKhachHang;
		this.soDTGiao = sodt;
		this.hinhThucThanhToan = hinhThucTT;
	}

	public long getMaHoaDon() {
		return maHoaDon;
	}

	public void setMaHoaDon(long maHoaDon) {
		this.maHoaDon = maHoaDon;
	}

	public Date getNgayLap() {
		return ngayLap;
	}

	public void setNgayLap(Date ngayLap) {
		this.ngayLap = ngayLap;
	}

	public long getMaKhachHang() {
		return maKhachHang;
	}

	public void setMaKhachHang(long maKhachHang) {
		this.maKhachHang = maKhachHang;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	public long getTongTien() {
		return tongTien;
	}

	public void setTongTien(long tongTien) {
		this.tongTien = tongTien;
	}

	public String getDiaChiGiao() {
		return diaChiGiao;
	}

	public void setDiaChiGiao(String diaChiGiao) {
		this.diaChiGiao = diaChiGiao;
	}

	public long getMaNhanVien() {
		return maNhanVien;
	}

	public void setMaNhanVien(long maNhanVien) {
		this.maNhanVien = maNhanVien;
	}

	public String getSoDTGiao() {
		return soDTGiao;
	}

	public void setSoDTGiao(String soDTGiao) {
		this.soDTGiao = soDTGiao;
	}

	public String getTenKhachHang() {
		return tenKhachHang;
	}

	public void setTenKhachHang(String tenKhachHang) {
		this.tenKhachHang = tenKhachHang;
	}

	public String getHinhThucThanhToan() {
		return hinhThucThanhToan;
	}

	public void setHinhThucThanhToan(String hinhThucThanhToan) {
		this.hinhThucThanhToan = hinhThucThanhToan;
	}
}
