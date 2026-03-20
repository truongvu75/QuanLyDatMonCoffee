package bo;

import dao.NhanVienDAO;
import model.NhanVien;

public class NhanVienBO {
	NhanVienDAO nvdao = new NhanVienDAO();
	public NhanVien getNVByMaTK(long maTK) throws Exception {
		return nvdao.getNVByMaTK(maTK);
	}
	
	public int themNhanVien(NhanVien nv) throws Exception{
		return nvdao.themNhanVien(nv);
	}
}
