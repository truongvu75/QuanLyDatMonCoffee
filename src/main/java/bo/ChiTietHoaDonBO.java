package bo;

import java.util.ArrayList;

import dao.ChiTietHoaDonDAO;
import model.ChiTietHoaDon;

public class ChiTietHoaDonBO {
	ChiTietHoaDonDAO ctDao = new ChiTietHoaDonDAO();
	
	public void themChiTietHoaDon(long maMon, long maHoaDon, long soLuong, long gia, String tenMon) throws Exception{
		ctDao.themChiTietHoaDon(maMon, maHoaDon, soLuong, gia, tenMon);
	}
	
	public ArrayList<ChiTietHoaDon> getChiTietHDByMaHD(long maHoaDon) throws Exception{
		return ctDao.getChiTietHDByMaHD(maHoaDon);
	}
	
	public ArrayList<ChiTietHoaDon> getAllChiTietHD() throws Exception{
		return ctDao.getAllChiTietHD();
	}
}
