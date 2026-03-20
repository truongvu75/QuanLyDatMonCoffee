package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoidb.KetNoiDB;
import model.ChiTietHoaDon;

public class ChiTietHoaDonDAO {
	
	public ArrayList<ChiTietHoaDon> getAllChiTietHD() throws Exception{
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		ArrayList<ChiTietHoaDon> ds = new ArrayList<>();
		String sql = "SELECT * FROM ChiTietHoaDon";
		
		PreparedStatement ps = kn.cn.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			long maChiTiet = rs.getLong("MaChiTiet");
			long maMon = rs.getLong("MaMon");
			long maHoaDon = rs.getLong("MaHoaDon");
			long soLuong = rs.getLong("SoLuong");
			long gia = rs.getLong("Gia");
			String tenMon = rs.getNString("TenMon");
			
			ds.add(new ChiTietHoaDon(maChiTiet, maMon, maHoaDon, soLuong, gia, tenMon));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	}
	public void themChiTietHoaDon(long maMon, long maHoaDon, long soLuong, long gia, String tenMon) throws Exception{
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		String sql = "INSERT INTO ChiTietHoaDon(MaMon, MaHoaDon, SoLuong, Gia, TenMon) VALUES(?, ?, ?, ?, ?)";
		
		PreparedStatement ps = kn.cn.prepareStatement(sql);
		ps.setLong(1, maMon);
		ps.setLong(2, maHoaDon);
		ps.setLong(3, soLuong);
		ps.setLong(4, gia);
		ps.setString(5, tenMon);
		
		ps.executeUpdate();
	}
	
	public ArrayList<ChiTietHoaDon> getChiTietHDByMaHD(long maHoaDon) throws Exception{
	    ArrayList<ChiTietHoaDon> list = new ArrayList<>();

	    String sql = "SELECT * FROM ChiTietHoaDon WHERE MaHoaDon = ?";

	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
	    PreparedStatement ps = kn.cn.prepareStatement(sql);

        ps.setLong(1, maHoaDon);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            ChiTietHoaDon ct = new ChiTietHoaDon();
            
            ct.setMaChiTiet(rs.getLong("MaChiTiet"));
            ct.setMaHoaDon(rs.getInt("MaHoaDon"));
            ct.setMaMon(rs.getInt("MaMon"));
            ct.setTenMon(rs.getString("TenMon"));
            ct.setSoLuong(rs.getInt("SoLuong"));
            ct.setGia(rs.getLong("Gia"));
            
            list.add(ct);
        }

	    return list;
	}

}
