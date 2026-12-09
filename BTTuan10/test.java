
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        int chon;

        do {
            System.out.println("\n--- QUAN LY THU VIEN ---");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Them doi tuong Sach co san");
            System.out.println("4. Hien thi danh sach sach");
            System.out.println("5. Cap nhat sach");
            System.out.println("6. Xoa sach");
            System.out.println("7. Thong ke tong tien");
            System.out.println("0. Thoat");
            System.out.println("-------------");
            System.out.print("Nhap lua chon: ");

            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    // Them sach giao khoa
                    System.out.print("Nhap ma sach: ");
                    String ma1 = sc.nextLine();

                    System.out.print("Nhap ngay nhap: ");
                    String ngay1 = sc.nextLine();

                    System.out.print("Nhap so luong: ");
                    int sl1 = sc.nextInt();

                    System.out.print("Nhap don gia: ");
                    double gia1 = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Nhap nha xuat ban: ");
                    String nxb1 = sc.nextLine();

                    System.out.print("Nhap tinh trang (moi/cu): ");
                    String tt = sc.nextLine();

                    ds.themSach(ma1, ngay1, sl1, gia1, nxb1, tt);
                    break;

                case 2:
                    // Them sach tham khao
                    System.out.print("Nhap ma sach: ");
                    String ma2 = sc.nextLine();

                    System.out.print("Nhap ngay nhap: ");
                    String ngay2 = sc.nextLine();

                    System.out.print("Nhap so luong: ");
                    int sl2 = sc.nextInt();

                    System.out.print("Nhap don gia: ");
                    double gia2 = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Nhap nha xuat ban: ");
                    String nxb2 = sc.nextLine();

                    System.out.print("Nhap thue: ");
                    double thue = sc.nextDouble();
                    sc.nextLine();

                    ds.themSach(ma2, ngay2, sl2, gia2, nxb2, thue);
                    break;

                case 3:
                   
                    Sach s = new SachGiaoKhoa(
                        "MS005", "15/10/2026", 5, 50000,
                        "NXB Giao Duc", "moi"
                    );

                    ds.themSach(s);
                    break;

                case 4:
                    System.out.println("\n===== DANH SACH SACH =====");
                    ds.hienThi();
                    break;

                case 5:
                    System.out.print("Nhap ma sach can cap nhat: ");
                    String maCN = sc.nextLine();

                    System.out.print("Nhap so luong moi: ");
                    int slMoi = sc.nextInt();

                    System.out.print("Nhap don gia moi: ");
                    double giaMoi = sc.nextDouble();
                    sc.nextLine();

                    ds.capNhat(maCN, slMoi, giaMoi);
                    break;

                case 6:
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();

                    ds.xoa(maXoa);
                    break;

                case 7:
                    System.out.println("\n===== THONG KE =====");
                    ds.thongKe();
                    break;

                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);

        sc.close();
    }
}
