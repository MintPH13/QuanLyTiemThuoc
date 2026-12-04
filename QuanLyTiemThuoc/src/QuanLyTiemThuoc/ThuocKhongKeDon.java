package QuanLyTiemThuoc;
import java.util.Scanner;
public class ThuocKhongKeDon extends Thuoc {
    private String congDung;
    public ThuocKhongKeDon() { super(); }
    public ThuocKhongKeDon(String mathuoc, String tenthuoc, String maloai, String mahsx,
                            String dvt, double giagoc, int soluong, String hansudung,
                            String congDung) {
        super(mathuoc, tenthuoc, maloai, mahsx, dvt, giagoc, soluong, hansudung);
        this.congDung = congDung;
    }
    public ThuocKhongKeDon(ThuocKhongKeDon other) {
        super(other);
        this.congDung = other.congDung;
    }
    public String getCongDung() { return congDung; }
    public void setCongDung(String congDung) { this.congDung = congDung; }
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhập công dụng thuốc: ");
        congDung = sc.nextLine();
    }
    public void nhapCapNhat(Scanner sc) {
        super.nhapCapNhat(sc);
        System.out.print("Nhập công dụng mới: ");
        congDung = sc.nextLine();
    }
    public double tinhGiaBan() {
        return giagoc * 1.10;
    }

    public String getPhanNhom() {
        return "Không Kê Đơn";
    }
    public void xuat() {
        super.xuat();
        String chiTiet = "CD: " + congDung;
        if (chiTiet.length() > 54) {
            chiTiet = chiTiet.substring(0, 51) + "...";
        }
        System.out.printf("%-54s |\n", chiTiet);
    }
    public String toFileString() {
        return "KHONGKEDON;" + mathuoc + ";" + tenthuoc + ";" + maloai + ";" + mahsx + ";"
                + dvt + ";" + giagoc + ";" + soluong + ";" + hansudung + ";" + congDung;
    }
}
