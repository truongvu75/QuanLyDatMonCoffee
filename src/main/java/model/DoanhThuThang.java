package model;

public class DoanhThuThang {
	private int thang;
    private long thuNhap;

    public DoanhThuThang(int thang, long thuNhap) {
        this.thang = thang;
        this.thuNhap = thuNhap;
    }

    public int getThang() { return thang; }
    public long getThuNhap() { return thuNhap; }
}
