import java.util.ArrayList;
import java.util.Scanner;

public class HSHocSinh extends Nguoi {
    private String lop303;
    private String khoaHoc303;
    private String kyHoc303;

    public HSHocSinh(String hoTen303, String ngaySinh303, String queQuan303,
                     String lop303, String khoaHoc303, String kyHoc303) {
        super(hoTen303, ngaySinh303, queQuan303);
        this.lop303 = lop303;
        this.khoaHoc303 = khoaHoc303;
        this.kyHoc303 = kyHoc303;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Lớp: " + lop303);
        System.out.println("Khóa học: " + khoaHoc303);
        System.out.println("Kỳ học: " + kyHoc303);
    }

    public String getLop303() {
        return lop303;
    }

    private static ArrayList<HSHocSinh> danhSachHS303 = new ArrayList<>();
    private static Scanner sc303 = new Scanner(System.in);

    public static void nhapDanhSach() {
        System.out.print("Nhập số lượng học sinh: ");
        int n303 = Integer.parseInt(sc303.nextLine());

        for (int i = 0; i < n303; i++) {
            System.out.println("\n--- Nhập học sinh thứ " + (i + 1) + " ---");
            System.out.print("Họ tên: ");
            String hoTen303 = sc303.nextLine();
            System.out.print("Ngày sinh (dd/mm/yyyy): ");
            String ngaySinh303 = sc303.nextLine();
            System.out.print("Quê quán: ");
            String queQuan303 = sc303.nextLine();
            System.out.print("Lớp: ");
            String lop303 = sc303.nextLine();
            System.out.print("Khóa học: ");
            String khoaHoc303 = sc303.nextLine();
            System.out.print("Kỳ học: ");
            String kyHoc303 = sc303.nextLine();

            HSHocSinh hs303 = new HSHocSinh(hoTen303, ngaySinh303, queQuan303, lop303, khoaHoc303, kyHoc303);
            danhSachHS303.add(hs303);
        }
    }

    public static void hienThiTatCa() {
        System.out.println("\n=== Danh sách học sinh ===");
        for (HSHocSinh hs303 : danhSachHS303) {
            hs303.hienThiThongTin();
            System.out.println("--------------------");
        }
    }

    public static void hienThiHS1985ThaiNguyen() {
        System.out.println("\n=== Học sinh sinh năm 1985 và quê Thái Nguyên ===");
        for (HSHocSinh hs303 : danhSachHS303) {
            if (hs303.getNgaySinh303().endsWith("1985") &&
                hs303.getQueQuan303().equalsIgnoreCase("Thai Nguyen")) {
                hs303.hienThiThongTin();
                System.out.println("--------------------");
            }
        }
    }

    public static void hienThiHS10A1() {
        System.out.println("\n=== Học sinh lớp 10A1 ===");
        for (HSHocSinh hs303 : danhSachHS303) {
            if (hs303.getLop303().equalsIgnoreCase("10A1")) {
                hs303.hienThiThongTin();
                System.out.println("--------------------");
            }
        }
    }
}
