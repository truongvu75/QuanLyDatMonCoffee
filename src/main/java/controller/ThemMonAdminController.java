package controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import bo.LoaiMonBO;
import bo.MonBO;
import model.LoaiMon;
import model.Mon;

/**
 * Servlet implementation class ThemMonAdminController
 */
@WebServlet("/ThemMonAdminController")
public class ThemMonAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ThemMonAdminController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		// Lần đầu load form thêm món
		try {
			LoaiMonBO lm = new LoaiMonBO();
			ArrayList<LoaiMon> ds = lm.getALLLoaiMon();
			request.setAttribute("dsLoai", ds);
			request.getRequestDispatcher("themmon.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Kiểm tra request có chứa dữ liệu upload không
		if (!ServletFileUpload.isMultipartContent(request)) {
			request.setAttribute("error", "Form chưa hỗ trợ upload!");
			request.getRequestDispatcher("ThemMonAdminController").forward(request, response);
			return;
		}

		try {
			// Chuẩn bị upload
			String uploadPath = request.getServletContext().getRealPath("/images");
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists())
				uploadDir.mkdirs();

			DiskFileItemFactory factory = new DiskFileItemFactory();
			ServletFileUpload upload = new ServletFileUpload(factory);

			String tenMon = "";
			long gia = 0;
			String moTa = "";
			long loai = 0;
			String fileName = "";
			FileItem fileItem = null;

			List<FileItem> formItems = upload.parseRequest(request);
			for (FileItem item : formItems) { // lay du lieu ve
				if (item.isFormField()) {
					switch (item.getFieldName()) {
					case "tenMon":
						tenMon = item.getString("UTF-8").trim();
						break;
					case "gia":
						gia = Long.parseLong(item.getString());
						break;
					case "moTa":
						moTa = item.getString("UTF-8");
						break;
					case "maLoai":
						loai = Long.parseLong(item.getString());
						break;
					}
				} else {
					// Đây là file upload - nhưng chưa write
					if (!item.getName().equals("")) {
						fileItem = item;
						fileName = new File(item.getName()).getName();
					}
				}
			}

			MonBO mbo = new MonBO();
			if (mbo.kiemTraMonTonTai(tenMon)) {
				LoaiMonBO lm = new LoaiMonBO();
				ArrayList<LoaiMon> ds = lm.getALLLoaiMon();
				request.setAttribute("dsLoai", ds);

				request.setAttribute("error", "Món đã tồn tại! Không thể thêm.");
				request.getRequestDispatcher("themmon.jsp").forward(request, response);
				return;
			}

			// -----------------------------------------
			Mon mon = new Mon(0, tenMon, gia, moTa, fileName, loai, true);
			boolean kq = mbo.themMon(mon);

			if (!kq) {
				LoaiMonBO lm = new LoaiMonBO();
				ArrayList<LoaiMon> ds = lm.getALLLoaiMon();

				request.setAttribute("dsLoai", ds);
				request.setAttribute("error", "Lỗi khi thêm món vào CSDL!");
				request.getRequestDispatcher("themmon.jsp").forward(request, response);
				return;
			}

			if (fileItem != null) { // lưu ảnh
				String filePath = uploadPath + File.separator + fileName;
				File storeFile = new File(filePath);
				fileItem.write(storeFile);

				System.out.println("Ảnh đã lưu tại: " + filePath);
			}

			request.setAttribute("msg", "Thêm món thành công!");
			request.getRequestDispatcher("QuanLyMonAdminController").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
			LoaiMonBO lm = new LoaiMonBO();
			ArrayList<LoaiMon> ds;
			try {
				ds = lm.getALLLoaiMon();
				request.setAttribute("dsLoai", ds);
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			request.getRequestDispatcher("themmon.jsp").forward(request, response);
		}
	}
}
