

public class test {
    public static void main(String[] args) {
        DSSach ds = new DSSach();

        ds.them(new SachGiaoKhoa("MS001", "01/04/2026", 10, 50000, "NXB Giao Duc", "moi"));
        ds.them(new SachGiaoKhoa("MS002", "05/01/2026", 20, 40000, "NXB Giao Duc", "cu"));
        ds.them(new SachThamKhao("MS003", "10/03/2026", 5, 80000, "NXB Tre", 20000));
        ds.them(new SachThamKhao("MS004", "12/06/2026", 8, 60000, "NXB Kim Dong", 15000));
        ds.them(new SachGiaoKhoa("MS001", "15/10/2026",
        1, 1000, "NXB Test", "moi")); // trung ma

        System.out.println("=== DANH SACH ===");
        ds.hienThi();

         System.out.println("=== CAP NHAT ===");

        ds.capNhat("MS003", 10, 90000);

        ds.hienThi();

        System.out.println("=== XOA ===");
        ds.xoa("MS005");
        ds.hienThi();

        System.out.println("=== THONG KE ===");
        ds.thongKe();
    }
}