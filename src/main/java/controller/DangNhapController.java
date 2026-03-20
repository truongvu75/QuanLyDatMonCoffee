package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.code.kaptcha.Constants;

import bo.KhachHangBO;
import bo.NhanVienBO;
import bo.TaiKhoanBO;
import model.KhachHang;
import model.NhanVien;
import model.TaiKhoan;

/**
 * Servlet implementation class DangNhapController
 */
@WebServlet("/DangNhapController")
public class DangNhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangNhapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			response.setCharacterEncoding("UTF-8");

			HttpSession session = request.getSession();
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			
			String answer = request.getParameter("answer");
			String captcha = (String) session.getAttribute(Constants.KAPTCHA_SESSION_KEY);
			
			if(username != null && password != null) {
				Integer soLanSai = (Integer) session.getAttribute("soLanSai");
				if(soLanSai == null) {
					soLanSai = 0;
				}
				
				if (soLanSai >= 3) {
				    if (answer == null || captcha == null || !answer.equalsIgnoreCase(captcha)) {

				        // Xóa captcha cũ
				        session.removeAttribute(Constants.KAPTCHA_SESSION_KEY);

				        request.setAttribute("errorCaptcha", "Captcha không đúng");
				        request.setAttribute("username", username);
				        request.setAttribute("showCaptcha", true);

				        request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
				        return;
				    }
				}

				
				//Kiem tra dangnhap
				TaiKhoanBO tkbo = new TaiKhoanBO();
				TaiKhoan tk = tkbo.login(username, password);
				
				
				if(tk != null) {
					session.setAttribute("user", tk);
					session.setMaxInactiveInterval(30 * 60); 
					session.setAttribute("role", tk.getRole().trim());
					session.removeAttribute("soLanSai"); // reset số lần sai
			        session.removeAttribute(Constants.KAPTCHA_SESSION_KEY);
			        
			        System.out.println(tk.getRole().equals("NHANVIEN"));
			        if("ADMIN".equals(tk.getRole().trim())) {
			        	response.sendRedirect("TrangChuAdminController");
			        	return;
			        }else if("NHANVIEN".equals(tk.getRole().trim())) {
			        	NhanVienBO nvbo = new NhanVienBO();
			        	NhanVien nv = nvbo.getNVByMaTK(tk.getMaTaiKhoan());
			        	
			        	session.setAttribute("nv", nv);
			        	response.sendRedirect("TrangChuNhanVienController");
			        	return;
			        }else {
			        	KhachHangBO khbo = new KhachHangBO();
			        	KhachHang kh = khbo.getKhachHangByTK(tk.getMaTaiKhoan()); //get kh 

			        	session.setAttribute("kh", kh);
			        	response.sendRedirect("TrangChuController");
			        	return;
			        }
			        
				}else {
					soLanSai++; 
					session.setAttribute("soLanSai", soLanSai);
					
					request.setAttribute("username", username);
					request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng");
			        request.setAttribute("showCaptcha", soLanSai >= 3);
	
			        request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
				}
			}else {
				request.getRequestDispatcher("dangnhap.jsp").forward(request, response); //chạy lần đầu
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
