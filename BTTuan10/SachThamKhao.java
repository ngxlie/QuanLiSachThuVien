

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String ngayNhap, int soLuong, double donGia,
                        String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, soLuong, donGia, nhaXuatBan);
        this.thue = thue;
        this.tinhThanhTien();
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    // Thanh tien = so luong x don gia + thue
    public void tinhThanhTien() {
        this.thanhTien = soLuong * donGia + thue;
    }

    public void inThongTin() {
        super.inThongTin();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + thanhTien);
    }
}