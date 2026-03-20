package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import ketnoidb.KetNoiDB;
import model.HoaDon;

public class HoaDonDAO {
	
	public ArrayList<HoaDon> getAllHoaDonHomNay() throws Exception{
		ArrayList<HoaDon> ds = new ArrayList<HoaDon>();
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		String sql = "SELECT * FROM HoaDon WHERE NgayLap = CAST(GETDATE() AS DATE) ORDER BY NgayLap DESC";
		PreparedStatement ps = kn.cn.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			long maHoaDon = rs.getLong("MaHoaDon");
			Date ngayLap = new Date(rs.getDate("NgayLap").getTime());
			long maKhachHang = rs.getLong("MaKhachHang");
			String trangThai = rs.getString("TrangThai");
			long tongTien = rs.getLong("TongTien");
			String diaChiGiao = rs.getNString("DiaChiGiao");
			long maNhanVien = rs.getLong("MaNhanVien");
			String tenKhachHang = rs.getNString("TenKhachHang");
			String soDTGiao = rs.getString("SoDTGiao");
			String hinhThuctt = rs.getString("HinhThucThanhToan");
			
			ds.add(new HoaDon(maHoaDon, ngayLap, maKhachHang, trangThai, tongTien, diaChiGiao, maNhanVien, tenKhachHang, soDTGiao, hinhThuctt));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	
	}
	
	public ArrayList<HoaDon> getHoaDonByMaKhachHang(long makh) throws Exception{
		ArrayList<HoaDon> ds = new ArrayList<HoaDon>();
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		String sql = "SELECT * FROM HoaDon WHERE MaKhachHang = ? ORDER BY NgayLap DESC";
		PreparedStatement ps = kn.cn.prepareStatement(sql);
		ps.setLong(1, makh);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			long maHoaDon = rs.getLong("MaHoaDon");
			Date ngayLap = new Date(rs.getDate("NgayLap").getTime());
			long maKhachHang = rs.getLong("MaKhachHang");
			String trangThai = rs.getString("TrangThai");
			long tongTien = rs.getLong("TongTien");
			String diaChiGiao = rs.getNString("DiaChiGiao");
			long maNhanVien = rs.getLong("MaNhanVien");
			String tenKhachHang = rs.getNString("TenKhachHang");
			String soDTGiao = rs.getString("SoDTGiao");
			String hinhThuctt = rs.getString("HinhThucThanhToan");
			
			ds.add(new HoaDon(maHoaDon, ngayLap, maKhachHang, trangThai, tongTien, diaChiGiao, maNhanVien, tenKhachHang, soDTGiao, hinhThuctt));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	}
	public int themHoaDon(Integer maKH, String tenKH, String diaChiGiao, String sodt, long tongTien, String trangThai, String hinhthuctt) throws Exception{
		int maHD = 0;
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		String sql = "INSERT INTO HoaDon(NgayLap, MaKhachHang, TrangThai, TongTien, DiaChiGiao, SoDTGiao, TenKhachHang, HinhThucThanhToan) VALUES(GETDATE(), ?, ?, ?, ?, ?, ?, ?)";
		PreparedStatement ps = kn.cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
		
		if(maKH != null) {
			ps.setInt(1, maKH);
		}else {
			ps.setNull(1, Types.INTEGER); //Set makh = null;
		}
		
		ps.setString(2, trangThai);
		ps.setLong(3, tongTien);
		ps.setString(4, diaChiGiao);
		ps.setString(5, sodt);
		ps.setString(6, tenKH);
		ps.setString(7, hinhthuctt);
		
		ps.executeUpdate();
		//Lay mahd vua insert
		ResultSet rs = ps.getGeneratedKeys();
		if(rs.next()) {
			maHD = rs.getInt(1);
		}
		
		return maHD;
	}
	
	public HoaDon getHoaDonById(long maHoaDon) throws Exception{
	    HoaDon hd = null;

	    String sql = "SELECT MaHoaDon, MaKhachHang, TenKhachHang, DiaChiGiao, SoDTGiao, TongTien, TrangThai, NgayLap, HinhThucThanhToan FROM HoaDon WHERE MaHoaDon = ?";	
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
	    PreparedStatement ps = kn.cn.prepareStatement(sql);

	    ps.setLong(1, maHoaDon);

	    ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            hd = new HoaDon();

            hd.setMaHoaDon(rs.getLong("MaHoaDon"));

            // MaKhachHang có thể NULL
            long mkh = rs.getLong("MaKhachHang");
            if (rs.wasNull()) {
                hd.setMaKhachHang(0);
            } else {
                hd.setMaKhachHang(mkh);
            }

            hd.setTenKhachHang(rs.getNString("TenKhachHang"));
            hd.setDiaChiGiao(rs.getString("DiaChiGiao"));
            hd.setSoDTGiao(rs.getString("SoDTGiao"));
            hd.setTongTien(rs.getLong("TongTien"));
            hd.setTrangThai(rs.getString("TrangThai"));
            hd.setNgayLap(new Date(rs.getDate("NgayLap").getTime()));
            hd.setHinhThucThanhToan(rs.getString("HinhThucThanhToan"));
        }
        return hd;
	}
	
	public HoaDon getHoaDonByMaHDAndSDT(long maHoaDon, String soDT) throws Exception{
		 HoaDon hd = null;

	    String sql = "SELECT MaHoaDon, MaKhachHang, TenKhachHang, DiaChiGiao, SoDTGiao, TongTien, TrangThai, NgayLap, HinhThucThanhToan FROM HoaDon WHERE MaHoaDon = ? AND SoDTGiao = ?";	
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
	    PreparedStatement ps = kn.cn.prepareStatement(sql);

	    ps.setLong(1, maHoaDon);
	    ps.setString(2, soDT);

	    ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            hd = new HoaDon();

            hd.setMaHoaDon(rs.getLong("MaHoaDon"));

            // MaKhachHang có thể NULL
            long mkh = rs.getLong("MaKhachHang");
            if (rs.wasNull()) {
                hd.setMaKhachHang(0);
            } else {
                hd.setMaKhachHang(mkh);
            }

            hd.setTenKhachHang(rs.getNString("TenKhachHang"));
            hd.setDiaChiGiao(rs.getString("DiaChiGiao"));
            hd.setSoDTGiao(rs.getString("SoDTGiao"));
            hd.setTongTien(rs.getLong("TongTien"));
            hd.setTrangThai(rs.getString("TrangThai"));
            hd.setNgayLap(new Date(rs.getDate("NgayLap").getTime()));
            hd.setHinhThucThanhToan(rs.getString("HinhThucThanhToan"));
        }
        return hd;
	}
	
	public int updateTrangThai(long maHoaDon, String trangThai, long maNhanVien) throws Exception {
	    String sql = "UPDATE HoaDon SET TrangThai = ?, MaNhanVien = ? WHERE MaHoaDon = ?";

	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
        PreparedStatement ps = kn.cn.prepareStatement(sql);

        ps.setString(1, trangThai);
        ps.setLong(2, maNhanVien);
        ps.setLong(3, maHoaDon);
        int kq = ps.executeUpdate();

	    return kq;
	}
	
	public ArrayList<HoaDon> getAllHoaDon() throws Exception{
		ArrayList<HoaDon> ds = new ArrayList<HoaDon>();
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		String sql = "SELECT * FROM HoaDon ORDER BY NgayLap DESC";
		PreparedStatement ps = kn.cn.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			long maHoaDon = rs.getLong("MaHoaDon");
			Date ngayLap = new Date(rs.getDate("NgayLap").getTime());
			long maKhachHang = rs.getLong("MaKhachHang");
			String trangThai = rs.getString("TrangThai");
			long tongTien = rs.getLong("TongTien");
			String diaChiGiao = rs.getNString("DiaChiGiao");
			long maNhanVien = rs.getLong("MaNhanVien");
			String tenKhachHang = rs.getNString("TenKhachHang");
			String soDTGiao = rs.getString("SoDTGiao");
			String hinhThuctt = rs.getString("HinhThucThanhToan");
			
			ds.add(new HoaDon(maHoaDon, ngayLap, maKhachHang, trangThai, tongTien, diaChiGiao, maNhanVien, tenKhachHang, soDTGiao, hinhThuctt));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	
	}
}
