
public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa(String maSach, String ngayNhap, int soLuong, double donGia,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, soLuong, donGia, nhaXuatBan);
        this.tinhTrang = tinhTrang;
        this.tinhThanhTien();
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    // Sach moi: thanh tien = so luong x don gia
    // Sach cu : thanh tien = so luong x don gia x 50%
    public void tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            this.thanhTien = soLuong * donGia;
        } else {
            this.thanhTien = soLuong * donGia * 0.5;
        }
    }

    public void inThongTin() {
        super.inThongTin();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + thanhTien);
    }
}