import java.util.Scanner;

public class KhachSan {
    private Nguoi nguoi303;
    private int soNgayTro303;
    private String loaiPhong303;
    private double giaPhong303;

    public KhachSan() {
        nguoi303 = new Nguoi();
    }

    public void nhap(Scanner sc303) {
        nguoi303.nhap(sc303);
        System.out.print("Nhập số ngày trọ: ");
        soNgayTro303 = Integer.parseInt(sc303.nextLine());
        System.out.print("Nhập loại phòng: ");
        loaiPhong303 = sc303.nextLine();
        System.out.print("Nhập giá phòng: ");
        giaPhong303 = Double.parseDouble(sc303.nextLine());
    }

    public void hienThi() {
        nguoi303.hienThi();
        System.out.println("Số ngày trọ: " + soNgayTro303 +
                ", Loại phòng: " + loaiPhong303 +
                ", Giá phòng: " + giaPhong303);
    }

    public String getSoCMND() {
        return nguoi303.getSoCMND();
    }

    public double tinhTien() {
        return soNgayTro303 * giaPhong303;
    }
}
