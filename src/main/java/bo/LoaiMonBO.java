package bo;

import java.util.ArrayList;

import dao.LoaiMonDAO;
import model.LoaiMon;

public class LoaiMonBO {
	LoaiMonDAO lmdao = new LoaiMonDAO();
	
	public ArrayList<LoaiMon> getALLLoaiMon() throws Exception{
		return lmdao.getALLLoaiMon();
	}
	
	public boolean kiemTraLoaiTonTai(String tenLoai) throws Exception {
        return lmdao.kiemTraTenLoaiTonTai(tenLoai.trim());
    }

    public boolean themLoai(String tenLoai) throws Exception {
        return lmdao.themLoai(tenLoai.trim());
    }
    
    public LoaiMon getLoaiById(long maLoai) throws Exception {
        return lmdao.getLoaiById(maLoai);
    }

    public boolean suaLoai(long maLoai, String tenLoai) throws Exception {
        return lmdao.suaLoai(maLoai, tenLoai.trim());
    }

    public boolean kiemTraTrungTenKhiSua(long maLoai, String tenLoai) throws Exception {
        ArrayList<LoaiMon> ds = lmdao.getALLLoaiMon();

        for (LoaiMon l : ds) {
            if (l.getTenLoai().equalsIgnoreCase(tenLoai.trim()) && l.getMaLoai() != maLoai) {
                return true; // đã tồn tại nhưng KHÔNG phải là loại hiện tại
            }
        }
        return false;
    }

}
