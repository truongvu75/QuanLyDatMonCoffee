package controller;

import java.io.IOException;
import java.time.YearMonth;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.DoanhThuBO;
import model.DoanhThuNgay;

/**
 * Servlet implementation class TrangChuAdminController
 */
@WebServlet("/TrangChuAdminController")
public class TrangChuAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TrangChuAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("role") == null) {
		    response.sendRedirect("DangNhapController");
		    return;
		}

		String role = (String) session.getAttribute("role");

		if (!"ADMIN".equals(role)) {
		    response.sendRedirect("DangNhapController");
		    return;
		}

		
		try {
			DoanhThuBO dtbo = new DoanhThuBO();
			long[] dsDoanhThu = dtbo.getDoanhThuNgayTheoThang();
			long[] dsDoanhThuNam = dtbo.getDoanhThuNam();
			
			int soNgay = YearMonth.now().lengthOfMonth();
			long tongDoanhThuThangNay = dtbo.getTongDoanhThuThang();
			long tongDoanhThuNamNay = dtbo.getTongDoanhThuNam();
			
			request.setAttribute("tongDTThang", tongDoanhThuThangNay);
			request.setAttribute("tongDTNam", tongDoanhThuNamNay);
			request.setAttribute("ngayTrongThang", soNgay);
			request.setAttribute("doanhThuThang", dsDoanhThu);
			request.setAttribute("doanhThuNam", dsDoanhThuNam);
			request.getRequestDispatcher("trangchuAdmin.jsp").forward(request, response);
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
