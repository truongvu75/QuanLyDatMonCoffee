package bo;

import java.util.ArrayList;

import dao.MonDAO;
import model.Mon;

public class MonBO {
	MonDAO mdao = new MonDAO();
	ArrayList<Mon> ds;
	
	public ArrayList<Mon> getAllMon() throws Exception{
		ds = mdao.getAllMon();
		return ds;
	}
	
	public ArrayList<Mon> getProductsByPage(int page, int pageSize) throws Exception{
		return mdao.getProductsByPage(page, pageSize);
	}
	
	public int getTotalProducts() throws Exception{
		return mdao.getTotalProducts();
	}
	
	public Mon getMonByMaMon(long maMon) throws Exception {
		return mdao.getMonByMaMon(maMon);
	}
	
	public ArrayList<Mon> getAllMonByMaLoai(long maloai) throws Exception{
		ArrayList<Mon> dsTam = new ArrayList<Mon>();
		for(Mon m : ds) {
			if(m.getMaLoai() == maloai) dsTam.add(m);
		}
		
		return dsTam;
	}
	
	public ArrayList<Mon> getAllMonByKey(String key) throws Exception{
		ArrayList<Mon> dsTam = new ArrayList<Mon>();
		for(Mon m : ds) 
			if(m.getTenMon().trim().toLowerCase().contains(key.trim().toLowerCase())) 
				dsTam.add(m);
		return dsTam;
	}
	
	public boolean themMon(Mon m) throws Exception {
        return mdao.themMon(m);
    }

    public boolean suaMon(Mon m) throws Exception {
        return mdao.suaMon(m);
    }

    public int xoaMon(long maMon) throws Exception {
        return mdao.xoaMon(maMon);
    }
    
    public boolean kiemTraMonTonTai(String tenMon) throws Exception{
    	return mdao.kiemTraMonTonTai(tenMon);
    }
}
