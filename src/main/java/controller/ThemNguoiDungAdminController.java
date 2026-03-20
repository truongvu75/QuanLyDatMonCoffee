package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.KhachHangBO;
import bo.NhanVienBO;
import bo.TaiKhoanBO;
import model.KhachHang;
import model.NhanVien;
import model.TaiKhoan;

/**
 * Servlet implementation class ThemNguoiDungController
 */
@WebServlet("/ThemNguoiDungAdminController")
public class ThemNguoiDungAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThemNguoiDungAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        request.getRequestDispatcher("themnguoidung.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

			    request.setCharacterEncoding("UTF-8");
			    response.setCharacterEncoding("UTF-8");

			    TaiKhoanBO tkBO = new TaiKhoanBO();

			    String username = request.getParameter("username");
			    String password = request.getParameter("password");
			    String role = request.getParameter("role");

			    // B1: Kiểm tra username có tồn tại không
			    if (tkBO.usernameExists(username)) {
			    	request.setAttribute("error", "Tên đăng nhập đã tồn tại!");
			    	// Chuyển về lại trang JSP thêm người dùng
			    	request.getRequestDispatcher("themnguoidung.jsp").forward(request, response);
			        return;
			    }

			    // B2: Thêm tài khoản
			    long maTaiKhoan = tkBO.themTaiKhoanReturnId(new TaiKhoan(0, username, password, role));
			    if (maTaiKhoan == 0) {
			    	request.setAttribute("error", "Lỗi khi tạo tài khoản!");
			    	request.getRequestDispatcher("themnguoidung.jsp").forward(request, response);
			        return;
			    }

			    NhanVienBO nvBO = new NhanVienBO();
			    KhachHangBO khBO = new KhachHangBO();
			    if ("NHANVIEN".equals(role)) {
			        String tenNV = request.getParameter("tenNV");
			        String sodt = request.getParameter("soDienThoai");

			        nvBO.themNhanVien(new NhanVien(0, tenNV, sodt, maTaiKhoan));

			    } else if ("KHACHHANG".equals(role)) {
			        String tenKH = request.getParameter("tenKH");
			        String soDienThoai = request.getParameter("soDienThoaiKH");
			        String diaChi = request.getParameter("diaChiKH");
			        String mail = request.getParameter("email");
			        khBO.themKhachHang(new KhachHang(0, tenKH, diaChi, soDienThoai, mail, maTaiKhoan));
			    }

			 // Sau khi insert DB thành công
			    HttpSession session = request.getSession();
			    session.setAttribute("msg", "Thêm người dùng thành công!");
			    response.sendRedirect("QuanLyNguoiDungAdminController");	

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
