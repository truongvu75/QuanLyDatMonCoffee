package bo;

import java.time.YearMonth;
import java.util.ArrayList;

import dao.DoanhThuDAO;
import model.DoanhThuNgay;
import model.DoanhThuThang;

public class DoanhThuBO {
	DoanhThuDAO dt = new DoanhThuDAO();

	public long[] getDoanhThuNgayTheoThang() throws Exception {
		int soNgay = YearMonth.now().lengthOfMonth(); // số ngày trong tháng hiện tại
		long[] doanhThu = new long[soNgay + 1]; // index từ 1..31
		ArrayList<DoanhThuNgay> dsDoanhThu = dt.getDoanhThuNgayTheoThang();

		System.out.println(soNgay);
		for (DoanhThuNgay item : dsDoanhThu) {
			doanhThu[item.getNgay()] = item.getThuNhap();
		}

		return doanhThu;
	}

	public long getTongDoanhThuThang() throws Exception {
		long tong = 0;
		for (long s : getDoanhThuNgayTheoThang())
			tong += s;

		return tong;
	}

	public long[] getDoanhThuNam() throws Exception {
		long[] doanhThu = new long[13]; // index 1..12

		ArrayList<DoanhThuThang> ds = dt.getDoanhThuTheoNam();

		for (DoanhThuThang item : ds) {
			doanhThu[item.getThang()] = item.getThuNhap();
		}

		return doanhThu;
	}

	public long getTongDoanhThuNam() throws Exception {
		long tong = 0;
		for (long s : getDoanhThuNam())
			tong += s;

		return tong;
	}
}
