package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.ChiTietHoaDonBO;
import bo.HoaDonBO;
import bo.NhanVienBO;
import model.ChiTietHoaDon;
import model.HoaDon;
import model.NhanVien;
import model.TaiKhoan;

/**
 * Servlet implementation class TrangChuNhanVienController
 */
@WebServlet("/TrangChuNhanVienController")
public class TrangChuNhanVienController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public TrangChuNhanVienController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		try {
			NhanVien nv = (NhanVien) request.getSession().getAttribute("nv");
			
			
			if (nv == null) {
			    response.sendRedirect("DangNhapController");
			    return;
			}
			
			HoaDonBO hdbo = new HoaDonBO();
			
			ArrayList<HoaDon> dsHoaDon = hdbo.getAllHoaDonHomNay();
			request.setAttribute("dsHoaDon", dsHoaDon);

			request.getRequestDispatcher("trangchunhanvien.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		try {
		NhanVien nv = (NhanVien) request.getSession().getAttribute("nv");
		Long maNhanVien = nv.getMaNhanVien();
		System.out.println(maNhanVien);
		
		String action = request.getParameter("action");
		
			if ("capNhatTrangThai".equals(action)) {

				long maHoaDon = Long.parseLong(request.getParameter("maHoaDon"));
				String trangThaiMoi = request.getParameter("trangThai");

				HoaDonBO hoaDonBo = new HoaDonBO();

				// Lấy hóa đơn hiện tại từ DB
				HoaDon hd = hoaDonBo.getHoaDonById(maHoaDon);

				if (hd == null) {
					response.sendRedirect("TrangChuNhanVienController");
					return;
				}

				String trangThaiCu = hd.getTrangThai();

				// Không cho cập nhật nếu đã giao hoặc đã hủy
				if ("DA_GIAO".equals(trangThaiCu) || "DA_HUY".equals(trangThaiCu)) {
					response.sendRedirect("TrangChuNhanVienController");
					return;
				}

				//  CẬP NHẬT TRẠNG THÁI
				boolean ok = hoaDonBo.updateTrangThai(maHoaDon, trangThaiMoi, maNhanVien);
				if (ok) {
					response.sendRedirect("TrangChuNhanVienController?msg=success");
					return;
				} else {
					response.sendRedirect("TrangChuNhanVienController?error=error");
					return;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
