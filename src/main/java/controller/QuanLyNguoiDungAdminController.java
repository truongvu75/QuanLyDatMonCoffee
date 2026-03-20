package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.NguoiDungBO;
import model.NguoiDung;

/**
 * Servlet implementation class QuanLyNguoiDungAdminController
 */
@WebServlet("/QuanLyNguoiDungAdminController")
public class QuanLyNguoiDungAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuanLyNguoiDungAdminController() {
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
			NguoiDungBO bo = new NguoiDungBO();
			ArrayList<NguoiDung> ds = bo.getAllNguoiDung();

            request.setAttribute("dsNguoiDung", ds);
            request.getRequestDispatcher("quanlynguoidung.jsp").forward(request, response);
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
