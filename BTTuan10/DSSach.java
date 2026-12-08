
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<Sach>();

    // Tim sach theo ma, khong thay thi tra ve null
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

    // Xoa
    public void xoa(String maSach) {
        Sach s = tim(maSach);
        if (s == null) {
            System.out.println("Khong tim thay sach: " + maSach);
        } else {
            ds.remove(s);
            System.out.println("Da xoa sach: " + maSach);
        }
    }

    // Cap nhat so luong va don gia, sau do tinh lai thanh tien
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

    public void hienThi() {
        for (Sach s : ds) {
            System.out.println("------------------");
            s.inThongTin();
        }
    }

    // Thong ke theo loai sach: so luong dau sach va tong thanh tien
    public void thongKe() {
        int demGK = 0;
        int demTK = 0;
        double tongGK = 0;
        double tongTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                demGK++;
                tongGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                demTK++;
                tongTK += s.getThanhTien();
            }
        }
        System.out.println("Sach giao khoa: " + demGK + " dau sach, tong thanh tien: " + tongGK);
        System.out.println("Sach tham khao: " + demTK + " dau sach, tong thanh tien: " + tongTK);
    }
}