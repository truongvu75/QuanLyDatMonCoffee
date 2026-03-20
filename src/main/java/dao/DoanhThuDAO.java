package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoidb.KetNoiDB;
import model.DoanhThuNgay;
import model.DoanhThuThang;

public class DoanhThuDAO {
	
	public ArrayList<DoanhThuNgay> getDoanhThuNgayTheoThang() throws Exception{
		ArrayList<DoanhThuNgay> ds = new ArrayList<DoanhThuNgay>();
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		String sql = "select * from vDoanhThuNgayTrongThang";
		
		PreparedStatement ps = kn.cn.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			int ngay = rs.getInt("Ngay");
			long thuNhap = rs.getLong("DoanhThu");
			
			ds.add(new DoanhThuNgay(ngay, thuNhap));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	}
	
	public ArrayList<DoanhThuThang> getDoanhThuTheoNam() throws Exception {
	    ArrayList<DoanhThuThang> ds = new ArrayList<>();
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();

	    String sql = "SELECT * FROM vDoanhThuTheoThangTrongNam";
	    PreparedStatement ps = kn.cn.prepareStatement(sql);
	    ResultSet rs = ps.executeQuery();

	    while (rs.next()) {
	        int thang = rs.getInt("Thang");
	        long thuNhap = rs.getLong("DoanhThu");
	        ds.add(new DoanhThuThang(thang, thuNhap));
	    }

	    rs.close();
	    kn.cn.close();

	    return ds;
	}

}
