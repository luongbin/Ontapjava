import java.util.ArrayList;
import java.util.Scanner;

public class CBGV extends Nguoi {
    private double luongCung303;
    private double thuong303;
    private double phat303;

    private static ArrayList<CBGV> danhSach303 = new ArrayList<>();
    private static Scanner sc303 = new Scanner(System.in);

    public CBGV(String hoTen303, String ngaySinh303, String queQuan303,
                double luongCung303, double thuong303, double phat303) {
        super(hoTen303, ngaySinh303, queQuan303);
        this.luongCung303 = luongCung303;
        this.thuong303 = thuong303;
        this.phat303 = phat303;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Lương cứng: " + luongCung303);
        System.out.println("Thưởng: " + thuong303);
        System.out.println("Phạt: " + phat303);
        System.out.println("Lương thực lĩnh: " + tinhLuongThucLinh());
    }

    public double tinhLuongThucLinh() {
        return luongCung303 + thuong303 - phat303;
    }

    public static void nhapDanhSach() {
        System.out.print("Nhập số lượng cán bộ giáo viên: ");
        int n303;
        try {
            n303 = Integer.parseInt(sc303.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Giá trị không hợp lệ. Hủy nhập.");
            return;
        }

        for (int i = 0; i < n303; i++) {
            System.out.println("\n--- Nhập cán bộ thứ " + (i + 1) + " ---");
            System.out.print("Họ tên: ");
            String hoTen303 = sc303.nextLine();
            System.out.print("Ngày sinh (dd/mm/yyyy): ");
            String ngaySinh303 = sc303.nextLine();
            System.out.print("Quê quán: ");
            String queQuan303 = sc303.nextLine();

            System.out.print("Lương cứng: ");
            double luongCung303 = parseDoubleInput();

            System.out.print("Thưởng: ");
            double thuong303 = parseDoubleInput();

            System.out.print("Phạt: ");
            double phat303 = parseDoubleInput();

            CBGV gv303 = new CBGV(hoTen303, ngaySinh303, queQuan303, luongCung303, thuong303, phat303);
            danhSach303.add(gv303);
            System.out.println(">> Đã thêm cán bộ.");
        }
    }

    public static void hienThiTatCa() {
        System.out.println("\n=== Danh sách cán bộ giáo viên ===");
        if (danhSach303.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (CBGV gv303 : danhSach303) {
            gv303.hienThiThongTin();
            System.out.println("---------------------------");
        }
    }

    public static void tinhLuongThucLinhChoTatCa() {
        System.out.println("\n=== Lương thực lĩnh của từng cán bộ ===");
        if (danhSach303.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (CBGV gv303 : danhSach303) {
            System.out.printf("%s : %.0f%n", gv303.getHoTen303(), gv303.tinhLuongThucLinh());
        }
    }

    public static void hienThiLuongLonHon8Tr() {
        System.out.println("\n=== Cán bộ có lương thực lĩnh > 8,000,000 ===");
        boolean found = false;
        for (CBGV gv303 : danhSach303) {
            if (gv303.tinhLuongThucLinh() > 8_000_000) {
                gv303.hienThiThongTin();
                System.out.println("---------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("(Không có cán bộ thỏa điều kiện)");
        }
    }

    private static double parseDoubleInput() {
        double val = 0.0;
        String line = sc303.nextLine();
        try {
            val = Double.parseDouble(line);
        } catch (NumberFormatException e) {
            System.out.println("Giá trị không hợp lệ, mặc định = 0");
        }
        return val;
    }
}
