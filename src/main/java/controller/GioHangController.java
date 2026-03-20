package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.GioHangBO;

/**
 * Servlet implementation class GioHangController
 */
@WebServlet("/GioHangController")
public class GioHangController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GioHangController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try {
			String maMon = request.getParameter("maMon");
			String tenMon = request.getParameter("tenMon");
			long soLuong = Long.parseLong(request.getParameter("soLuong"));
			long gia = Long.parseLong(request.getParameter("gia"));
			String anh = request.getParameter("image");
			
			if(maMon != null && tenMon != null && anh != null) {
				GioHangBO ghBo = null;
				
				HttpSession session = request.getSession();
				if(session.getAttribute("gh") == null) {
					ghBo = new GioHangBO();
					session.setAttribute("gh", ghBo);
				}
				long mMon = Long.parseLong(maMon);
				
				ghBo = (GioHangBO) session.getAttribute("gh"); //Gan gh o session cho gh tam
				ghBo.themHangVaoGio(mMon, tenMon, soLuong, gia, anh);
				
				session.setAttribute("gh", ghBo);
				
				response.sendRedirect("HienThiGioController");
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
