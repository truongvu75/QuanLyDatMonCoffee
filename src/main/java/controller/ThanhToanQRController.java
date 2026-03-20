package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.HoaDonBO;
import model.HoaDon;

/**
 * Servlet implementation class ThanhToanQRController
 */
@WebServlet("/ThanhToanQRController")
public class ThanhToanQRController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThanhToanQRController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String maHoaDonStr = request.getParameter("maHoaDon");

        try {
        	if (maHoaDonStr == null) {
                response.sendRedirect("HienThiGioController?error=Lỗi thao tác");
                return;
            }

            int maHoaDon = Integer.parseInt(maHoaDonStr);

            HoaDonBO hoaDonBO = new HoaDonBO();
            HoaDon hoaDon = hoaDonBO.getHoaDonById(maHoaDon);

            if (hoaDon == null) {
                request.getRequestDispatcher("HienThiGioController?error=Không tìm thấy hóa đơn").forward(request, response);
                return;
            }

            request.setAttribute("hoaDon", hoaDon);
            request.getRequestDispatcher("thanhtoanqr.jsp").forward(request, response);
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
