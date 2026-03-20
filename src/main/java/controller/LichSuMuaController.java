package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.ChiTietHoaDonBO;
import bo.HoaDonBO;
import dao.HoaDonDAO;
import model.ChiTietHoaDon;
import model.HoaDon;
import model.KhachHang;

/**
 * Servlet implementation class LichSuMuaController
 */
@WebServlet("/LichSuMuaController")
public class LichSuMuaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LichSuMuaController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession(false);

	        HoaDonBO hoaDonBo = new HoaDonBO();
	        ChiTietHoaDonBO ctBo = new ChiTietHoaDonBO();


	        if (session != null && session.getAttribute("kh") != null) {

            KhachHang kh = (KhachHang) session.getAttribute("kh");

            ArrayList<HoaDon> dsHoaDon = hoaDonBo.getHoaDonByMaKhachHang(kh.getMaKhachHang());

            request.setAttribute("dsHoaDon", dsHoaDon);
            request.getRequestDispatcher("lichsumua.jsp").forward(request, response);
            return;
	        }


	        // Có mã hóa đơn trong session (vừa đặt xong)
	        if (session != null && session.getAttribute("maHoaDon") != null) {

	            long maHoaDon = (long) session.getAttribute("maHoaDon");

	            HoaDon hoaDon = hoaDonBo.getHoaDonById(maHoaDon);
//	            ArrayList<ChiTietHoaDon> dsCT = ctBo.getChiTietHDByMaHD(maHoaDon);

	            if (hoaDon != null) {
	                request.setAttribute("hoaDon", hoaDon);
//	                request.setAttribute("dsCT", dsCT);
	                request.getRequestDispatcher("lichsumua.jsp").forward(request, response);
	                return;
	            }
	        }
	        
	        if(request.getParameter("maHoaDon") != null && request.getParameter("soDienThoai") != null) {
	        	long mahd = Long.parseLong(request.getParameter("maHoaDon"));
	        	String sodt = request.getParameter("soDienThoai");
	        	HoaDon hoaDon = hoaDonBo.getHoaDonByMaHDAndSDT(mahd, sodt);

	            if (hoaDon != null) {
	                request.setAttribute("hoaDon", hoaDon);
	                request.getRequestDispatcher("lichsumua.jsp").forward(request, response);
	                return;
	            }else {
	            	request.setAttribute("error", "Không tìm thấy đơn hàng. Vui lòng kiểm tra lại!");
	            	request.getRequestDispatcher("lichsumua.jsp").forward(request, response);
	            }
	        }

	        // =============================
	        // KHÔNG CÓ GÌ → NHẬP MÃ ĐƠN
	        // =============================
	        request.getRequestDispatcher("timdon.jsp").forward(request, response);
	    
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
