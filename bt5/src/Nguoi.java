import java.util.Scanner;

public class Nguoi {
    private String hoTen303;
    private int ngaySinh303;
    private String ngheNghiep303;

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập họ tên: ");
        hoTen303 = sc.nextLine();
        System.out.print("Nhập năm sinh: ");
        ngaySinh303 = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập nghề nghiệp: ");
        ngheNghiep303 = sc.nextLine();
    }

    public void hienThi() {
        System.out.println("Họ tên: " + hoTen303 + ", Năm sinh: " + ngaySinh303 + ", Nghề: " + ngheNghiep303);
    }

    public int getNgaySinh303() {
        return ngaySinh303;
    }
}
