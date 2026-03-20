package bo;

import java.util.ArrayList;

import dao.NguoiDungDAO;
import model.NguoiDung;

public class NguoiDungBO {
	NguoiDungDAO dao = new NguoiDungDAO();
	
	public ArrayList<NguoiDung> getAllNguoiDung() throws Exception {
		return dao.getAllNguoiDung();
	}
}
