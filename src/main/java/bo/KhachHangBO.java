package bo;

import dao.KhachHangDAO;
import model.KhachHang;

public class KhachHangBO {
	KhachHangDAO kh = new KhachHangDAO();
	
	public KhachHang getKhachHangByTK(long matk) throws Exception{
		return kh.getKhachHangByTK(matk);
	}
	
	public boolean themKhachHang(KhachHang KH) throws Exception{
		return kh.themKhachHang(KH) > 0;
	}
}
