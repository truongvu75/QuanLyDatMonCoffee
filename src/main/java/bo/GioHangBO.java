package bo;

import java.util.ArrayList;

import model.GioHang;

public class GioHangBO {
	private ArrayList<GioHang> ds = new ArrayList<GioHang>();
	
	public ArrayList<GioHang> getGioHang(){
		return ds;
	}
	
	//Them hang vao gio
	public void themHangVaoGio(long maMon, String tenMon, long sl, long gia, String anh) throws Exception{
		for(GioHang gh : ds) {
			if(gh.getMaMon() == maMon) {
				gh.setSoLuong(gh.getSoLuong() + sl);
				long thanhTien = gh.getGia() * gh.getSoLuong();
				gh.setThanhTien(thanhTien);
				return;
			}
		}
		ds.add(new GioHang(maMon, tenMon, sl, gia, anh));
	}
	
	public int tongHangTrongGio() {
		return ds.size();
	}
	
	public void xoaHangKhoiGio(long maMon) {
		for(GioHang gh : ds) {
			if(gh.getMaMon() == maMon) {
				ds.remove(gh);
				return;
			}
		}
	}
	
	public long tongTienTrongGio() {
		long tt = 0;
		for(GioHang gh : ds) 
			tt += gh.getThanhTien();
		
		return tt;
	}
}
