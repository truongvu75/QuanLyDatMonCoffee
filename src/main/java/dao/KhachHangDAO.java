package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import ketnoidb.KetNoiDB;
import model.KhachHang;

public class KhachHangDAO {
	
	public KhachHang getKhachHangByTK(long matk) throws Exception{
		String sql = "SELECT * FROM KhachHang WHERE MaTaiKhoan = ?";

	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();

	    PreparedStatement ps = kn.cn.prepareStatement(sql);
	    ps.setLong(1, matk);

	    ResultSet rs = ps.executeQuery();

	    KhachHang kh = null;

	    if (rs.next()) {
	    	long maKhachHang = rs.getLong("MaKhachHang");
			String hoTen = rs.getNString("HoTen");
			String diaChi = rs.getNString("DiaChi");
			String SoDT = rs.getString("SoDT");
			String email = rs.getString("Email");
			long maTaiKhoan = rs.getLong("MaTaiKhoan");

	        kh = new KhachHang(maKhachHang, hoTen, diaChi, SoDT, email, maTaiKhoan);
	    }

	    rs.close();
	    ps.close();
	    kn.cn.close();

	    return kh;
	}
	
	public int themKhachHang(KhachHang kh) throws Exception{
	    int result = 0;
	    KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
	      
		String sql = "INSERT INTO KhachHang (MaTaiKhoan, HoTen, SoDT, DiaChi, Email) VALUES (?, ?, ?, ?, ?)";
	        PreparedStatement ps = kn.cn.prepareStatement(sql);

	        ps.setLong(1, kh.getMaTaiKhoan());
	        ps.setString(2, kh.getHoTen());
	        ps.setString(3, kh.getSodt());
	        ps.setString(4, kh.getDiaChi());
	        ps.setString(5, kh.getEmail());

	        result = ps.executeUpdate();
	        kn.cn.close();

	    return result;
	}

}
