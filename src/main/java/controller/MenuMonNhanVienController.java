package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.LoaiMonBO;
import bo.MonBO;
import model.Mon;

/**
 * Servlet implementation class MenuMonNhanVienController
 */
@WebServlet("/MenuMonNhanVienController")
public class MenuMonNhanVienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MenuMonNhanVienController() {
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

		if (!"NHANVIEN".equals(role)) {
		    response.sendRedirect("DangNhapController");
		    return;
		}

		try {
			LoaiMonBO lbo = new LoaiMonBO();
			request.setAttribute("dsLoai", lbo.getALLLoaiMon());
			
			MonBO mbo = new MonBO();
			ArrayList<Mon> ds = mbo.getAllMon();
			
			if(request.getParameter("idLoai") != null) ds = mbo.getAllMonByMaLoai(Long.parseLong(request.getParameter("idLoai")));
			
			request.setAttribute("dsMon", ds);
			
			request.getRequestDispatcher("menumonnhanvien.jsp").forward(request, response);
		} catch (Exception e) {
			// TODO Auto-generated catch block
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
