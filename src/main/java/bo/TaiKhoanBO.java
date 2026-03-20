package bo;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

import dao.TaiKhoanDAO;
import model.TaiKhoan;

public class TaiKhoanBO {
	TaiKhoanDAO tkdao = new TaiKhoanDAO();
	
	public static String MaHoaMatKhau(String text) throws NoSuchAlgorithmException, UnsupportedEncodingException {
		String enrtext;
		MessageDigest msd = MessageDigest.getInstance("MD5");
		byte[] srctextbyte = text.getBytes("UTF-8");
		byte[] enrtextbyte = msd.digest(srctextbyte);
		BigInteger big = new BigInteger(1, enrtextbyte);
		enrtext = big.toString(16);
		return enrtext;
	}
	
	public ArrayList<TaiKhoan> getAllTaiKhoan() throws Exception {
		return tkdao.getAllTaiKhoan();
	}
	
	public TaiKhoan login(String username, String password) throws Exception {
		String passHash = TaiKhoanBO.MaHoaMatKhau(password);
		if("admin".equals(username.trim().toLowerCase()))
			return tkdao.login(username, password);
		return tkdao.login(username, passHash);
	}
	
	public long themTaiKhoanReturnId(TaiKhoan tk) throws Exception{
		String pass = TaiKhoanBO.MaHoaMatKhau(tk.getPassword());
		tk.setPassword(pass);
		
		return tkdao.themTaiKhoanReturnId(tk);
	}
	
	public boolean usernameExists(String username) throws Exception{
        return tkdao.checkUsernameExists(username);
    }
}
