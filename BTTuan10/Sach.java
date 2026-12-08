
public abstract class Sach implements IThanhTien {
        protected String maSach;
        protected String ngayNhap;
        protected int soLuong;
        protected double donGia;
        protected String nhaXuatBan;
        protected double thanhTien;

        // tao constructor
        public Sach(String maSach, String ngayNhap, int soLuong, double donGia, String nhaXuatBan) {
                this.maSach = maSach;
                this.ngayNhap = ngayNhap;
                this.soLuong = soLuong;
                this.donGia = donGia;
                this.nhaXuatBan = nhaXuatBan;
        }

        public String getMaSach() {
                return maSach;
        }

        public void setMaSach(String maSach) {
                this.maSach = maSach;
        }

        public String getNgayNhap() {
                return ngayNhap;
        }

        public void setNgayNhap(String ngayNhap) {
                this.ngayNhap = ngayNhap;
        }

        public int getSoLuong() {
                return soLuong;
        }

        public void setSoLuong(int soLuong) {
                this.soLuong = soLuong;
        }

        public double getDonGia() {
                return donGia;
        }

        public void setDonGia(double donGia) {
                this.donGia = donGia;
        }

        public String getNhaXuatBan() {
                return nhaXuatBan;
        }

        public void setNhaXuatBan(String nhaXuatBan) {
                this.nhaXuatBan = nhaXuatBan;
        }

        public double getThanhTien() {
                return thanhTien;
        }

        public void inThongTin() {
                System.out.println("Ma Sach: " + maSach);
                System.out.println("Ngay Nhap: " + ngayNhap);
                System.out.println("So luong: " + soLuong);
                System.out.println("Don Gia: " + donGia);
                System.out.println("Nha Xuat Ban: " + nhaXuatBan);
        }
}