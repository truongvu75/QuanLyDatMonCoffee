package bo;

import java.util.ArrayList;

import dao.HoaDonDAO;
import model.HoaDon;

public class HoaDonBO {
	HoaDonDAO hd = new HoaDonDAO();
	
	public int themHoaDon(Integer maKH, String tenKH, String diaChiGiao, String sodt, long tongTien, String trangThai, String hinhthuctt) throws Exception{
		return hd.themHoaDon(maKH, tenKH, diaChiGiao, sodt, tongTien, trangThai, hinhthuctt);
	}
	
	public HoaDon getHoaDonById(long maHoaDon) throws Exception{
		return hd.getHoaDonById(maHoaDon);
	}
	
	public HoaDon getHoaDonByMaHDAndSDT(long maHoaDon, String soDT) throws Exception{
		return hd.getHoaDonByMaHDAndSDT(maHoaDon, soDT);
	}
	
	public ArrayList<HoaDon> getAllHoaDonHomNay() throws Exception{
		return hd.getAllHoaDonHomNay();
	}
	
	public ArrayList<HoaDon> getAllHoaDon() throws Exception{
		return hd.getAllHoaDon();
	}
	
	public ArrayList<HoaDon> getHoaDonByMaKhachHang(long makh) throws Exception{
		return hd.getHoaDonByMaKhachHang(makh);
	}
	
	public boolean updateTrangThai(long maHoaDon, String trangThai, long manv) throws Exception {
		int kq = hd.updateTrangThai(maHoaDon, trangThai, manv);
		
		return kq > 0;
	}
}
