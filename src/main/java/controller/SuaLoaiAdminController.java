package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.LoaiMonBO;
import model.LoaiMon;

/**
 * Servlet implementation class SuaLoaiAdminController
 */
@WebServlet("/SuaLoaiAdminController")
public class SuaLoaiAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SuaLoaiAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
            long maLoai = Long.parseLong(request.getParameter("maLoai"));
            LoaiMonBO lbo = new LoaiMonBO();

            LoaiMon loai = lbo.getLoaiById(maLoai);
            request.setAttribute("loai", loai);

            request.getRequestDispatcher("sualoai.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", "Lỗi tải dữ liệu: " + e.getMessage());
            request.getRequestDispatcher("QuanLyLoaiAdminController").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
            request.setCharacterEncoding("UTF-8");

            long maLoai = Long.parseLong(request.getParameter("maLoai"));
            String tenLoai = request.getParameter("tenLoai").trim();

            LoaiMonBO lbo = new LoaiMonBO();

            // kiểm tra trùng tên
            if (lbo.kiemTraTrungTenKhiSua(maLoai, tenLoai)) {
                request.setAttribute("error", "Tên loại đã tồn tại!");
                
                // load lại dữ liệu cũ
                LoaiMon loai = lbo.getLoaiById(maLoai);
                request.setAttribute("loai", loai);

                request.getRequestDispatcher("sualoai.jsp").forward(request, response);
                return;
            }

            boolean kq = lbo.suaLoai(maLoai, tenLoai);

            if (!kq) {
                request.setAttribute("error", "Không thể cập nhật loại!");
                
                // nạp lại dữ liệu
                LoaiMon loai = lbo.getLoaiById(maLoai);
                request.setAttribute("loai", loai);

                request.getRequestDispatcher("sualoai.jsp").forward(request, response);
                return;
            }

            request.setAttribute("msg", "Cập nhật loại thành công!");
            request.getRequestDispatcher("QuanLyLoaiAdminController").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", "Lỗi xử lý: " + e.getMessage());
            request.getRequestDispatcher("QuanLyLoaiAdminController").forward(request, response);
        }
	}

}
