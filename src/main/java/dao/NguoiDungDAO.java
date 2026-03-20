package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoidb.KetNoiDB;
import model.NguoiDung;

public class NguoiDungDAO {
	
	public ArrayList<NguoiDung> getAllNguoiDung() throws Exception {
	    ArrayList<NguoiDung> ds = new ArrayList<>();
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
	    
	    String sql = "select * from vNguoiDung";
	    PreparedStatement ps = kn.cn.prepareStatement(sql);
	    ResultSet rs = ps.executeQuery();
	    
	    while(rs.next()) {
	    	long id = rs.getLong("ID");           // MaKhachHang hoặc MaNhanVien
	        String hoTen = rs.getNString("HoTen");
	        String diaChi = rs.getNString("DiaChi");     // chỉ dùng cho khách hàng
	        String soDT = rs.getString("SoDT");
	        String email = rs.getString("Email");      // chỉ dùng cho khách hàng

	        // Tài khoản
	        long maTaiKhoan = rs.getLong("MaTaiKhoan");
	        String username = rs.getString("Username");
	        String role = rs.getString("Role"); 
	        
	        ds.add(new NguoiDung(id, hoTen, diaChi, soDT, email, maTaiKhoan, username, role.trim()));
	    }
	    
	    rs.close();
	    return ds;
}
	
	
	
	
}
