package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import ketnoidb.KetNoiDB;
import model.KhachHang;
import model.NhanVien;
import model.TaiKhoan;

public class TaiKhoanDAO {
	
	public ArrayList<TaiKhoan> getAllTaiKhoan() throws Exception {
		ArrayList<TaiKhoan> ds = new ArrayList<TaiKhoan>();
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();

		String sql = "SELECT * FROM TaiKhoan";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();

		while (rs.next()) {
			long matk = rs.getLong("MaTaiKhoan");
			String username = rs.getString("Username");
			String password = rs.getString("Password");
			String role = rs.getString("Role");

			ds.add(new TaiKhoan(matk, username, password, role));
		}
		rs.close();
		kn.cn.close();

		return ds;
	}

	public TaiKhoan login(String username, String password) throws Exception {
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		String sql = "SELECT * FROM TaiKhoan WHERE Username = ? AND Password = ?";

		PreparedStatement ps = kn.cn.prepareStatement(sql);

		ps.setString(1, username);
		ps.setString(2, password);

		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			TaiKhoan tk = new TaiKhoan();
			tk.setMaTaiKhoan(rs.getLong("MaTaiKhoan"));
			tk.setUsername(rs.getString("Username"));
			tk.setRole(rs.getString("Role"));
			return tk;
		}

		return null;
	}

	public TaiKhoan getById(int id) throws Exception {
		String sql = "SELECT * FROM TaiKhoan WHERE id = ?";
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		PreparedStatement ps = kn.cn.prepareStatement(sql);

		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			return new TaiKhoan(rs.getInt("MaTaiKhoan"), rs.getString("Username"), rs.getString("Password"),
					rs.getString("Role"));
		}

		return null;
	}

	public boolean ThemTaiKhoan(TaiKhoan tk) throws Exception {
		String sql = "INSERT INTO TaiKhoan(username, password, role) VALUES (?, ?, ?)";
		KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		PreparedStatement ps = kn.cn.prepareStatement(sql);

		ps.setString(1, tk.getUsername());
		ps.setString(2, tk.getPassword());
		ps.setString(3, tk.getRole());

		return ps.executeUpdate() > 0;

	}

	public boolean checkUsernameExists(String username) throws Exception{
	    String sql = "SELECT COUNT(*) FROM TaiKhoan WHERE Username = ?";
	    KetNoiDB kn = new KetNoiDB();
	    kn.KetNoiDB();
        PreparedStatement ps = kn.cn.prepareStatement(sql);

        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0; // nếu số lượng > 0 nghĩa là đã tồn tại
        }

	    return false;
	}

	
	public long themTaiKhoanReturnId(TaiKhoan tk) throws Exception{
	    long id = -1;
	    KetNoiDB kn = new KetNoiDB();
		kn.KetNoiDB();
		
        String sql = "INSERT INTO TaiKhoan (Username, Password, Role) VALUES (?, ?, ?)";
        
        PreparedStatement ps = kn.cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, tk.getUsername());
        ps.setString(2, tk.getPassword());
        ps.setString(3, tk.getRole());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            id = rs.getLong(1); // lấy ID vừa insert
        }

        kn.cn.close();

        return id;
	}


}
