package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoidb.KetNoiDB;
import model.Mon;

public class MonDAO {
	
	public ArrayList<Mon> getAllMon() throws Exception{
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		ArrayList<Mon> ds = new ArrayList<Mon>();
		
		String sql = "SELECT * FROM Mon";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		
		while(rs.next()) {
			long maMon = rs.getLong("MaMon");
			String tenMon = rs.getNString("TenMon");
			long gia = rs.getLong("Gia");
			String moTa = rs.getNString("MoTa");
			String anh = rs.getString("Anh");
			long maLoai = rs.getLong("MaLoai");
			boolean trangThai = rs.getBoolean("TrangThai");
			
			ds.add(new Mon(maMon, tenMon, gia, moTa, anh, maLoai, trangThai));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	}
	
	public ArrayList<Mon> getProductsByPage(int page, int pageSize) throws Exception{

	    ArrayList<Mon> list = new ArrayList<>();

	    String sql = "SELECT MaMon, TenMon, MoTa, Gia, MaLoai, Anh, TrangThai FROM Mon ORDER BY MaMon OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

	   	KetNoiDB kn = new KetNoiDB();    
	   	kn.KetNoiDB();
	    PreparedStatement ps = kn.cn.prepareStatement(sql);

        int offset = (page - 1) * pageSize;

        ps.setInt(1, offset);
        ps.setInt(2, pageSize);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
	            Mon p = new Mon(rs.getLong("MaMon"), rs.getString("TenMon"), rs.getLong("Gia"), rs.getString("MoTa"), rs.getString("Anh"), rs.getLong("MaLoai"), rs.getBoolean("TrangThai"));
	            list.add(p);
	        }

        rs.close();
        kn.cn.close();
        
	    return list;
	}

		public int getTotalProducts() throws Exception{
	
		    String sql = "SELECT COUNT(*) FROM Mon WHERE TrangThai = 1";
	
		    KetNoiDB kn = new KetNoiDB(); 
		    kn.KetNoiDB();
		    PreparedStatement ps = kn.cn.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery();
	
		        if (rs.next()) {
		            return rs.getInt(1);
		        }
		    return 0;
		}

	
	public Mon getMonByMaMon(long maMon) throws Exception {
	    Mon mon = null;

	    String sql = "SELECT * FROM Mon WHERE maMon = ?";
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
        PreparedStatement ps = kn.cn.prepareStatement(sql);
        ps.setLong(1, maMon);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            mon = new Mon(
                    rs.getLong("MaMon"),
                    rs.getString("TenMon"),
                    rs.getLong("Gia"),
                    rs.getString("MoTa"),
                    rs.getString("Anh"),
                    rs.getLong("MaLoai"),
                    rs.getBoolean("TrangThai")
            );
        }

        rs.close();
        ps.close();
        kn.cn.close();

	    return mon;
	}

	
	public boolean kiemTraMonTonTai(String tenMon) throws Exception {
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();

	    String sql = "SELECT COUNT(*) FROM Mon WHERE TenMon = ?";
	    PreparedStatement ps = kn.cn.prepareStatement(sql);
	    ps.setString(1, tenMon);

	    ResultSet rs = ps.executeQuery();

	    boolean exists = false;
	    if (rs.next()) {
	        exists = rs.getInt(1) > 0; // nếu Count > 0 tức là món đã tồn tại
	    }

	    rs.close();
	    kn.cn.close();

	    return exists;
	}

	
	public boolean themMon(Mon m) throws Exception {
        KetNoiDB kn = new KetNoiDB();
        kn.KetNoiDB();

        String sql = "INSERT INTO Mon(TenMon, Gia, MoTa, Anh, MaLoai, TrangThai) VALUES(?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = kn.cn.prepareStatement(sql);
        
        ps.setString(1, m.getTenMon());
        ps.setLong(2, m.getGia());
        ps.setString(3, m.getMoTa());
        ps.setString(4, m.getAnh());
        ps.setLong(5, m.getMaLoai());
        ps.setBoolean(6, true);

        int kq = ps.executeUpdate();
        kn.cn.close();
        return kq > 0;
    }
	
	public boolean suaMon(Mon m) throws Exception {
        KetNoiDB kn = new KetNoiDB();
        kn.KetNoiDB();

        String sql = "UPDATE Mon SET TenMon=?, Gia=?, MoTa=?, Anh=?, MaLoai=?, TrangThai = ? WHERE maMon=?";
        PreparedStatement ps = kn.cn.prepareStatement(sql);
        ps.setString(1, m.getTenMon());
        ps.setLong(2, m.getGia());
        ps.setString(3, m.getMoTa());
        ps.setString(4, m.getAnh());
        ps.setLong(5, m.getMaLoai());
        ps.setBoolean(6, m.isTrangThai());
        ps.setLong(7, m.getMaMon());
        

        int kq = ps.executeUpdate();
        kn.cn.close();
        return kq > 0;
    }
	
	public int xoaMon(long maMon) throws Exception {
        KetNoiDB kn = new KetNoiDB();
        kn.KetNoiDB();

        String sql = "DELETE FROM Mon WHERE MaMon=?";
        PreparedStatement ps = kn.cn.prepareStatement(sql);
        ps.setLong(1, maMon);

        int kq = ps.executeUpdate();
        kn.cn.close();
        return kq;
    }
	
//	public ArrayList<Mon> getAllMonByMaLoai(long maloai) throws Exception{
//		KetNoiDB kn = new KetNoiDB();
//		kn.KetNoiDB();
//		ArrayList<Mon> ds = new ArrayList<Mon>();
//		
//		String sql = "SELECT Mon.* FROM Mon join LoaiMon on Mon.MaLoai = LoaiMon.MaLoai where LoaiMon.MaLoai = ?";
//		PreparedStatement cmd = kn.cn.prepareStatement(sql);
//		
//		cmd.setLong(1, maloai);
//		ResultSet rs = cmd.executeQuery();
//		
//		while(rs.next()) {
//			long maMon = rs.getLong("MaMon");
//			String tenMon = rs.getNString("TenMon");
//			long gia = rs.getLong("Gia");
//			String moTa = rs.getNString("MoTa");
//			String anh = rs.getString("Anh");
//			long maLoai = rs.getLong("MaLoai");
//			boolean trangThai = rs.getBoolean("TrangThai");
//			
//			ds.add(new Mon(maMon, tenMon, gia, moTa, anh, maLoai, trangThai));
//		}
//		rs.close();
//		kn.cn.close();
//		
//		return ds;
//	}
//	
//	public ArrayList<Mon> getAllMonByKey(String key) throws Exception{
//		KetNoiDB kn = new KetNoiDB();
//		kn.KetNoiDB();
//		ArrayList<Mon> ds = new ArrayList<Mon>();
//		
//		String sql = "SELECT * FROM Mon WHERE TenMon LIKE ?";
//		PreparedStatement cmd = kn.cn.prepareStatement(sql);
//		cmd.setNString(1, "%" + key + "%");
//		ResultSet rs = cmd.executeQuery();
//		
//		while(rs.next()) {
//			long maMon = rs.getLong("MaMon");
//			String tenMon = rs.getNString("TenMon");
//			long gia = rs.getLong("Gia");
//			String moTa = rs.getNString("MoTa");
//			String anh = rs.getString("Anh");
//			long maLoai = rs.getLong("MaLoai");
//			boolean trangThai = rs.getBoolean("TrangThai");
//			
//			ds.add(new Mon(maMon, tenMon, gia, moTa, anh, maLoai, trangThai));
//		}
//		rs.close();
//		kn.cn.close();
//		
//		return ds;
//		
//	}
}
