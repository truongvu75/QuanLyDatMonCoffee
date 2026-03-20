package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoidb.KetNoiDB;
import model.LoaiMon;

public class LoaiMonDAO {
	public ArrayList<LoaiMon> getALLLoaiMon() throws Exception{
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
		ArrayList<LoaiMon> ds = new ArrayList<LoaiMon>();
		String sql = "SELECT * FROM LoaiMon";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		
		while(rs.next()) {
			long maLoai = rs.getLong("MaLoai");
			String tenLoai = rs.getNString("TenLoai");
			
			ds.add(new LoaiMon(maLoai, tenLoai));
		}
		rs.close();
		kn.cn.close();
		
		return ds;
	}
	
	 // kiểm tra loại đã tồn tại chưa
    public boolean kiemTraTenLoaiTonTai(String tenLoai) throws Exception {
        KetNoiDB kn= new KetNoiDB();
        kn.KetNoiDB();
        String sql = "SELECT * FROM LoaiMon WHERE TenLoai = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, tenLoai);

        ResultSet rs = cmd.executeQuery();
        boolean kq = rs.next();

        rs.close();
        kn.cn.close();
        return kq;
    }
    
    // thêm loại mới
    public boolean themLoai(String tenLoai) throws Exception {
    	KetNoiDB kn= new KetNoiDB();
        kn.KetNoiDB();
        String sql = "INSERT INTO LoaiMon(tenLoai) VALUES (?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);

        cmd.setString(1, tenLoai);
        int kq = cmd.executeUpdate();

        kn.cn.close();
        return kq > 0;
    }
    
    public LoaiMon getLoaiById(long maLoai) throws Exception {
    	KetNoiDB kn= new KetNoiDB();
        kn.KetNoiDB();
        
        String sql = "SELECT * FROM LoaiMon WHERE MaLoai = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, maLoai);

        ResultSet rs = cmd.executeQuery();
        LoaiMon loai = null;

        if (rs.next()) {
            loai = new LoaiMon(rs.getLong("MaLoai"), rs.getString("TenLoai"));
        }

        rs.close();
        kn.cn.close();
        
        return loai;
    }

    public boolean suaLoai(long maLoai, String tenLoai) throws Exception {
    	KetNoiDB kn= new KetNoiDB();
        kn.KetNoiDB();
        
        String sql = "UPDATE LoaiMon SET TenLoai = ? WHERE MaLoai = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);

        cmd.setString(1, tenLoai);
        cmd.setLong(2, maLoai);

        int kq = cmd.executeUpdate();
        kn.cn.close();
        
        return kq > 0;
    }

}
