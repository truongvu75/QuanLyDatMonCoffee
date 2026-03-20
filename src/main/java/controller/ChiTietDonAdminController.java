package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.ChiTietHoaDonBO;
import model.ChiTietHoaDon;

/**
 * Servlet implementation class ChiTietDonAdminController
 */
@WebServlet("/ChiTietDonAdminController")
public class ChiTietDonAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChiTietDonAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		long mahd = Long.parseLong(request.getParameter("maHoaDon"));
		try {
			ChiTietHoaDonBO ctbo = new ChiTietHoaDonBO();
			ArrayList<ChiTietHoaDon> ds = ctbo.getChiTietHDByMaHD(mahd);
			
			request.setAttribute("ds", ds);
			request.getRequestDispatcher("chitietdonhangadmin.jsp").forward(request, response);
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
