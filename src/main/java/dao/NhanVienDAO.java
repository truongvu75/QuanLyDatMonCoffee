package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import ketnoidb.KetNoiDB;
import model.NhanVien;

public class NhanVienDAO {
	
	public NhanVien getNVByMaTK(long maTK) throws Exception {

	    String sql = "SELECT * FROM NhanVien WHERE MaTaiKhoan = ?";

	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();

	    PreparedStatement ps = kn.cn.prepareStatement(sql);
	    ps.setLong(1, maTK);

	    ResultSet rs = ps.executeQuery();

	    NhanVien nv = null;

	    if (rs.next()) {
	        long maNhanVien = rs.getLong("MaNhanVien");
	        String hoTen = rs.getNString("HoTen");
	        String soDT = rs.getString("SoDT");
	        long maTaiKhoan = rs.getLong("MaTaiKhoan");

	        nv = new NhanVien(maNhanVien, hoTen, soDT, maTaiKhoan);
	    }

	    rs.close();
	    ps.close();
	    kn.cn.close();

	    return nv;
	}
	
	public int themNhanVien(NhanVien nv) throws Exception{
	    int result = 0;
	    KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
        String sql = "INSERT INTO NhanVien (MaTaiKhoan, HoTen, SoDT) VALUES (?, ?, ?)";
        PreparedStatement ps = kn.cn.prepareStatement(sql);

        ps.setLong(1, nv.getMaTaiKhoan());
        ps.setString(2, nv.getHoTen());
        ps.setString(3, nv.getSodt());

        result = ps.executeUpdate();
        kn.cn.close();


	    return result;
	}


}
