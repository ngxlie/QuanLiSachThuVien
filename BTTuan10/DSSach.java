
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<Sach>();

    // Tim sach theo ma
    public Sach tim(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equals(maSach)) {
                return s;
            }
        }
        return null;
    }

    // Them moi
    public void them(Sach s) {
        if (tim(s.getMaSach()) != null) {
            System.out.println("Ma sach da ton tai: " + s.getMaSach());
        } else {
            ds.add(s);
            System.out.println("Da them sach: " + s.getMaSach());
        }
    }

    //2: Them sach da duoc tao san
    public void themSach(Sach s) {
        them(s);
    }

    //  sach tham khao
    public void themSach(String maSach, String ngayNhap,
            int soLuong, double donGia,
            String nhaXuatBan, double thue) {

        SachThamKhao s = new SachThamKhao(
            maSach, ngayNhap, soLuong, donGia, nhaXuatBan, thue
        );

        them(s);
    }

    //  sach giao khoa
    public void themSach(String maSach, String ngayNhap,
            int soLuong, double donGia,
            String nhaXuatBan, String tinhTrangMoiCu) {

        SachGiaoKhoa s = new SachGiaoKhoa(
            maSach, ngayNhap, soLuong, donGia,
            nhaXuatBan, tinhTrangMoiCu
        );

        them(s);
    }

    // Xoa sach
    public void xoa(String maSach) {
        Sach s = tim(maSach);

        if (s == null) {
            System.out.println("Khong tim thay sach: " + maSach);
        } else {
            ds.remove(s);
            System.out.println("Da xoa sach: " + maSach);
        }
    }

    // Cap nhat so luong va don gia
    public void capNhat(String maSach, int soLuongMoi, double donGiaMoi) {
        Sach s = tim(maSach);

        if (s == null) {
            System.out.println("Khong tim thay sach: " + maSach);
        } else {
            s.setSoLuong(soLuongMoi);
            s.setDonGia(donGiaMoi);
            s.tinhThanhTien();

            System.out.println("Da cap nhat sach: " + maSach);
        }
    }

    // Hien thi
    public void hienThi() {
        for (Sach s : ds) {
            System.out.println("------------------");
            s.inThongTin();
        }
    }

    // Yeu cau 3: Tinh tong tien theo tung loai va tat ca sach
    public void thongKe() {
        double tongSGK = 0;
        double tongSTK = 0;
        double tong = 0;

        for (Sach s : ds) {
            s.tinhThanhTien();

            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.getThanhTien();
            }

            tong += s.getThanhTien();
        }

        System.out.println("Tong tien sach giao khoa: " + tongSGK);
        System.out.println("Tong tien sach tham khao: " + tongSTK);
        System.out.println("Tong tien tat ca sach: " + tong);
    }
}
