import java.util.Scanner;

public class Nguoi {
    private String hoTen303;
    private String ngaySinh303;
    private String soCMND303;

    public Nguoi() {
    }

    public void nhap(Scanner sc303) {
        System.out.print("Nhập họ tên: ");
        hoTen303 = sc303.nextLine();
        System.out.print("Nhập ngày sinh: ");
        ngaySinh303 = sc303.nextLine();
        System.out.print("Nhập số CMND: ");
        soCMND303 = sc303.nextLine();
    }

    public void hienThi() {
        System.out.println("Họ tên: " + hoTen303 + ", Ngày sinh: " + ngaySinh303 + ", CMND: " + soCMND303);
    }

    public String getSoCMND() {
        return soCMND303;
    }
}
