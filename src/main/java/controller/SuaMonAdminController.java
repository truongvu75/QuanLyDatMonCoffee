package controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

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
import model.Mon;

/**
 * Servlet implementation class SuaMonAdminController
 */
@WebServlet("/SuaMonAdminController")
public class SuaMonAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SuaMonAdminController() {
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

		try {
			long maMon = Long.parseLong(request.getParameter("maMon"));

			MonBO mbo = new MonBO();
			Mon mon = mbo.getMonByMaMon(maMon);

			LoaiMonBO lm = new LoaiMonBO();
			request.setAttribute("dsLoai", lm.getALLLoaiMon());
			request.setAttribute("mon", mon);

			request.getRequestDispatcher("suamon.jsp").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Không thể tải dữ liệu món!");
			request.getRequestDispatcher("QuanLyMonAdminController").forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		if (!ServletFileUpload.isMultipartContent(request)) {
			request.setAttribute("error", "Form chưa hỗ trợ upload!");
			request.getRequestDispatcher("QuanLyMonAdminController").forward(request, response);
			return;
		}

		try {
			String uploadPath = request.getServletContext().getRealPath("/images");
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists())
				uploadDir.mkdirs();

			DiskFileItemFactory factory = new DiskFileItemFactory();
			ServletFileUpload upload = new ServletFileUpload(factory);

			long maMon = 0;
			String tenMon = "";
			long gia = 0;
			String moTa = "";
			long maLoai = 0;
			boolean trangThai = true;
			String anhcu = "";
			String anhmoi = "";
			FileItem fileItem = null;

			List<FileItem> items = upload.parseRequest(request);

			for (FileItem item : items) {

				if (item.isFormField()) {

					String field = item.getFieldName();
					String value = item.getString("UTF-8");

					switch (field) {
					case "maMon":
						maMon = Long.parseLong(value);
						break;
					case "tenMon":
						tenMon = value;
						break;
					case "gia":
						gia = Long.parseLong(value);
						break;
					case "moTa":
						moTa = value;
						break;
					case "maLoai":
						maLoai = Long.parseLong(value);
						break;
					case "anhcu":
						anhcu = value;
						break;
					case "trangThai":
						trangThai = value.equals("true");
						break;
					}

				} else {
					if (item.getName() != null && !item.getName().isEmpty()) {
						fileItem = item;
						anhmoi = new File(item.getName()).getName();
					}
				}
			}

			String finalImage = anhmoi.isEmpty() ? anhcu : anhmoi;

			MonBO mbo = new MonBO();
			boolean kq = mbo.suaMon(new Mon(maMon, tenMon, gia, moTa, finalImage, maLoai, trangThai));

			if (!kq) {
				request.setAttribute("error", "Không thể cập nhật món!");
				doGet(request, response);
				return;
			}

			if (fileItem != null) {
				String filePath = uploadPath + File.separator + anhmoi;
				File newFile = new File(filePath);
				fileItem.write(newFile);
				System.out.println("Đã lưu ảnh mới: " + filePath);
			}

			request.setAttribute("msg", "Cập nhật món thành công!");
			request.getRequestDispatcher("QuanLyMonAdminController").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Lỗi xử lý: " + e.getMessage());
			request.getRequestDispatcher("QuanLyMonAdminController").forward(request, response);
		}

	}

}
