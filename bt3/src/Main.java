import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc303 = new Scanner(System.in);
        QuanLySach ql303 = new QuanLySach();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập thông tin tài liệu");
            System.out.println("2. Tìm kiếm theo mã");
            System.out.println("3. Tìm kiếm theo loại");
            System.out.println("4. Hiển thị tất cả");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon303 = Integer.parseInt(sc303.nextLine());

            switch (chon303) {
                case 1: ql303.nhapThongTin(); break;
                case 2: ql303.timKiemTheoMa(); break;
                case 3: ql303.timKiemTheoLoai(); break;
                case 4: ql303.hienThiTatCa(); break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
