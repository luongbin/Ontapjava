import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QLCB ql303 = new QLCB();
        Scanner sc303 = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập thông tin cán bộ");
            System.out.println("2. Tìm kiếm theo họ tên");
            System.out.println("3. Hiển thị tất cả cán bộ");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon303 = Integer.parseInt(sc303.nextLine());

            switch (chon303) {
                case 1:
                    ql303.nhapThongTin();
                    break;
                case 2:
                    System.out.print("Nhập họ tên cần tìm: ");
                    String ten303 = sc303.nextLine();
                    ql303.timKiemTheoTen(ten303);
                    break;
                case 3:
                    ql303.hienThiTatCa();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
