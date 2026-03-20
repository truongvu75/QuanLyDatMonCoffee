package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.LoaiMonBO;
import bo.MonBO;
import model.Mon;

/**
 * Servlet implementation class MenuController
 */
@WebServlet("/MenuController")
public class MenuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MenuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			LoaiMonBO lbo = new LoaiMonBO();
			request.setAttribute("dsLoai", lbo.getALLLoaiMon());
			
			MonBO mbo = new MonBO();
			ArrayList<Mon> ds = mbo.getAllMon();
			String key = request.getParameter("key");
			
			if(request.getParameter("idLoai") != null) ds = mbo.getAllMonByMaLoai(Long.parseLong(request.getParameter("idLoai")));
			else if(key != null) ds = mbo.getAllMonByKey(key);
			
			request.setAttribute("dsMon", ds);
			
			request.getRequestDispatcher("trangchuMenu.jsp").forward(request, response);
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
