package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.LoaiMonBO;

/**
 * Servlet implementation class ThemLoaiAdminController
 */
@WebServlet("/ThemLoaiAdminController")
public class ThemLoaiAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThemLoaiAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		request.getRequestDispatcher("themloai.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		try {
			String tenLoai = request.getParameter("tenLoai");
			LoaiMonBO lbo = new LoaiMonBO();
			
			if(lbo.kiemTraLoaiTonTai(tenLoai)) {
				request.setAttribute("error", "Tên loại đã tồn tại!");
                request.getRequestDispatcher("themloai.jsp").forward(request, response);
                return;
			}
			
			boolean kq = lbo.themLoai(tenLoai);
			
			if(!kq) {
				 request.setAttribute("error", "Thêm loại thất bại!");
	                request.getRequestDispatcher("themloai.jsp").forward(request, response);
	                return;
			}
			
			request.setAttribute("msg", "Thêm loại thành công!");
            request.getRequestDispatcher("QuanLyLoaiAdminController").forward(request, response);
		} catch (Exception e) {
			request.setAttribute("error", "Lỗi: " + e.getMessage());
            request.getRequestDispatcher("themloai.jsp").forward(request, response);
		}
	}

}
