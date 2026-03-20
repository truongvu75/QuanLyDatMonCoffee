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
 * Servlet implementation class SuaXoaHangController
 */
@WebServlet("/SuaXoaHangController")
public class SuaXoaHangController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SuaXoaHangController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		
		try {
			HttpSession session = request.getSession();
			GioHangBO ghBo = (GioHangBO) session.getAttribute("gh");
			String mMon = request.getParameter("id");
			if("update".equals(action.trim().toLowerCase())) {
				long maMon = Long.parseLong(mMon);
				long soluong = Long.parseLong(request.getParameter("soluong"));
				
				if(soluong >= 0) {
					ghBo.themHangVaoGio(maMon, "", soluong, 0, "");
					session.setAttribute("msg", "Cập nhật thành công");
				}else {
					session.setAttribute("error", "Số lượng không được âm");
				}
			}else if("delete".equals(action.trim().toLowerCase())) {
				if(mMon != null) {
					long maMon = Long.parseLong(mMon);
					ghBo.xoaHangKhoiGio(maMon);
					session.setAttribute("msg", "Xóa thành công");
				}
			}
			
			session.setAttribute("gh", ghBo);
			response.sendRedirect("HienThiGioController");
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
