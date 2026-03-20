package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.ChiTietHoaDonBO;
import bo.GioHangBO;
import bo.HoaDonBO;
import model.GioHang;
import model.KhachHang;

/**
 * Servlet implementation class DatHangController
 */
@WebServlet("/DatHangController")
public class DatHangController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DatHangController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession();
			GioHangBO gh = (GioHangBO) session.getAttribute("gh"); 
			KhachHang kh = (KhachHang) session.getAttribute("kh");
			
			request.setAttribute("gh", gh);
			request.setAttribute("kh", kh);
			request.getRequestDispatcher("dathang.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        try {
        	HttpSession session = request.getSession();

            // ===== LẤY GIỎ HÀNG =====
            GioHangBO gh = (GioHangBO) session.getAttribute("gh");
            if (gh == null || gh.getGioHang().isEmpty()) {
                response.sendRedirect("HienThiGioController");
                return;
            }

            // ===== THÔNG TIN NGƯỜI NHẬN =====
            String tenKhach = request.getParameter("tenKhach");
            String diaChi = request.getParameter("diaChi");
            String soDienThoai = request.getParameter("soDienThoai");

            // ===== HÌNH THỨC THANH TOÁN =====
            String payment = request.getParameter("payment"); // COD | BANK

            // ===== KHÁCH HÀNG (CÓ / KHÔNG LOGIN) =====
            Integer maKhachHang = null;
            KhachHang kh = (KhachHang) session.getAttribute("kh");
            if (kh != null) {
                maKhachHang = (int) kh.getMaKhachHang();
            }

            // ===== TÍNH TIỀN =====
            long tongTienHang = gh.tongTienTrongGio();
            int phiShip = (kh != null) ? 0 : 20000;
            long tongThanhToan = tongTienHang + phiShip;

            // ===== XÁC ĐỊNH TRẠNG THÁI =====
            String trangThai;
            if ("COD".equals(payment.trim())) {
                trangThai = "CHO_XAC_NHAN";
            } else {
                trangThai = "CHO_THANH_TOAN";
            }

            HoaDonBO hoaDonBo = new HoaDonBO();

            long maHoaDon = hoaDonBo.themHoaDon(maKhachHang, tenKhach, diaChi, soDienThoai, tongThanhToan, trangThai, payment);

            if (maHoaDon == 0) {
                // insert thất bại
                response.sendRedirect("HienThiGioController?error=Đặt hàng không thành công");
                return;
            }

            // ===== LƯU CHI TIẾT HÓA ĐƠN =====
            ChiTietHoaDonBO ctBo = new ChiTietHoaDonBO();

            for (GioHang item : gh.getGioHang()) {
                ctBo.themChiTietHoaDon(item.getMaMon(), maHoaDon, item.getSoLuong(), item.getGia(), item.getTenMon());
            }
            
            session.setAttribute("maHoaDon", maHoaDon);

            // ===== XÓA GIỎ HÀNG =====
            session.removeAttribute("gh");

            // ===== ĐIỀU HƯỚNG =====
            if ("COD".equals(payment)) {
                // COD → về lịch sử mua
                response.sendRedirect("LichSuMuaController?maHoaDon=" + maHoaDon);
            } else {
                // BANK → sang trang QR
                response.sendRedirect("ThanhToanQRController?maHoaDon=" + maHoaDon);
            }
        
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
